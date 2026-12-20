package dev.maliboost.mixin;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.maliboost.client.MaliBoostClient;
import net.minecraft.client.render.FrameGraphBuilder;
import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WorldRenderer.class)
public abstract class WorldRendererMixin {
    /*
     * Yarn 1.21.11+build.4 expected signature:
     * renderParticles(FrameGraphBuilder, GpuBufferSlice): void
     *
     * This skips only the particle render pass. Particle simulation continues.
     */
    @Inject(
            method = "renderParticles(Lnet/minecraft/client/render/FrameGraphBuilder;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void maliboost$skipParticleRender(
            FrameGraphBuilder frameGraphBuilder,
            GpuBufferSlice fogBuffer,
            CallbackInfo ci
    ) {
        if (MaliBoostClient.shouldHideParticles()) {
            ci.cancel();
        }
    }
}
