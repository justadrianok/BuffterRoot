package com.questmodding.root;

import android.os.Build;
import java.util.Locale;

/** Read-only headset identification. Does not root, flash, or modify firmware. */
public final class QuestDeviceProfile {
    public enum Model { QUEST_2, QUEST_3, QUEST_3S, UNKNOWN }

    private QuestDeviceProfile() {}

    public static Model detect() {
        String device = safe(Build.DEVICE).toLowerCase(Locale.ROOT);
        String product = safe(Build.PRODUCT).toLowerCase(Locale.ROOT);
        String model = safe(Build.MODEL).toLowerCase(Locale.ROOT);
        String all = device + " " + product + " " + model;

        if (all.contains("panther") || all.contains("quest 3s") || all.contains("quest3s")) {
            return Model.QUEST_3S;
        }
        if (all.contains("eureka") || all.contains("quest 3") || all.contains("quest3")) {
            return Model.QUEST_3;
        }
        if (all.contains("hollywood") || all.contains("quest 2") || all.contains("quest2")) {
            return Model.QUEST_2;
        }
        return Model.UNKNOWN;
    }

    public static String displayName() {
        switch (detect()) {
            case QUEST_2: return "Meta Quest 2";
            case QUEST_3: return "Meta Quest 3";
            case QUEST_3S: return "Meta Quest 3S";
            default: return "Unknown headset";
        }
    }

    private static String safe(String value) {
        return value == null ? "" : value;
    }
}
