package ol1v3.mountuifix.config;

import toni.lib.config.ConfigBase;

public class CClient extends ConfigBase {

    public final ConfigBool foodWhileRiding = b(true, "Food While Riding",
        "Keep the hunger bar on screen while riding a mount that shows its hearts. The mount's hearts move up a row.");
    public final ConfigBool experienceWhileRiding = b(true, "Experience While Riding",
        "Show the experience bar while riding a jumping mount. The jump bar takes its place while you charge a jump.");

    @Override
    public String getName() {
        return "client";
    }
}
