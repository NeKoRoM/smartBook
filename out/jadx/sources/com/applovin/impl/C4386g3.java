package com.applovin.impl;

import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.g3 */
/* JADX INFO: loaded from: classes9.dex */
public final class C4386g3 implements InterfaceC4476ij {

    /* JADX INFO: renamed from: a */
    public final int f54606a;

    /* JADX INFO: renamed from: b */
    public final int[] f54607b;

    /* JADX INFO: renamed from: c */
    public final long[] f54608c;

    /* JADX INFO: renamed from: d */
    public final long[] f54609d;

    /* JADX INFO: renamed from: e */
    public final long[] f54610e;

    /* JADX INFO: renamed from: f */
    private final long f54611f;

    public C4386g3(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f54607b = iArr;
        this.f54608c = jArr;
        this.f54609d = jArr2;
        this.f54610e = jArr3;
        int length = iArr.length;
        this.f54606a = length;
        if (length <= 0) {
            this.f54611f = 0L;
        } else {
            int i3 = length - 1;
            this.f54611f = jArr2[i3] + jArr3[i3];
        }
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public InterfaceC4476ij.a mo47397b(long j3) {
        int iM48196c = m48196c(j3);
        C4549kj c4549kj = new C4549kj(this.f54610e[iM48196c], this.f54608c[iM48196c]);
        if (c4549kj.f55886a >= j3 || iM48196c == this.f54606a - 1) {
            return new InterfaceC4476ij.a(c4549kj);
        }
        int i3 = iM48196c + 1;
        return new InterfaceC4476ij.a(c4549kj, new C4549kj(this.f54610e[i3], this.f54608c[i3]));
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public boolean mo47398b() {
        return true;
    }

    /* JADX INFO: renamed from: c */
    public int m48196c(long j3) {
        return AbstractC5288xp.m53961b(this.f54610e, j3, true, true);
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: d */
    public long mo47400d() {
        return this.f54611f;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f54606a + ", sizes=" + Arrays.toString(this.f54607b) + ", offsets=" + Arrays.toString(this.f54608c) + ", timeUs=" + Arrays.toString(this.f54610e) + ", durationsUs=" + Arrays.toString(this.f54609d) + ")";
    }
}
