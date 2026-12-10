package com.json.sdk.utils;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class IronSourceQaProperties {

    /* JADX INFO: renamed from: a */
    private static IronSourceQaProperties f103555a;

    /* JADX INFO: renamed from: b */
    private static Map<String, String> f103556b = new HashMap();

    private IronSourceQaProperties() {
    }

    public static IronSourceQaProperties getInstance() {
        if (f103555a == null) {
            f103555a = new IronSourceQaProperties();
        }
        return f103555a;
    }

    public static boolean isInitialized() {
        return f103555a != null;
    }

    public Map<String, String> getParameters() {
        return f103556b;
    }

    public void setQaParameter(String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        f103556b.put(str, str2);
    }
}
