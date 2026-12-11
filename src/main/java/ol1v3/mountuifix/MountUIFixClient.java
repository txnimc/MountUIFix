package ol1v3.mountuifix;

import ol1v3.mountuifix.config.AllConfigs;

/** Client-only setup, called by each loader's client entry after {@link MountUIFix#init}. Never runs on a dedicated server. */
public final class MountUIFixClient {
    private MountUIFixClient() {
    }

    public static void init() {
        AllConfigs.register();
        MountUIFix.LOG.info("{} client ready", MountUIFix.NAME);
    }
}
