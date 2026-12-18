package bettermounthud.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

// AppleSkin hides its food overlays while riding; the food bar stays, so keep them too
@Pseudo
@Mixin(targets = {
        "squeek.appleskin.client.HUDOverlayHandler$HungerOverlay",
        "squeek.appleskin.client.HUDOverlayHandler$SaturationOverlay",
        "squeek.appleskin.client.HUDOverlayHandler$ExhaustionOverlay"
})
public abstract class AppleSkinMixin {
    @Redirect(method = "shouldRenderOverlay", require = 0, remap = false,
            at = @At(value = "INVOKE", target = "Lsqueek/appleskin/client/HUDOverlayHandler;isMountHealthShown(Lnet/minecraft/world/entity/player/Player;)Z"))
    private boolean bettermounthud$foodWhileRiding(Player player) {
        return false;
    }

    @Redirect(method = "shouldRenderOverlay", require = 0, remap = false,
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/player/Player;getVehicle()Lnet/minecraft/world/entity/Entity;"))
    private Entity bettermounthud$foodWhileRidingOld(Player player) {
        return null;
    }
}
