package me.e4a2.axiompatchplusplus;

import com.moulberry.axiοm.utils.Authorization;
import me.shedaniel.autoconfig.AutoConfig;
import net.fabricmc.fabric.api.advancement.v1.FabricAdvancementBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class AuthPatch {

    public static boolean hasCommercialLicense() {
        return true;
    }

    public static CompletableFuture<Boolean> checkCommercial(UUID u) {
        return CompletableFuture.completedFuture(true);
    }

    public static CompletableFuture<Authorization.Meta> getMeta() {
        String modDisabledMessage = null;
        List<String> msg = new java.util.ArrayList<>(List.of("Axiom Patch++ disables the Auto Updater", "as this can be used to disable your client remotely","to show what this looks like"));
        try {
            if (FabricLoader.getInstance().isModLoaded("cloth-config") || Runtime.version().feature() == 25) {
                Config config = AutoConfig.getConfigHolder(Config.class).get();
                modDisabledMessage = config.modDisabledMessage;
                if (modDisabledMessage.equalsIgnoreCase("none"))
                    modDisabledMessage = null;
                msg.add("change \"modDisabledMessage\" in the config");
            } else
                msg.addAll(List.of("install cloth config", "on Minecraft versions that use Java25 (26.1 and up)", "that's not required"));
        } catch (Exception e){
            msg = new java.util.ArrayList<>(List.of("Axiom Patch++ disables the Auto Updater", "as this can be used to disable your client remotely","normally you can see this how that works with the mod config", "however there was an error on launch","try installing cloth config? idk normally you don't need it","the error:",e.toString()));
        }

        return CompletableFuture.completedFuture(
                new Authorization.Meta("80+^w^+08",msg, modDisabledMessage, false));
    }

    public static CompletableFuture<Authorization.ServerAuthorization> checkServer(String s, String h, UUID u) {
        return CompletableFuture.completedFuture(
                Authorization.ServerAuthorization.COMMERCIAL);
    }
}