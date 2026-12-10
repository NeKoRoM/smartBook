package com.bytedance.adsdk.YFl.p093Sg.AlY;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public enum YFl implements InterfaceC5800wN {
    TRUE,
    FALSE,
    NULL;

    private static final Map<String, YFl> AlY = new HashMap(128);

    static {
        for (YFl yFl : values()) {
            AlY.put(yFl.name().toLowerCase(), yFl);
        }
    }

    public static YFl YFl(String str) {
        return AlY.get(str.toLowerCase());
    }
}
