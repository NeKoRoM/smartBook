package com.facebook.ads.redexgen.core;

import android.util.Pair;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.AM */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC7692AM {
    public static String[] A00 = {"IexUQhYz8RUJUtV2yarZNq98m", "SqA0rybJc2Jt0Ub7DMrjeUwUZAoVo8qv", "DxKx9aNXAj7QPQdQDSbsmk09wXoOPMXu", "S07tUDZ51Jgo3YfQ92rRpWn9afvBt6KZ", "soNl1VU97OXHQ4CjHAobgeJ4Yx1tI1qy", "ZprKdiaQVhEf0JuCZOvliqNdbLoAvnqm", "6MSYafjKTbgzk4635", "p5W86Vx2FooSJmLWV"};
    public static final AbstractC7692AM A01 = new C9191Z8();

    public abstract int A00();

    public abstract int A01();

    public abstract int A04(Object obj);

    public abstract C7690AK A0A(int i3, C7690AK c7690ak, boolean z2);

    public abstract C7691AL A0D(int i3, C7691AL c7691al, boolean z2, long j3);

    public int A02(int i3, int i4, boolean z2) {
        switch (i4) {
            case 0:
                if (i3 == A06(z2)) {
                    return -1;
                }
                return i3 + 1;
            case 1:
                return i3;
            case 2:
                if (i3 == A06(z2)) {
                    return A05(z2);
                }
                return i3 + 1;
            default:
                throw new IllegalStateException();
        }
    }

    public final int A03(int i3, C7690AK c7690ak, C7691AL c7691al, int i4, boolean z2) {
        int i5 = A09(i3, c7690ak).A00;
        int windowIndex = A0B(i5, c7691al).A01;
        if (windowIndex == i3) {
            int iA02 = A02(i5, i4, z2);
            String[] strArr = A00;
            String str = strArr[1];
            String str2 = strArr[3];
            int iCharAt = str.charAt(18);
            int windowIndex2 = str2.charAt(18);
            if (iCharAt != windowIndex2) {
                throw new RuntimeException();
            }
            String[] strArr2 = A00;
            strArr2[7] = "n5aRHXbmzoQSsyEqE";
            strArr2[6] = "TNiQeaFqL1JGSvg6B";
            if (iA02 == -1) {
                return -1;
            }
            int windowIndex3 = A0B(iA02, c7691al).A00;
            return windowIndex3;
        }
        int windowIndex4 = i3 + 1;
        return windowIndex4;
    }

    public int A05(boolean z2) {
        return A0E() ? -1 : 0;
    }

    public int A06(boolean z2) {
        if (A0E()) {
            return -1;
        }
        return A01() - 1;
    }

    public final Pair<Integer, Long> A07(C7691AL c7691al, C7690AK c7690ak, int i3, long j3) {
        return A08(c7691al, c7690ak, i3, j3, 0L);
    }

    public final Pair<Integer, Long> A08(C7691AL c7691al, C7690AK c7690ak, int i3, long j3, long j4) {
        AbstractC8120Hf.A00(i3, 0, A01());
        A0D(i3, c7691al, false, j4);
        if (j3 == C16907C.TIME_UNSET) {
            j3 = c7691al.A01();
            if (j3 == C16907C.TIME_UNSET) {
                return null;
            }
        }
        int i4 = c7691al.A00;
        long periodPositionUs = c7691al.A03() + j3;
        long jA07 = A09(i4, c7690ak).A07();
        while (jA07 != C16907C.TIME_UNSET && periodPositionUs >= jA07 && i4 < c7691al.A01) {
            periodPositionUs -= jA07;
            i4++;
            jA07 = A09(i4, c7690ak).A07();
        }
        return Pair.create(Integer.valueOf(i4), Long.valueOf(periodPositionUs));
    }

    public final C7690AK A09(int i3, C7690AK c7690ak) {
        return A0A(i3, c7690ak, false);
    }

    public final C7691AL A0B(int i3, C7691AL c7691al) {
        return A0C(i3, c7691al, false);
    }

    public final C7691AL A0C(int i3, C7691AL c7691al, boolean z2) {
        return A0D(i3, c7691al, z2, 0L);
    }

    public final boolean A0E() {
        return A01() == 0;
    }

    public final boolean A0F(int i3, C7690AK c7690ak, C7691AL c7691al, int i4, boolean z2) {
        return A03(i3, c7690ak, c7691al, i4, z2) == -1;
    }
}
