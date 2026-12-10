package com.applovin.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.b3 */
/* JADX INFO: loaded from: classes5.dex */
final class C4200b3 implements InterfaceC4763nl {

    /* JADX INFO: renamed from: a */
    private final List f53223a;

    public C4200b3(List list) {
        this.f53223a = list;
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
        return j3 >= 0 ? this.f53223a : Collections.emptyList();
    }
}
