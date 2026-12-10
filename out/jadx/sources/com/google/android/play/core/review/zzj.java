package com.google.android.play.core.review;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public final class zzj {

    /* JADX INFO: renamed from: a */
    private static final Map f85723a;

    static {
        new HashSet(Arrays.asList("native", "unity"));
        f85723a = new HashMap();
        new com.google.android.play.core.review.internal.zzi("PlayCoreVersion");
    }

    /* JADX INFO: renamed from: a */
    public static synchronized Map m79069a() {
        Map map;
        map = f85723a;
        map.put("java", 20002);
        return map;
    }
}
