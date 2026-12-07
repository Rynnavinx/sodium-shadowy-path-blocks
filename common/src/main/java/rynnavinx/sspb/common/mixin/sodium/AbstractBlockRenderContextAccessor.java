package rynnavinx.sspb.common.mixin.sodium;

import net.caffeinemc.mods.sodium.client.model.light.LightPipelineProvider;
import net.caffeinemc.mods.sodium.client.render.model.AbstractBlockRenderContext;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;


@Mixin(AbstractBlockRenderContext.class)
public interface AbstractBlockRenderContextAccessor {

    @Accessor("lighters")
    LightPipelineProvider sspb$getLighters();
}
