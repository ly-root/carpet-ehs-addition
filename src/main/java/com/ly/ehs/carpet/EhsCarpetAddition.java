package com.ly.ehs.carpet;

import carpet.CarpetExtension;
import carpet.CarpetServer;
import com.ly.ehs.carpet.util.EhsCarpetTranslations;
import net.fabricmc.api.ModInitializer;

import java.util.Map;

public class EhsCarpetAddition implements ModInitializer, CarpetExtension {


    @Override
    public void onInitialize() {
        CarpetServer.manageExtension(this);
        CarpetServer.registerExtensionLoggers();
    }

    @Override
    public void onGameStarted() {
        CarpetServer.settingsManager.parseSettingsClass(EhsSettings.class);
    }

    @Override
    public String version() {
        return "1.0.0";
    }

    @Override
    public Map<String, String> canHasTranslations(String lang) {
        return EhsCarpetTranslations.getTranslations(lang);
    }

}