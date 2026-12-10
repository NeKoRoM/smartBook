package com.yandex.mobile.ads.impl;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
final class n02 implements kw1 {

    /* JADX INFO: renamed from: b */
    private final j02 f155765b;

    /* JADX INFO: renamed from: c */
    private final long[] f155766c;

    /* JADX INFO: renamed from: d */
    private final Map<String, m02> f155767d;

    /* JADX INFO: renamed from: e */
    private final Map<String, k02> f155768e;

    /* JADX INFO: renamed from: f */
    private final Map<String, String> f155769f;

    public n02(j02 j02Var, HashMap map, HashMap map2, HashMap map3) {
        this.f155765b = j02Var;
        this.f155768e = map2;
        this.f155769f = map3;
        this.f155767d = Collections.unmodifiableMap(map);
        this.f155766c = j02Var.m137645b();
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: a */
    public final int mo135110a() {
        return this.f155766c.length;
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: a */
    public final int mo135111a(long j3) {
        int iM141285a = u12.m141285a(this.f155766c, j3, false);
        if (iM141285a < this.f155766c.length) {
            return iM141285a;
        }
        return -1;
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: a */
    public final long mo135112a(int i3) {
        return this.f155766c[i3];
    }

    @Override // com.yandex.mobile.ads.impl.kw1
    /* JADX INFO: renamed from: b */
    public final List<C22460ss> mo135113b(long j3) {
        return this.f155765b.m137642a(j3, this.f155767d, this.f155768e, this.f155769f);
    }
}
