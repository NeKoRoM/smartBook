package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes9.dex */
public final class d71 {

    /* JADX INFO: renamed from: a */
    public final int f151316a;

    /* JADX INFO: renamed from: b */
    public final byte[] f151317b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public final Map<String, String> f151318c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final List<hb0> f151319d;

    /* JADX INFO: renamed from: e */
    public final boolean f151320e;

    @Deprecated
    public d71() {
        throw null;
    }

    private d71(int i3, byte[] bArr, @Nullable Map map, @Nullable List list, boolean z2) {
        this.f151316a = i3;
        this.f151317b = bArr;
        this.f151318c = map;
        if (list == null) {
            this.f151319d = null;
        } else {
            this.f151319d = Collections.unmodifiableList(list);
        }
        this.f151320e = z2;
    }

    @Deprecated
    public d71(int i3, byte[] bArr, @Nullable Map map, boolean z2) {
        this(i3, bArr, map, m135247a((Map<String, String>) map), z2);
    }

    public d71(int i3, byte[] bArr, boolean z2, long j3, @Nullable List<hb0> list) {
        this(i3, bArr, m135248a(list), list, z2);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static List<hb0> m135247a(@Nullable Map<String, String> map) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new hb0(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static Map<String, String> m135248a(@Nullable List<hb0> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.emptyMap();
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (hb0 hb0Var : list) {
            treeMap.put(hb0Var.m136943a(), hb0Var.m136944b());
        }
        return treeMap;
    }
}
