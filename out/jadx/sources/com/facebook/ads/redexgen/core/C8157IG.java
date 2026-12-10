package com.facebook.ads.redexgen.core;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.IG */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8157IG {
    public static String[] A03 = {"tICFAL4tVN9N09RnRvbve", "jaSc1", "IvrnX7ho1ftONDMTmSFi", "OR9MpsR11Z2GGOOmL2LcTaYcXEhohoKR", "D3KVpbGnPeieQhxvT98TBR9XUfKWbPsR", "YldczgdroHyloTUU", "n2r7gPtS6", "vBEfvOWQetlKE"};
    public long A00;
    public long A01;
    public volatile long A02 = C16907C.TIME_UNSET;

    public C8157IG(long j3) {
        A02(j3);
    }

    public static long A00(long j3) {
        return (1000000 * j3) / 90000;
    }

    public static long A01(long j3) {
        return (90000 * j3) / 1000000;
    }

    private final synchronized void A02(long j3) {
        AbstractC8120Hf.A04(this.A02 == C16907C.TIME_UNSET);
        this.A00 = j3;
    }

    public final long A03() {
        return this.A00;
    }

    public final long A04() {
        if (this.A02 == C16907C.TIME_UNSET) {
            return this.A00 != Long.MAX_VALUE ? this.A00 : C16907C.TIME_UNSET;
        }
        long j3 = this.A02;
        long j4 = this.A01;
        if (A03[6].length() != 9) {
            throw new RuntimeException();
        }
        A03[0] = "S4Uu90kHlMHmRsyiW8kTjIwq7rEI2";
        return j4 + j3;
    }

    public final long A05() {
        if (this.A00 == Long.MAX_VALUE) {
            return 0L;
        }
        return this.A02 == C16907C.TIME_UNSET ? C16907C.TIME_UNSET : this.A01;
    }

    public final long A06(long j3) {
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        if (this.A02 != C16907C.TIME_UNSET) {
            this.A02 = j3;
        } else {
            if (this.A00 != Long.MAX_VALUE) {
                this.A01 = this.A00 - j3;
            }
            synchronized (this) {
                this.A02 = j3;
                notifyAll();
            }
        }
        return this.A01 + j3;
    }

    public final long A07(long j3) {
        if (j3 == C16907C.TIME_UNSET) {
            return C16907C.TIME_UNSET;
        }
        if (this.A02 != C16907C.TIME_UNSET) {
            long jA01 = A01(this.A02);
            long closestWrapCount = (4294967296L + jA01) / 8589934592L;
            long j4 = ((closestWrapCount - 1) * 8589934592L) + j3;
            long j5 = (8589934592L * closestWrapCount) + j3;
            long lastPts = j4 - jA01;
            long jAbs = Math.abs(lastPts);
            long lastPts2 = j5 - jA01;
            if (jAbs >= Math.abs(lastPts2)) {
                j4 = j5;
            }
            j3 = j4;
        }
        long closestWrapCount2 = A00(j3);
        if (A03[1].length() != 5) {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[2] = "xHymioxphqEWgFXMAMEG";
        strArr[7] = "XkLzVUm880jPf";
        return A06(closestWrapCount2);
    }

    public final void A08() {
        this.A02 = C16907C.TIME_UNSET;
    }
}
