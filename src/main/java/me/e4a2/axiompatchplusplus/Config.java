package me.e4a2.axiompatchplusplus;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.cloth.clothconfig.shadowed.blue.endless.jankson.Comment;

@me.shedaniel.autoconfig.annotation.Config(name = "Axiom-Patch++")
public class Config implements ConfigData {
    @Comment("Set to \"none\" to disable\nonly runs the first time a world loads")

    public String modDisabledMessage = "none";

}
