package com.yandex.mobile.ads.impl;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.monetization.ads.exo.metadata.id3.MlltFrame;

/* JADX INFO: loaded from: classes11.dex */
final class zv0 implements oq1 {

    /* JADX INFO: renamed from: a */
    private final long[] f162034a;

    /* JADX INFO: renamed from: b */
    private final long[] f162035b;

    /* JADX INFO: renamed from: c */
    private final long f162036c;

    private zv0(long j3, long[] jArr, long[] jArr2) {
        this.f162034a = jArr;
        this.f162035b = jArr2;
        this.f162036c = j3 == C16907C.TIME_UNSET ? u12.m141286a(jArr2[jArr2.length - 1]) : j3;
    }

    /* JADX INFO: renamed from: a */
    private static Pair<Long, Long> m143629a(long j3, long[] jArr, long[] jArr2) {
        int iM141308b = u12.m141308b(jArr, j3, true);
        long j4 = jArr[iM141308b];
        long j5 = jArr2[iM141308b];
        int i3 = iM141308b + 1;
        if (i3 == jArr.length) {
            return Pair.create(Long.valueOf(j4), Long.valueOf(j5));
        }
        long j6 = jArr[i3];
        return Pair.create(Long.valueOf(j3), Long.valueOf(((long) ((j6 == j4 ? 0.0d : (j3 - j4) / (j6 - j4)) * (jArr2[i3] - j5))) + j5));
    }

    /* JADX INFO: renamed from: a */
    public static zv0 m143630a(long j3, MlltFrame mlltFrame, long j4) {
        int length = mlltFrame.f127552f.length;
        int i3 = length + 1;
        long[] jArr = new long[i3];
        long[] jArr2 = new long[i3];
        jArr[0] = j3;
        long j5 = 0;
        jArr2[0] = 0;
        for (int i4 = 1; i4 <= length; i4++) {
            int i5 = i4 - 1;
            j3 += (long) (mlltFrame.f127550d + mlltFrame.f127552f[i5]);
            j5 += (long) (mlltFrame.f127551e + mlltFrame.f127553g[i5]);
            jArr[i4] = j3;
            jArr2[i4] = j5;
        }
        return new zv0(j4, jArr, jArr2);
    }

    @Override // com.yandex.mobile.ads.impl.oq1
    /* JADX INFO: renamed from: a */
    public final long mo135682a() {
        return -1L;
    }

    @Override // com.yandex.mobile.ads.impl.oq1
    /* JADX INFO: renamed from: a */
    public final long mo135683a(long j3) {
        return u12.m141286a(((Long) m143629a(j3, this.f162034a, this.f162035b).second).longValue());
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: b */
    public final lq1.C22016a mo133863b(long j3) {
        long j4 = this.f162036c;
        int i3 = u12.f159069a;
        Pair<Long, Long> pairM143629a = m143629a(u12.m141309b(Math.max(0L, Math.min(j3, j4))), this.f162035b, this.f162034a);
        nq1 nq1Var = new nq1(u12.m141286a(((Long) pairM143629a.first).longValue()), ((Long) pairM143629a.second).longValue());
        return new lq1.C22016a(nq1Var, nq1Var);
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: b */
    public final boolean mo133864b() {
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: c */
    public final long mo133865c() {
        return this.f162036c;
    }
}
