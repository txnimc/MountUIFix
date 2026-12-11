package ol1v3.mountuifix.client;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.PlayerRideableJumping;
import ol1v3.mountuifix.config.AllConfigs;
import org.jetbrains.annotations.Nullable;

/**
 * What the HUD shows while riding, shared by every loader's hook (the mixin on Fabric and NeoForge, the overlays in
 * platform/forge on Forge 1.20.1). The counters are for the playtest checks.
 */
public final class MountHud {
    /** Frames the hunger bar was kept while riding. */
    public static long foodFrames;
    /** Frames the experience bar took the jump bar's place. */
    public static long experienceFrames;
    /** Frames the jump bar showed while riding. */
    public static long jumpFrames;

    private MountHud() {
    }

    public static boolean keepFood() {
        return AllConfigs.client() == null || AllConfigs.client().foodWhileRiding.get();
    }

    /**
     * Whether the jump bar shows for this mount, or the experience bar takes its place: the jump bar shows while the
     * jump key is held, a jump is charging or cooling down, and always where there is no experience to show.
     */
    public static boolean showJumpBar(PlayerRideableJumping vehicle) {
        Minecraft minecraft = Minecraft.getInstance();
        if (AllConfigs.client() != null && !AllConfigs.client().experienceWhileRiding.get()) return true;
        if (minecraft.gameMode == null || !minecraft.gameMode.hasExperience() || minecraft.player == null) return true;
        return minecraft.options.keyJump.isDown()
            || minecraft.player.getJumpRidingScale() > 0.0F
            || vehicle.getJumpCooldown() > 0;
    }

    /** The jumping mount the HUD should draw a jump bar for: null while the experience bar takes its place. */
    public static @Nullable PlayerRideableJumping barVehicle(@Nullable PlayerRideableJumping vehicle) {
        if (vehicle == null) return null;
        if (showJumpBar(vehicle)) {
            jumpFrames++;
            return vehicle;
        }
        experienceFrames++;
        return null;
    }
}
