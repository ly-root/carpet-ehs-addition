package com.ly.ehs.carpet;

import carpet.api.settings.Rule;
import carpet.api.settings.RuleCategory;

public class EhsSettings {
    @Rule(
            categories = {"EHS", RuleCategory.OPTIMIZATION}
    )
    public static boolean highPearlOptimization = false;
}
