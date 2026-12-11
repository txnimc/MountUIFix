package ol1v3.mountuifix.playtest;

import ol1v3.comparator.api.CheckSet;
import ol1v3.mountuifix.client.MountHud;

/**
 * Mount UI Fix's playtest checks (`java <name>` in dev/playtest scripts). Only part of dev runs, never of the release
 * jar. Each check reads the counters the HUD hooks keep, counted from the last `java mount_mark`.
 */
public final class Checks implements CheckSet {
    private static long food, experience, jump;

    @Override
    public void register() {
        ol1v3.comparator.api.Checks.register("mount_mark", () -> {
            food = MountHud.foodFrames;
            experience = MountHud.experienceFrames;
            jump = MountHud.jumpFrames;
            return ol1v3.comparator.api.Checks.result(true, "food " + food + ", experience " + experience + ", jump " + jump);
        });
        // the hunger bar was drawn while riding
        ol1v3.comparator.api.Checks.register("mount_food_kept", () -> {
            long frames = MountHud.foodFrames - food;
            return ol1v3.comparator.api.Checks.result(frames > 0, frames + " frames with the hunger bar kept");
        });
        // the experience bar took the jump bar's place, and the jump bar didn't show
        ol1v3.comparator.api.Checks.register("mount_experience_kept", () -> {
            long frames = MountHud.experienceFrames - experience, jumps = MountHud.jumpFrames - jump;
            return ol1v3.comparator.api.Checks.result(frames > 0 && jumps == 0, frames + " frames with the experience bar, " + jumps + " with the jump bar");
        });
        // charging a jump showed the jump bar
        ol1v3.comparator.api.Checks.register("mount_jump_shown", () -> {
            long jumps = MountHud.jumpFrames - jump;
            return ol1v3.comparator.api.Checks.result(jumps > 0, jumps + " frames with the jump bar");
        });
    }
}
