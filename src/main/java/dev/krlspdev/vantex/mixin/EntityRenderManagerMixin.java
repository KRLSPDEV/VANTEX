package dev.krlspdev.vantex.mixin;

import dev.krlspdev.vantex.config.VantexConfig;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Adds a separate entity visibility range without changing chunk render distance.
 */
@Mixin(EntityRenderManager.class)
public abstract class EntityRenderManagerMixin {
    @Shadow
    public abstract double getSquaredDistanceToCamera(Entity entity);

    @Inject(
            method = "shouldRender(Lnet/minecraft/entity/Entity;Lnet/minecraft/client/render/Frustum;DDD)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    private void vantex$cullDistantEntities(
            Entity entity,
            Frustum frustum,
            double x,
            double y,
            double z,
            CallbackInfoReturnable<Boolean> callbackInfo
    ) {
        if (VantexConfig.isEntityDistanceCullingEnabled()
                && getSquaredDistanceToCamera(entity) > VantexConfig.getMaxEntityDistanceSquared()) {
            callbackInfo.setReturnValue(false);
        }
    }
}
