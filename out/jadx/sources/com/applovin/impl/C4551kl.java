package com.applovin.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.kl */
/* JADX INFO: loaded from: classes11.dex */
final class C4551kl implements InterfaceC4763nl {

    /* JADX INFO: renamed from: a */
    private final C4124a5[] f55890a;

    /* JADX INFO: renamed from: b */
    private final long[] f55891b;

    public C4551kl(C4124a5[] c4124a5Arr, long[] jArr) {
        this.f55890a = c4124a5Arr;
        this.f55891b = jArr;
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: a */
    public int mo46228a() {
        return this.f55891b.length;
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: a */
    public int mo46229a(long j3) {
        int iM53923a = AbstractC5288xp.m53923a(this.f55891b, j3, false, false);
        if (iM53923a < this.f55891b.length) {
            return iM53923a;
        }
        return -1;
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: a */
    public long mo46230a(int i3) {
        AbstractC4198b1.m46366a(i3 >= 0);
        AbstractC4198b1.m46366a(i3 < this.f55891b.length);
        return this.f55891b[i3];
    }

    @Override // com.applovin.impl.InterfaceC4763nl
    /* JADX INFO: renamed from: b */
    public List mo46231b(long j3) {
        C4124a5 c4124a5;
        int iM53961b = AbstractC5288xp.m53961b(this.f55891b, j3, true, false);
        return (iM53961b == -1 || (c4124a5 = this.f55890a[iM53961b]) == C4124a5.f52824s) ? Collections.emptyList() : Collections.singletonList(c4124a5);
    }
}
