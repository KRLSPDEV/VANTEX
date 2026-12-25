package dev.krlspdev.vantex.mixin;

import dev.krlspdev.vantex.config.VantexConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;
import java.util.WeakHashMap;

/** Visibility culling for hostile mobs. AI, sounds and world ticking remain untouched. */
@Mixin(EntityRenderManager.class)
public abstract class EntityRenderManagerMixin {
    private static final Map<Entity, VisibilityCache> VANTEX_VISIBILITY_CACHE = new WeakHashMap<>();
    private static World vantex$cachedWorld;

    @Shadow
    public abstract double getSquaredDistanceToCamera(Entity entity);

    @Inject(
            method = "shouldRender(Lnet/minecraft/entity/Entity;Lnet/minecraft/client/render/Frustum;DDD)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    private void vantex$cullDistantEntities(Entity entity, Frustum frustum, double x, double y, double z,
                                             CallbackInfoReturnable<Boolean> callbackInfo) {
        if (VantexConfig.isEntityDistanceCullingEnabled()
                && getSquaredDistanceToCamera(entity) > VantexConfig.getMaxEntityDistanceSquared()) {
            callbackInfo.setReturnValue(false);
        }
    }

    @Inject(
            method = "shouldRender(Lnet/minecraft/entity/Entity;Lnet/minecraft/client/render/Frustum;DDD)Z",
            at = @At("RETURN"),
            cancellable = true
    )
    private void vantex$hideOccludedHostileMobs(Entity entity, Frustum frustum, double x, double y, double z,
                                                 CallbackInfoReturnable<Boolean> callbackInfo) {
        if (!callbackInfo.getReturnValue() || !VantexConfig.isHostileMobHideEnabled()
                || !(entity instanceof Monster)) return;

        MinecraftClient client = MinecraftClient.getInstance();
        World world = client.world;
        if (world == null) return;

        if (vantex$cachedWorld != world) {
            VANTEX_VISIBILITY_CACHE.clear();
            vantex$cachedWorld = world;
        }

        long tick = world.getTime();
        VisibilityCache cached = VANTEX_VISIBILITY_CACHE.get(entity);
        if (cached != null && tick - cached.checkedAtTick < 3L) {
            if (!cached.visible) callbackInfo.setReturnValue(false);
            return;
        }

        Vec3d camera = client.gameRenderer.getCamera().getCameraPos();
        boolean visible = vantex$hasVisibleSample(world, entity, camera);
        VANTEX_VISIBILITY_CACHE.put(entity, new VisibilityCache(tick, visible));
        if (!visible) callbackInfo.setReturnValue(false);
    }

    private static boolean vantex$hasVisibleSample(World world, Entity entity, Vec3d camera) {
        Box box = entity.getBoundingBox();
        double centerX = (box.minX + box.maxX) * 0.5;
        double centerZ = (box.minZ + box.maxZ) * 0.5;
        double midY = (box.minY + box.maxY) * 0.5;
        return vantex$isClear(world, entity, camera, new Vec3d(centerX, midY, centerZ))
                || vantex$isClear(world, entity, camera, new Vec3d(centerX, box.maxY - 0.05, centerZ))
                || vantex$isClear(world, entity, camera, new Vec3d(box.minX + 0.05, midY, centerZ))
                || vantex$isClear(world, entity, camera, new Vec3d(box.maxX - 0.05, midY, centerZ));
    }

    private static boolean vantex$isClear(World world, Entity entity, Vec3d camera, Vec3d target) {
        if (camera.squaredDistanceTo(target) < 0.01) return true;
        return world.raycast(new RaycastContext(camera, target, RaycastContext.ShapeType.COLLIDER,
                RaycastContext.FluidHandling.NONE, entity)).getType() == HitResult.Type.MISS;
    }

    private record VisibilityCache(long checkedAtTick, boolean visible) {}
}
