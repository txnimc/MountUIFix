package ol1v3.mountuifix;


/** Client-only setup, called by each loader's client entry after {@link MountUIFix#init}. Never runs on a dedicated server. */
public final class MountUIFixClient {
    private MountUIFixClient() {
    }

    public static void init() {
        MountUIFix.LOG.info("{} client ready", MountUIFix.NAME);
    }
}
