package com.bytedance.sdk.openadsdk.p148EH;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.EH.Sg */
/* JADX INFO: loaded from: classes12.dex */
public class C6265Sg {
    public static int AlY = 2;

    /* JADX INFO: renamed from: Sg */
    public static int f65205Sg = 0;
    public static int YFl = -1;

    /* JADX INFO: renamed from: tN */
    public static int f65206tN = 1;

    /* JADX INFO: renamed from: wN */
    public static int f65207wN = 3;

    /* JADX INFO: renamed from: vc */
    private int f65209vc = YFl;
    private long DSW = 0;
    private long qsH = 0;
    private final List<C6266tN> NjR = new ArrayList();

    /* JADX INFO: renamed from: nc */
    private long f65208nc = 0;

    public void AlY(long j3) {
        int i3 = this.f65209vc;
        if (i3 == YFl || i3 != AlY) {
            return;
        }
        this.f65209vc = f65206tN;
        this.NjR.add(new C6266tN(this.f65208nc, j3));
        this.f65208nc = 0L;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57971Sg(long j3) {
        int i3;
        int i4 = this.f65209vc;
        if (i4 == YFl || i4 == (i3 = f65207wN)) {
            return;
        }
        this.f65209vc = i3;
        this.qsH = j3;
    }

    public int YFl() {
        return this.f65209vc;
    }

    public long YFl(long j3, long j4) {
        long j5;
        long j6;
        long jM57975Sg;
        long j7 = this.qsH;
        if (j7 != 0 && j3 > j7) {
            return 0L;
        }
        int i3 = 0;
        for (C6266tN c6266tN : this.NjR) {
            if (c6266tN.m57975Sg() > j3) {
                if (j3 < c6266tN.YFl()) {
                    j6 = i3;
                    jM57975Sg = c6266tN.m57975Sg() - c6266tN.YFl();
                } else {
                    j6 = i3;
                    jM57975Sg = c6266tN.m57975Sg() - j3;
                }
                i3 = (int) (j6 + jM57975Sg);
            }
        }
        long j8 = this.DSW;
        if (j8 < j3) {
            long j9 = this.f65208nc;
            if (j9 == 0) {
                j9 = this.qsH;
                if (j9 == 0) {
                    j5 = j4 - j3;
                }
            } else if (j9 <= j3) {
                return 0L;
            }
            return (j9 - j3) - ((long) i3);
        }
        long j10 = this.f65208nc;
        if (j10 == 0) {
            j10 = this.qsH;
            if (j10 == 0) {
                j5 = j4 - j8;
            }
        } else if (j10 <= j8) {
            return 0L;
        }
        return (j10 - j8) - ((long) i3);
        return j5 - ((long) i3);
    }

    public void YFl(long j3) {
        this.f65209vc = f65205Sg;
        this.DSW = j3;
    }

    /* JADX INFO: renamed from: tN */
    public void m57972tN(long j3) {
        int i3;
        int i4 = this.f65209vc;
        if (i4 == YFl || i4 == (i3 = AlY) || i4 == f65207wN) {
            return;
        }
        this.f65209vc = i3;
        this.f65208nc = j3;
    }
}
