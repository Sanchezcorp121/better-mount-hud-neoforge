package bettermounthud.mixin;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

// AppleSkin hides its food overlays while riding; the food bar stays, so keep them too
@Pseudo
@Mixin(targets = "squeek.appleskin.client.HUDOverlayHandler")
public abstract class AppleSkinMixin {
    @Redirect(method = {"onRenderGuiOverlayPre", "onRenderGuiOverlayPost"}, require = 0, remap = false,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;getVehicle()Lnet/minecraft/world/entity/Entity;"))
    private Entity bettermounthud$foodWhileRiding(LocalPlayer player) {
        return null;
    }
}
