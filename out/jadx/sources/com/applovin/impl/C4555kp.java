package com.applovin.impl;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.kp */
/* JADX INFO: loaded from: classes11.dex */
final class C4555kp implements InterfaceC4763nl {

    /* JADX INFO: renamed from: a */
    private final C4408gp f55896a;

    /* JADX INFO: renamed from: b */
    private final long[] f55897b;

    /* JADX INFO: renamed from: c */
    private final Map f55898c;

    /* JADX INFO: renamed from: d */
    private final Map f55899d;

    /* JADX INFO: renamed from: f */
    private final Map f55900f;

    public C4555kp(C4408gp c4408gp, Map map, Map map2, Map map3) {
        this.f55896a = c4408gp;
        this.f55899d = map2;
        this.f55900f = map3;
        this.f55898c = map != null ? Collections.unmodifiableMap(map) : Collections.emptyMap();
        this.f55897b = c4408gp.m48343b();
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: a */
    public int mo46228a() {
        return this.f55897b.length;
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: a */
    public int mo46229a(long j3) {
        int iM53923a = AbstractC5288xp.m53923a(this.f55897b, j3, false, false);
        if (iM53923a < this.f55897b.length) {
            return iM53923a;
        }
        return -1;
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: a */
    public long mo46230a(int i3) {
        return this.f55897b[i3];
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: b */
    public List mo46231b(long j3) {
        return this.f55896a.m48340a(j3, this.f55898c, this.f55899d, this.f55900f);
    }
}
