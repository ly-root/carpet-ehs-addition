package com.ly.ehs.carpet.util;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.apache.commons.io.IOUtils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class EhsCarpetTranslations {
    public static Map<String, String> getTranslations(String lang) {
        Map<String, String> result = new HashMap<>();

        InputStream langFile = EhsCarpetTranslations.class
                .getClassLoader()
                .getResourceAsStream("assets/carpet_ehs_addition/lang/%s.json".formatted(lang));
        if (langFile == null) {
            return result;
        }
        String jsonData;
        try {
            jsonData = IOUtils.toString(langFile, StandardCharsets.UTF_8);
        } catch (IOException e) {
            return result;
        }
        Gson gson = new GsonBuilder().create();
        result = gson.fromJson(
                jsonData,
                new TypeToken<Map<String, String>>() {
                }.getType()
        );
        return Collections.unmodifiableMap(result);
    }
}
