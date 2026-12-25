package dev.krlspdev.vantex.mixin;

import dev.krlspdev.vantex.performance.ParticleCulling;
import net.minecraft.client.particle.BillboardParticle;
import net.minecraft.client.particle.BillboardParticleSubmittable;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BillboardParticle.class)
public abstract class BillboardParticleMixin {
    @Inject(
            method = "render(Lnet/minecraft/client/particle/BillboardParticleSubmittable;Lnet/minecraft/client/render/Camera;F)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void vantex$cullDistantParticles(
            BillboardParticleSubmittable submittable,
            Camera camera,
            float tickProgress,
            CallbackInfo callbackInfo
    ) {
        if (!ParticleCulling.shouldRender((BillboardParticle) (Object) this, camera)) {
            callbackInfo.cancel();
        }
    }
}
