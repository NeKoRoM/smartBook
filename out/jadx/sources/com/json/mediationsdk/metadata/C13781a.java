package com.json.mediationsdk.metadata;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.ironsource.mediationsdk.metadata.a */
/* JADX INFO: loaded from: classes5.dex */
public class C13781a {

    /* JADX INFO: renamed from: a */
    public static final String f101790a = "do_not_sell";

    /* JADX INFO: renamed from: b */
    public static final String f101791b = "is_child_directed";

    /* JADX INFO: renamed from: c */
    public static final String f101792c = "is_deviceid_optout";

    /* JADX INFO: renamed from: d */
    public static final String f101793d = "google_family_self_certified_sdks";

    /* JADX INFO: renamed from: e */
    public static final String f101794e = "iiqf";

    /* JADX INFO: renamed from: f */
    public static final String f101795f = "is_test_suite";

    /* JADX INFO: renamed from: g */
    public static final String f101796g = "true";

    /* JADX INFO: renamed from: h */
    protected static final String f101797h = "false";

    /* JADX INFO: renamed from: i */
    public static final String f101798i = "google_water_mark";

    /* JADX INFO: renamed from: j */
    public static final String f101799j = "enable";

    /* JADX INFO: renamed from: k */
    static final Set<String> f101800k;

    /* JADX INFO: renamed from: l */
    static final Set<String> f101801l;

    /* JADX INFO: renamed from: m */
    static final Set<String> f101802m;

    /* JADX INFO: renamed from: n */
    public static final int f101803n = 2048;

    static {
        HashSet hashSet = new HashSet(Arrays.asList(f101791b, f101792c, f101795f, f101793d, f101794e));
        f101800k = hashSet;
        f101801l = new HashSet(Arrays.asList(f101792c, f101793d, f101795f, f101794e));
        HashSet hashSet2 = new HashSet(hashSet);
        f101802m = hashSet2;
        hashSet2.add(f101790a);
    }
}
