package princ.tdendcrystal.client.mixin.renderer.special;

import com.mojang.serialization.MapCodec;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderers;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import princ.tdendcrystal.client.renderer.special.EndCrystalSpecialRenderer;

@Mixin(SpecialModelRenderers.class)
public class SpecialModelRenderersMixin {

    @Inject(method = "bootstrap", at = @At("HEAD"))
    private static void bootstrap(WritableRegistry<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> registry, CallbackInfo callbackInfo) {
        Registry.register(registry, "end_crystal", EndCrystalSpecialRenderer.Unbaked.MAP_CODEC);
    }
}
