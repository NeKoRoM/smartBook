package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.jj */
/* JADX INFO: loaded from: classes2.dex */
public final class C4512jj {

    /* JADX INFO: renamed from: c */
    public static final C4512jj f55539c;

    /* JADX INFO: renamed from: d */
    public static final C4512jj f55540d;

    /* JADX INFO: renamed from: e */
    public static final C4512jj f55541e;

    /* JADX INFO: renamed from: f */
    public static final C4512jj f55542f;

    /* JADX INFO: renamed from: g */
    public static final C4512jj f55543g;

    /* JADX INFO: renamed from: a */
    public final long f55544a;

    /* JADX INFO: renamed from: b */
    public final long f55545b;

    static {
        C4512jj c4512jj = new C4512jj(0L, 0L);
        f55539c = c4512jj;
        f55540d = new C4512jj(Long.MAX_VALUE, Long.MAX_VALUE);
        f55541e = new C4512jj(Long.MAX_VALUE, 0L);
        f55542f = new C4512jj(0L, Long.MAX_VALUE);
        f55543g = c4512jj;
    }

    public C4512jj(long j3, long j4) {
        AbstractC4198b1.m46366a(j3 >= 0);
        AbstractC4198b1.m46366a(j4 >= 0);
        this.f55544a = j3;
        this.f55545b = j4;
    }

    /* JADX INFO: renamed from: a */
    public long m49080a(long j3, long j4, long j5) {
        long j6 = this.f55544a;
        if (j6 == 0 && this.f55545b == 0) {
            return j3;
        }
        long jM53984d = AbstractC5288xp.m53984d(j3, j6, Long.MIN_VALUE);
        long jM53926a = AbstractC5288xp.m53926a(j3, this.f55545b, Long.MAX_VALUE);
        boolean z2 = false;
        boolean z3 = jM53984d <= j4 && j4 <= jM53926a;
        if (jM53984d <= j5 && j5 <= jM53926a) {
            z2 = true;
        }
        if (z3 && z2) {
            return Math.abs(j4 - j3) <= Math.abs(j5 - j3) ? j4 : j5;
        }
        if (z3) {
            return j4;
        }
        return z2 ? j5 : jM53984d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4512jj.class != obj.getClass()) {
            return false;
        }
        C4512jj c4512jj = (C4512jj) obj;
        return this.f55544a == c4512jj.f55544a && this.f55545b == c4512jj.f55545b;
    }

    public int hashCode() {
        return (((int) this.f55544a) * 31) + ((int) this.f55545b);
    }
}
