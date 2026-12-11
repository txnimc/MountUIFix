package ol1v3.mountuifix.platform.fabric;

//? fabric {
import ol1v3.mountuifix.MountUIFixClient;
import net.fabricmc.api.ClientModInitializer;

public final class FabricClientEntry implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MountUIFixClient.init();
    }
}
//?}
