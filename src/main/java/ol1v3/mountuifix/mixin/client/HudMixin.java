package ol1v3.mountuifix.mixin.client;

// Forge 1.20.1 draws its HUD as overlays and needs no mixin: platform/forge/ForgeClientHooks.
//? if !forge {
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PlayerRideableJumping;
import ol1v3.mountuifix.client.MountHud;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Keeps the hunger and experience bars while riding.
 *
 * <ul>
 * <li>Hunger: vanilla skips the food row when the mount shows hearts. The hook answers "no mount hearts" to that one
 * check. NeoForge stacks the right-hand rows with {@code rightHeight}, so the mount's hearts and the air bubbles land
 * above the food row by themselves; on Fabric the mount's hearts are moved up a row and the air bubbles are told the
 * real heart count, which puts them above the hearts.</li>
 * <li>Experience: vanilla draws the jump bar whenever the mount can jump. The hook hands the HUD no jumping mount
 * unless a jump is being charged ({@link MountHud#barVehicle}), so the experience bar and level stay.</li>
 * </ul>
 *
 * Every hook changes the value of a call, never a local variable, so it survives Mojang reshuffling the method.
 * 26.3 moved the HUD from Gui to Hud; 26.1 renamed render* to extract*.
 */
//? if >=26.3 {
@Mixin(net.minecraft.client.gui.Hud.class)
//?} else {
/*@Mixin(net.minecraft.client.gui.Gui.class)
*///?}
public abstract class HudMixin {
    @Shadow @Final private Minecraft minecraft;

    @Shadow
    private LivingEntity getPlayerVehicleWithHealth() {
        return null;
    }

    @Shadow
    private int getVehicleMaxHearts(LivingEntity vehicle) {
        return 0;
    }

    //? if fabric && >=26.1 {
    @ModifyExpressionValue(method = "extractPlayerHealth", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Hud;getVehicleMaxHearts(Lnet/minecraft/world/entity/LivingEntity;)I"))
    //?} else if fabric {
    /*@ModifyExpressionValue(method = "renderPlayerHealth", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Hud;getVehicleMaxHearts(Lnet/minecraft/world/entity/LivingEntity;)I"))
    *///?} else if >=26.1 {
    /*@ModifyExpressionValue(method = "extractFoodLevel", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Hud;getVehicleMaxHearts(Lnet/minecraft/world/entity/LivingEntity;)I"))
    *///?} else {
    /*@ModifyExpressionValue(method = "renderFoodLevel", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Hud;getVehicleMaxHearts(Lnet/minecraft/world/entity/LivingEntity;)I"))
    *///?}
    private int mountuifix$keepFood(int vehicleHearts) {
        if (vehicleHearts == 0 || !MountHud.keepFood()) return vehicleHearts;
        MountHud.foodFrames++;
        return 0;
    }

    //? if fabric {
    @Unique private boolean mountuifix$heartsRaised;

    // The air row's height counts the mount's heart rows: give it the real count, which the food hook hid.
    //? if >=26.1 {
    @ModifyArg(method = "extractPlayerHealth", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Hud;extractAirBubbles(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/world/entity/player/Player;III)V"), index = 2)
    //?} else {
    /*@ModifyArg(method = "renderPlayerHealth", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Hud;getVisibleVehicleHeartRows(I)I"))
    *///?}
    private int mountuifix$airAboveHearts(int vehicleHearts) {
        if (!MountHud.keepFood()) return vehicleHearts;
        return getVehicleMaxHearts(getPlayerVehicleWithHealth());
    }

    // The mount's hearts start on the food row: draw them one row higher while the survival bars are shown.
    //? if >=26.1 {
    @Inject(method = "extractVehicleHealth", at = @At("HEAD"))
    //?} else {
    /*@Inject(method = "renderVehicleHealth", at = @At("HEAD"))
    *///?}
    private void mountuifix$raiseHearts(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        mountuifix$heartsRaised = MountHud.keepFood() && minecraft.gameMode != null && minecraft.gameMode.canHurtPlayer();
        if (!mountuifix$heartsRaised) return;
        //? if >=26.1 {
        graphics.pose().pushMatrix();
        graphics.pose().translate(0.0F, -10.0F);
        //?} else {
        /*graphics.pose().pushPose();
        graphics.pose().translate(0.0F, -10.0F, 0.0F);
        *///?}
    }

    //? if >=26.1 {
    @Inject(method = "extractVehicleHealth", at = @At("RETURN"))
    //?} else {
    /*@Inject(method = "renderVehicleHealth", at = @At("RETURN"))
    *///?}
    private void mountuifix$lowerHearts(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        if (!mountuifix$heartsRaised) return;
        mountuifix$heartsRaised = false;
        //? if >=26.1 {
        graphics.pose().popMatrix();
        //?} else {
        /*graphics.pose().popPose();
        *///?}
    }
    //?}

    //? if >=26.1 {
    @ModifyExpressionValue(method = "nextContextualInfoState", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;jumpableVehicle()Lnet/minecraft/world/entity/PlayerRideableJumping;"))
    //?} else if fabric && >=1.21 {
    /*@ModifyExpressionValue(method = {"renderHotbarAndDecorations", "isExperienceBarVisible"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;jumpableVehicle()Lnet/minecraft/world/entity/PlayerRideableJumping;"))
    *///?} else if fabric {
    /*@ModifyExpressionValue(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;jumpableVehicle()Lnet/minecraft/world/entity/PlayerRideableJumping;"))
    *///?} else {
    /*@ModifyExpressionValue(method = {"maybeRenderJumpMeter", "maybeRenderExperienceBar", "isExperienceBarVisible"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;jumpableVehicle()Lnet/minecraft/world/entity/PlayerRideableJumping;"))
    *///?}
    private @Nullable PlayerRideableJumping mountuifix$experienceWhileRiding(@Nullable PlayerRideableJumping vehicle) {
        return MountHud.barVehicle(vehicle);
    }
}
//?}
