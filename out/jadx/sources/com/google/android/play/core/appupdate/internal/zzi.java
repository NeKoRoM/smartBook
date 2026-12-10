package com.google.android.play.core.appupdate.internal;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public final class zzi {

    /* JADX INFO: renamed from: a */
    private static final Set f85531a = new HashSet(Arrays.asList("app_update", "review"));

    /* JADX INFO: renamed from: b */
    private static final Set f85532b = new HashSet(Arrays.asList("native", "unity"));

    /* JADX INFO: renamed from: c */
    private static final Map f85533c = new HashMap();

    /* JADX INFO: renamed from: d */
    private static final zzm f85534d = new zzm("PlayCoreVersion");

    /* JADX INFO: renamed from: a */
    public static synchronized Map m78939a(String str) {
        Map map;
        try {
            map = f85533c;
            if (!map.containsKey("app_update")) {
                HashMap map2 = new HashMap();
                map2.put("java", 11004);
                map.put("app_update", map2);
            }
        } catch (Throwable th) {
            throw th;
        }
        return (Map) map.get("app_update");
    }
}
