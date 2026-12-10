package com.mbridge.msdk.tracker.network;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.r */
/* JADX INFO: loaded from: classes4.dex */
public final class C17162r {

    /* JADX INFO: renamed from: a */
    public final int f125639a;

    /* JADX INFO: renamed from: b */
    public final byte[] f125640b;

    /* JADX INFO: renamed from: c */
    public final Map<String, String> f125641c;

    /* JADX INFO: renamed from: d */
    public final List<C17152h> f125642d;

    /* JADX INFO: renamed from: e */
    public final boolean f125643e;

    /* JADX INFO: renamed from: f */
    public final long f125644f;

    private C17162r(int i3, byte[] bArr, Map<String, String> map, List<C17152h> list, boolean z2, long j3) {
        this.f125639a = i3;
        this.f125640b = bArr;
        this.f125641c = map;
        if (list == null) {
            this.f125642d = null;
        } else {
            this.f125642d = Collections.unmodifiableList(list);
        }
        this.f125643e = z2;
        this.f125644f = j3;
    }

    public C17162r(int i3, byte[] bArr, boolean z2, long j3, List<C17152h> list) {
        this(i3, bArr, m114729a(list), list, z2, j3);
    }

    /* JADX INFO: renamed from: a */
    private static Map<String, String> m114729a(List<C17152h> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.emptyMap();
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (C17152h c17152h : list) {
            treeMap.put(c17152h.m114672a(), c17152h.m114673b());
        }
        return treeMap;
    }
}
