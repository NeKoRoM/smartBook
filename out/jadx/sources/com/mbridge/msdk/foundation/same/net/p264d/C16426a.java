package com.mbridge.msdk.foundation.same.net.p264d;

import com.mbridge.msdk.tracker.network.C17152h;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.d.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C16426a {

    /* JADX INFO: renamed from: a */
    public final byte[] f123208a;

    /* JADX INFO: renamed from: b */
    public final List<C17152h> f123209b;

    /* JADX INFO: renamed from: c */
    public final Map<String, String> f123210c;

    /* JADX INFO: renamed from: d */
    public final int f123211d;

    public C16426a(int i3, byte[] bArr, List<C17152h> list) {
        this(i3, bArr, m112569a(list), list);
    }

    private C16426a(int i3, byte[] bArr, Map<String, String> map, List<C17152h> list) {
        this.f123211d = i3;
        this.f123208a = bArr;
        this.f123210c = map;
        if (list == null) {
            this.f123209b = null;
        } else {
            this.f123209b = Collections.unmodifiableList(list);
        }
    }

    /* JADX INFO: renamed from: a */
    private static Map<String, String> m112569a(List<C17152h> list) {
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
