package rynnavinx.sspb.common.mixin.sodium;

import net.caffeinemc.mods.sodium.client.model.light.LightMode;
import net.caffeinemc.mods.sodium.client.render.chunk.compile.ChunkBuildContext;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import rynnavinx.sspb.common.access.sodium.SmoothLightPipelineAccess;


@Mixin(targets = "net.caffeinemc.mods.sodium.client.render.chunk.compile.executor.ChunkBuilder$WorkerRunnable")
public class WorkerRunnableMixin {

    @Final @Shadow(remap = false)
    private ChunkBuildContext context;


    @Inject(method = "run", at = @At("HEAD"))
    private void injectRun(CallbackInfo ci){
        AbstractBlockRenderContextAccessor blockRenderer = (AbstractBlockRenderContextAccessor) context.cache.getBlockRenderer();
        SmoothLightPipelineAccess smoothLightPipeline = (SmoothLightPipelineAccess) blockRenderer.sspb$getLighters().getLighter(LightMode.SMOOTH);
        smoothLightPipeline.sspb$initVanillaCalc();
    }
}
