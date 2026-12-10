package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.lb */
/* JADX INFO: loaded from: classes14.dex */
public final class C4578lb implements InterfaceC4476ij {

    /* JADX INFO: renamed from: a */
    private final long[] f56062a;

    /* JADX INFO: renamed from: b */
    private final long[] f56063b;

    /* JADX INFO: renamed from: c */
    private final long f56064c;

    /* JADX INFO: renamed from: d */
    private final boolean f56065d;

    public C4578lb(long[] jArr, long[] jArr2, long j3) {
        AbstractC4198b1.m46366a(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z2 = length > 0;
        this.f56065d = z2;
        if (!z2 || jArr2[0] <= 0) {
            this.f56062a = jArr;
            this.f56063b = jArr2;
        } else {
            int i3 = length + 1;
            long[] jArr3 = new long[i3];
            this.f56062a = jArr3;
            long[] jArr4 = new long[i3];
            this.f56063b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f56064c = j3;
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public InterfaceC4476ij.a mo47397b(long j3) {
        if (!this.f56065d) {
            return new InterfaceC4476ij.a(C4549kj.f55885c);
        }
        int iM53961b = AbstractC5288xp.m53961b(this.f56063b, j3, true, true);
        C4549kj c4549kj = new C4549kj(this.f56063b[iM53961b], this.f56062a[iM53961b]);
        if (c4549kj.f55886a == j3 || iM53961b == this.f56063b.length - 1) {
            return new InterfaceC4476ij.a(c4549kj);
        }
        int i3 = iM53961b + 1;
        return new InterfaceC4476ij.a(c4549kj, new C4549kj(this.f56063b[i3], this.f56062a[i3]));
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public boolean mo47398b() {
        return this.f56065d;
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: d */
    public long mo47400d() {
        return this.f56064c;
    }
}
