package androidx.media3.exoplayer;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public final class SeekParameters {

    /* JADX INFO: renamed from: c */
    public static final SeekParameters f40805c;

    /* JADX INFO: renamed from: d */
    public static final SeekParameters f40806d;

    /* JADX INFO: renamed from: e */
    public static final SeekParameters f40807e;

    /* JADX INFO: renamed from: f */
    public static final SeekParameters f40808f;

    /* JADX INFO: renamed from: g */
    public static final SeekParameters f40809g;

    /* JADX INFO: renamed from: a */
    public final long f40810a;

    /* JADX INFO: renamed from: b */
    public final long f40811b;

    static {
        SeekParameters seekParameters = new SeekParameters(0L, 0L);
        f40805c = seekParameters;
        f40806d = new SeekParameters(Long.MAX_VALUE, Long.MAX_VALUE);
        f40807e = new SeekParameters(Long.MAX_VALUE, 0L);
        f40808f = new SeekParameters(0L, Long.MAX_VALUE);
        f40809g = seekParameters;
    }

    public SeekParameters(long j3, long j4) {
        Assertions.m32640a(j3 >= 0);
        Assertions.m32640a(j4 >= 0);
        this.f40810a = j3;
        this.f40811b = j4;
    }

    /* JADX INFO: renamed from: a */
    public long m34029a(long j3, long j4, long j5) {
        long j6 = this.f40810a;
        if (j6 == 0 && this.f40811b == 0) {
            return j3;
        }
        long jM32989e1 = Util.m32989e1(j3, j6, Long.MIN_VALUE);
        long jM32978b = Util.m32978b(j3, this.f40811b, Long.MAX_VALUE);
        boolean z2 = false;
        boolean z3 = jM32989e1 <= j4 && j4 <= jM32978b;
        if (jM32989e1 <= j5 && j5 <= jM32978b) {
            z2 = true;
        }
        if (z3 && z2) {
            return Math.abs(j4 - j3) <= Math.abs(j5 - j3) ? j4 : j5;
        }
        if (z3) {
            return j4;
        }
        return z2 ? j5 : jM32989e1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SeekParameters.class != obj.getClass()) {
            return false;
        }
        SeekParameters seekParameters = (SeekParameters) obj;
        return this.f40810a == seekParameters.f40810a && this.f40811b == seekParameters.f40811b;
    }

    public int hashCode() {
        return (((int) this.f40810a) * 31) + ((int) this.f40811b);
    }
}
