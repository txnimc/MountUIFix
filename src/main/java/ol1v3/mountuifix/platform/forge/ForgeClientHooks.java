package ol1v3.mountuifix.platform.forge;

//? forge {
/*import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.PlayerRideableJumping;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import ol1v3.mountuifix.client.MountHud;

// Forge 1.20.1 draws the HUD as a list of overlays that stack the right-hand rows with rightHeight (food, air, then
// the mount's hearts). Its food overlay skips itself while riding a mount with hearts, its experience overlay while
// the mount can jump. Two overlays of ours draw them in those cases, and the jump bar overlay is skipped while the
// experience bar takes its place. No mixin: other HUD mods can still move or replace any of these overlays.
final class ForgeClientHooks {
    private ForgeClientHooks() {
    }

    static void register() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener((RegisterGuiOverlaysEvent event) -> {
            event.registerAbove(VanillaGuiOverlay.FOOD_LEVEL.id(), "food_while_riding", (gui, graphics, partialTick, width, height) -> {
                Minecraft minecraft = gui.getMinecraft();
                Entity vehicle = minecraft.player.getVehicle();
                if (vehicle == null || !vehicle.showVehicleHealth() || !MountHud.keepFood()) return;
                if (minecraft.options.hideGui || !gui.shouldDrawSurvivalElements()) return;
                gui.setupOverlayRenderState(true, false);
                gui.renderFood(width, height, graphics);
                MountHud.foodFrames++;
            });
            event.registerAbove(VanillaGuiOverlay.EXPERIENCE_BAR.id(), "experience_while_riding", (gui, graphics, partialTick, width, height) -> {
                Minecraft minecraft = gui.getMinecraft();
                PlayerRideableJumping vehicle = minecraft.player.jumpableVehicle();
                if (vehicle == null || minecraft.options.hideGui || MountHud.barVehicle(vehicle) != null) return;
                gui.setupOverlayRenderState(true, false);
                graphics.setColor(1.0F, 1.0F, 1.0F, 1.0F);
                RenderSystem.disableBlend();
                gui.renderExperienceBar(graphics, width / 2 - 91);
                RenderSystem.enableBlend();
                graphics.setColor(1.0F, 1.0F, 1.0F, 1.0F);
            });
        });
        MinecraftForge.EVENT_BUS.addListener((RenderGuiOverlayEvent.Pre event) -> {
            if (!event.getOverlay().id().equals(VanillaGuiOverlay.JUMP_BAR.id())) return;
            PlayerRideableJumping vehicle = Minecraft.getInstance().player.jumpableVehicle();
            if (vehicle != null && !MountHud.showJumpBar(vehicle)) event.setCanceled(true);
        });
    }
}
*///?}
