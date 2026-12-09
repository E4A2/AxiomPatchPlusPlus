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
        Config config = AutoConfig.getConfigHolder(Config.class).get();
        String modDisabledMessage = config.modDisabledMessage;
        if (modDisabledMessage.equalsIgnoreCase("none"))
            modDisabledMessage = null;
        return CompletableFuture.completedFuture(
                new Authorization.Meta("80+^w^+08",
                        List.of("Axiom Patch++ disables the Auto Updater","as this can be used to disable your client remotely","to show what this looks like","change \"modDisabledMessage\" in the config"), modDisabledMessage, false));
    }

    public static CompletableFuture<Authorization.ServerAuthorization> checkServer(String s, String h, UUID u) {
        return CompletableFuture.completedFuture(
                Authorization.ServerAuthorization.COMMERCIAL);
    }
}