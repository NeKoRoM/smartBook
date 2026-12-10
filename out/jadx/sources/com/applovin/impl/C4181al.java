package com.applovin.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.al */
/* JADX INFO: loaded from: classes14.dex */
final class C4181al implements InterfaceC4763nl {

    /* JADX INFO: renamed from: a */
    private final List f53144a;

    /* JADX INFO: renamed from: b */
    private final List f53145b;

    public C4181al(List list, List list2) {
        this.f53144a = list;
        this.f53145b = list2;
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: a */
    public int mo46228a() {
        return this.f53145b.size();
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: a */
    public int mo46229a(long j3) {
        int iM53919a = AbstractC5288xp.m53919a(this.f53145b, (Comparable) Long.valueOf(j3), false, false);
        if (iM53919a < this.f53145b.size()) {
            return iM53919a;
        }
        return -1;
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: a */
    public long mo46230a(int i3) {
        AbstractC4198b1.m46366a(i3 >= 0);
        AbstractC4198b1.m46366a(i3 < this.f53145b.size());
        return ((Long) this.f53145b.get(i3)).longValue();
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: b */
    public List mo46231b(long j3) {
        int iM53959b = AbstractC5288xp.m53959b(this.f53145b, (Comparable) Long.valueOf(j3), true, false);
        return iM53959b == -1 ? Collections.emptyList() : (List) this.f53144a.get(iM53959b);
    }
}
