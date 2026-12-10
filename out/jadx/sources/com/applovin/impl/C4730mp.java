package com.applovin.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.mp */
/* JADX INFO: loaded from: classes14.dex */
final class C4730mp implements InterfaceC4763nl {

    /* JADX INFO: renamed from: b */
    public static final C4730mp f56810b = new C4730mp();

    /* JADX INFO: renamed from: a */
    private final List f56811a;

    private C4730mp() {
        this.f56811a = Collections.emptyList();
    }

    public C4730mp(C4124a5 c4124a5) {
        this.f56811a = Collections.singletonList(c4124a5);
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: a */
    public int mo46228a() {
        return 1;
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: a */
    public int mo46229a(long j3) {
        return j3 < 0 ? 0 : -1;
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: a */
    public long mo46230a(int i3) {
        AbstractC4198b1.m46366a(i3 == 0);
        return 0L;
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: b */
    public List mo46231b(long j3) {
        return j3 >= 0 ? this.f56811a : Collections.emptyList();
    }
}
