package me.e4a2.axiompatchplusplus;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.AutoConfigClient;
import net.fabricmc.loader.api.FabricLoader;

public class ModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        if (!FabricLoader.getInstance()
                .isModLoaded("cloth-config"))
            return parent -> null;
        return parent ->
                AutoConfigClient.getConfigScreen(
                        Config.class, parent).get();
    }
}   