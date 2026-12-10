package com.google.common.math;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import java.math.RoundingMode;
import okhttp3.internal.http2.Http2Connection;

/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class IntMath {

    /* JADX INFO: renamed from: a */
    static final byte[] f87881a = {9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0};

    /* JADX INFO: renamed from: b */
    static final int[] f87882b = {1, 10, 100, 1000, 10000, DefaultOggSeeker.MATCH_BYTE_RANGE, 1000000, 10000000, 100000000, Http2Connection.DEGRADED_PONG_TIMEOUT_NS};

    /* JADX INFO: renamed from: c */
    static final int[] f87883c = {3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: d */
    private static final int[] f87884d = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600};

    /* JADX INFO: renamed from: e */
    static int[] f87885e = {Integer.MAX_VALUE, Integer.MAX_VALUE, 65536, 2345, 477, 193, InterfaceC13347c3.d.b.f99517h, 75, 58, 49, 43, 39, 37, 35, 34, 34, 33};

    /* JADX INFO: renamed from: com.google.common.math.IntMath$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C113641 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f87886a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f87886a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87886a[RoundingMode.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87886a[RoundingMode.FLOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87886a[RoundingMode.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87886a[RoundingMode.CEILING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87886a[RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f87886a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f87886a[RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m81574a(int i3, int i4) {
        MathPreconditions.m81590c(C13832nb.f102296q, i3);
        MathPreconditions.m81590c(CampaignEx.JSON_KEY_AD_K, i4);
        int i5 = 0;
        Preconditions.m79294h(i4 <= i3, "k (%s) > n (%s)", i4, i3);
        if (i4 > (i3 >> 1)) {
            i4 = i3 - i4;
        }
        int[] iArr = f87885e;
        if (i4 >= iArr.length || i3 > iArr[i4]) {
            return Integer.MAX_VALUE;
        }
        if (i4 == 0) {
            return 1;
        }
        if (i4 == 1) {
            return i3;
        }
        long j3 = 1;
        while (i5 < i4) {
            long j4 = j3 * ((long) (i3 - i5));
            i5++;
            j3 = j4 / ((long) i5);
        }
        return (int) j3;
    }

    /* JADX INFO: renamed from: b */
    public static int m81575b(int i3, int i4) {
        long j3 = ((long) i3) + ((long) i4);
        int i5 = (int) j3;
        MathPreconditions.m81589b(j3 == ((long) i5), "checkedAdd", i3, i4);
        return i5;
    }

    /* JADX INFO: renamed from: c */
    public static int m81576c(int i3, int i4) {
        long j3 = ((long) i3) * ((long) i4);
        int i5 = (int) j3;
        MathPreconditions.m81589b(j3 == ((long) i5), "checkedMultiply", i3, i4);
        return i5;
    }

    /* JADX INFO: renamed from: d */
    public static int m81577d(int i3, int i4, RoundingMode roundingMode) {
        Preconditions.m79303q(roundingMode);
        if (i4 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i5 = i3 / i4;
        int i6 = i3 - (i4 * i5);
        if (i6 == 0) {
            return i5;
        }
        int i7 = ((i3 ^ i4) >> 31) | 1;
        switch (C113641.f87886a[roundingMode.ordinal()]) {
            case 1:
                MathPreconditions.m81593f(i6 == 0);
                return i5;
            case 2:
                return i5;
            case 3:
                if (i7 >= 0) {
                    return i5;
                }
                break;
            case 4:
                break;
            case 5:
                if (i7 <= 0) {
                    return i5;
                }
                break;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i6);
                int iAbs2 = iAbs - (Math.abs(i4) - iAbs);
                if (iAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP) {
                        if (!((roundingMode == RoundingMode.HALF_EVEN) & ((i5 & 1) != 0))) {
                            return i5;
                        }
                    }
                } else if (iAbs2 <= 0) {
                    return i5;
                }
            default:
                throw new AssertionError();
        }
        return i5 + i7;
    }

    /* JADX INFO: renamed from: e */
    public static int m81578e(int i3) {
        MathPreconditions.m81590c(C13832nb.f102296q, i3);
        int[] iArr = f87884d;
        if (i3 < iArr.length) {
            return iArr[i3];
        }
        return Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m81579f(int i3) {
        return (i3 > 0) & ((i3 & (i3 + (-1))) == 0);
    }

    /* JADX INFO: renamed from: g */
    static int m81580g(int i3, int i4) {
        return (~(~(i3 - i4))) >>> 31;
    }

    /* JADX INFO: renamed from: h */
    public static int m81581h(int i3, RoundingMode roundingMode) {
        MathPreconditions.m81592e("x", i3);
        switch (C113641.f87886a[roundingMode.ordinal()]) {
            case 1:
                MathPreconditions.m81593f(m81579f(i3));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i3 - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i3);
                return (31 - iNumberOfLeadingZeros) + m81580g((-1257966797) >>> iNumberOfLeadingZeros, i3);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i3);
    }

    /* JADX INFO: renamed from: i */
    public static int m81582i(int i3, int i4) {
        if (i4 > 0) {
            int i5 = i3 % i4;
            return i5 >= 0 ? i5 : i5 + i4;
        }
        StringBuilder sb = new StringBuilder(31);
        sb.append("Modulus ");
        sb.append(i4);
        sb.append(" must be > 0");
        throw new ArithmeticException(sb.toString());
    }

    /* JADX INFO: renamed from: j */
    public static int m81583j(int i3, int i4) {
        return Ints.m81719m(((long) i3) + ((long) i4));
    }
}
