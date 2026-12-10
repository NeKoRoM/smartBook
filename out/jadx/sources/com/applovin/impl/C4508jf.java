package com.applovin.impl;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.applovin.impl.jf */
/* JADX INFO: loaded from: classes2.dex */
final class C4508jf implements InterfaceC4586lj {

    /* JADX INFO: renamed from: a */
    private final long[] f55520a;

    /* JADX INFO: renamed from: b */
    private final long[] f55521b;

    /* JADX INFO: renamed from: c */
    private final long f55522c;

    private C4508jf(long[] jArr, long[] jArr2, long j3) {
        this.f55520a = jArr;
        this.f55521b = jArr2;
        this.f55522c = j3 == C16907C.TIME_UNSET ? AbstractC5117t2.m52559a(jArr2[jArr2.length - 1]) : j3;
    }

    /* JADX INFO: renamed from: a */
    private static Pair m49058a(long j3, long[] jArr, long[] jArr2) {
        int iM53961b = AbstractC5288xp.m53961b(jArr, j3, true, true);
        long j4 = jArr[iM53961b];
        long j5 = jArr2[iM53961b];
        int i3 = iM53961b + 1;
        if (i3 == jArr.length) {
            return Pair.create(Long.valueOf(j4), Long.valueOf(j5));
        }
        long j6 = jArr[i3];
        return Pair.create(Long.valueOf(j3), Long.valueOf(((long) ((j6 == j4 ? 0.0d : (j3 - j4) / (j6 - j4)) * (jArr2[i3] - j5))) + j5));
    }

    /* JADX INFO: renamed from: a */
    public static C4508jf m49059a(long j3, C4472if c4472if, long j4) {
        int length = c4472if.f55214f.length;
        int i3 = length + 1;
        long[] jArr = new long[i3];
        long[] jArr2 = new long[i3];
        jArr[0] = j3;
        long j5 = 0;
        jArr2[0] = 0;
        for (int i4 = 1; i4 <= length; i4++) {
            int i5 = i4 - 1;
            j3 += (long) (c4472if.f55212c + c4472if.f55214f[i5]);
            j5 += (long) (c4472if.f55213d + c4472if.f55215g[i5]);
            jArr[i4] = j3;
            jArr2[i4] = j5;
        }
        return new C4508jf(jArr, jArr2, j4);
    }

    @Override // com.applovin.impl.InterfaceC4586lj
    /* JADX INFO: renamed from: a */
    public long mo47396a(long j3) {
        return AbstractC5117t2.m52559a(((Long) m49058a(j3, this.f55520a, this.f55521b).second).longValue());
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public InterfaceC4476ij.a mo47397b(long j3) {
        Pair pairM49058a = m49058a(AbstractC5117t2.m52560b(AbstractC5288xp.m53964b(j3, 0L, this.f55522c)), this.f55521b, this.f55520a);
        return new InterfaceC4476ij.a(new C4549kj(AbstractC5117t2.m52559a(((Long) pairM49058a.first).longValue()), ((Long) pairM49058a.second).longValue()));
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: b */
    public boolean mo47398b() {
        return true;
    }

    @Override // com.applovin.impl.InterfaceC4586lj
    /* JADX INFO: renamed from: c */
    public long mo47399c() {
        return -1L;
    }

    @Override // com.applovin.impl.InterfaceC4476ij
    /* JADX INFO: renamed from: d */
    public long mo47400d() {
        return this.f55522c;
    }
}
