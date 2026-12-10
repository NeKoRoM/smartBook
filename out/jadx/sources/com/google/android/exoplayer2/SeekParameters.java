package com.google.android.exoplayer2;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class SeekParameters {

    /* JADX INFO: renamed from: c */
    public static final SeekParameters f74083c;

    /* JADX INFO: renamed from: d */
    public static final SeekParameters f74084d;

    /* JADX INFO: renamed from: e */
    public static final SeekParameters f74085e;

    /* JADX INFO: renamed from: f */
    public static final SeekParameters f74086f;

    /* JADX INFO: renamed from: g */
    public static final SeekParameters f74087g;

    /* JADX INFO: renamed from: a */
    public final long f74088a;

    /* JADX INFO: renamed from: b */
    public final long f74089b;

    static {
        SeekParameters seekParameters = new SeekParameters(0L, 0L);
        f74083c = seekParameters;
        f74084d = new SeekParameters(Long.MAX_VALUE, Long.MAX_VALUE);
        f74085e = new SeekParameters(Long.MAX_VALUE, 0L);
        f74086f = new SeekParameters(0L, Long.MAX_VALUE);
        f74087g = seekParameters;
    }

    public SeekParameters(long j3, long j4) {
        Assertions.m73582a(j3 >= 0);
        Assertions.m73582a(j4 >= 0);
        this.f74088a = j3;
        this.f74089b = j4;
    }

    /* JADX INFO: renamed from: a */
    public long m68037a(long j3, long j4, long j5) {
        long j6 = this.f74088a;
        if (j6 == 0 && this.f74089b == 0) {
            return j3;
        }
        long jM74006Y0 = Util.m74006Y0(j3, j6, Long.MIN_VALUE);
        long jM74012b = Util.m74012b(j3, this.f74089b, Long.MAX_VALUE);
        boolean z2 = false;
        boolean z3 = jM74006Y0 <= j4 && j4 <= jM74012b;
        if (jM74006Y0 <= j5 && j5 <= jM74012b) {
            z2 = true;
        }
        if (z3 && z2) {
            return Math.abs(j4 - j3) <= Math.abs(j5 - j3) ? j4 : j5;
        }
        if (z3) {
            return j4;
        }
        return z2 ? j5 : jM74006Y0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SeekParameters.class != obj.getClass()) {
            return false;
        }
        SeekParameters seekParameters = (SeekParameters) obj;
        return this.f74088a == seekParameters.f74088a && this.f74089b == seekParameters.f74089b;
    }

    public int hashCode() {
        return (((int) this.f74088a) * 31) + ((int) this.f74089b);
    }
}
