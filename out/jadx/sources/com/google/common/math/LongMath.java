package com.google.common.math;

import com.applovin.exoplayer2.common.base.Ascii;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.math.RoundingMode;
import okhttp3.internal.connection.RealConnection;

/* JADX INFO: loaded from: classes8.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class LongMath {

    /* JADX INFO: renamed from: a */
    static final byte[] f87891a = {19, Ascii.DC2, Ascii.DC2, Ascii.DC2, Ascii.DC2, 17, 17, 17, Ascii.DLE, Ascii.DLE, Ascii.DLE, Ascii.f52489SI, Ascii.f52489SI, Ascii.f52489SI, Ascii.f52489SI, Ascii.f52490SO, Ascii.f52490SO, Ascii.f52490SO, Ascii.f52480CR, Ascii.f52480CR, Ascii.f52480CR, Ascii.f52482FF, Ascii.f52482FF, Ascii.f52482FF, Ascii.f52482FF, Ascii.f52493VT, Ascii.f52493VT, Ascii.f52493VT, 10, 10, 10, 9, 9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0};

    /* JADX INFO: renamed from: b */
    static final long[] f87892b = {1, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, C16907C.NANOS_PER_SECOND, RealConnection.IDLE_CONNECTION_HEALTHY_NS, 100000000000L, 1000000000000L, 10000000000000L, 100000000000000L, 1000000000000000L, 10000000000000000L, 100000000000000000L, 1000000000000000000L};

    /* JADX INFO: renamed from: c */
    static final long[] f87893c = {3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, 3162277660L, 31622776601L, 316227766016L, 3162277660168L, 31622776601683L, 316227766016837L, 3162277660168379L, 31622776601683793L, 316227766016837933L, 3162277660168379331L};

    /* JADX INFO: renamed from: d */
    static final long[] f87894d = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600, 6227020800L, 87178291200L, 1307674368000L, 20922789888000L, 355687428096000L, 6402373705728000L, 121645100408832000L, 2432902008176640000L};

    /* JADX INFO: renamed from: e */
    static final int[] f87895e = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, 3810779, 121977, 16175, 4337, 1733, 887, 534, 361, 265, InterfaceC13347c3.c.b.f99508g, 169, 143, 125, InterfaceC13347c3.d.b.f99518i, 101, 94, 88, 83, 79, 76, 74, 72, 70, 69, 68, 67, 67, 66, 66, 66, 66};

    /* JADX INFO: renamed from: f */
    static final int[] f87896f = {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, 2642246, 86251, 11724, 3218, 1313, 684, 419, 287, 214, 169, 139, 119, 105, 95, 87, 81, 76, 73, 70, 68, 66, 64, 63, 62, 62, 61, 61, 61};

    /* JADX INFO: renamed from: g */
    private static final long[][] f87897g = {new long[]{291830, 126401071349994536L}, new long[]{885594168, 725270293939359937L, 3569819667048198375L}, new long[]{273919523040L, 15, 7363882082L, 992620450144556L}, new long[]{47636622961200L, 2, 2570940, 211991001, 3749873356L}, new long[]{7999252175582850L, 2, 4130806001517L, 149795463772692060L, 186635894390467037L, 3967304179347715805L}, new long[]{585226005592931976L, 2, 123635709730000L, 9233062284813009L, 43835965440333360L, 761179012939631437L, 1263739024124850375L}, new long[]{Long.MAX_VALUE, 2, 325, 9375, 28178, 450775, 9780504, 1795265022}};

    /* JADX INFO: renamed from: com.google.common.math.LongMath$1 */
    /* JADX INFO: loaded from: classes5.dex */
    static /* synthetic */ class C113661 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f87898a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f87898a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87898a[RoundingMode.DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87898a[RoundingMode.FLOOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87898a[RoundingMode.UP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87898a[RoundingMode.CEILING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87898a[RoundingMode.HALF_DOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f87898a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f87898a[RoundingMode.HALF_EVEN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private enum MillerRabinTester {
        SMALL { // from class: com.google.common.math.LongMath.MillerRabinTester.1
        },
        LARGE { // from class: com.google.common.math.LongMath.MillerRabinTester.2
        };

        /* synthetic */ MillerRabinTester(C113661 c113661) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m81584a(long j3, long j4, RoundingMode roundingMode) {
        Preconditions.m79303q(roundingMode);
        long j5 = j3 / j4;
        long j6 = j3 - (j4 * j5);
        if (j6 == 0) {
            return j5;
        }
        int i3 = ((int) ((j3 ^ j4) >> 63)) | 1;
        switch (C113661.f87898a[roundingMode.ordinal()]) {
            case 1:
                MathPreconditions.m81593f(j6 == 0);
                return j5;
            case 2:
                return j5;
            case 3:
                if (i3 >= 0) {
                    return j5;
                }
                break;
            case 4:
                break;
            case 5:
                if (i3 <= 0) {
                    return j5;
                }
                break;
            case 6:
            case 7:
            case 8:
                long jAbs = Math.abs(j6);
                long jAbs2 = jAbs - (Math.abs(j4) - jAbs);
                if (jAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j5) == 0)) {
                        return j5;
                    }
                } else if (jAbs2 <= 0) {
                    return j5;
                }
            default:
                throw new AssertionError();
        }
        return j5 + ((long) i3);
    }

    /* JADX INFO: renamed from: b */
    public static long m81585b(long j3, long j4) {
        MathPreconditions.m81591d("a", j3);
        MathPreconditions.m81591d(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, j4);
        if (j3 == 0) {
            return j4;
        }
        if (j4 == 0) {
            return j3;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j3);
        long jNumberOfTrailingZeros = j3 >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j4);
        long j5 = j4 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j5) {
            long j6 = jNumberOfTrailingZeros - j5;
            long j7 = (j6 >> 63) & j6;
            long j8 = (j6 - j7) - j7;
            j5 += j7;
            jNumberOfTrailingZeros = j8 >> Long.numberOfTrailingZeros(j8);
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    /* JADX INFO: renamed from: c */
    public static long m81586c(long j3, long j4) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j3) + Long.numberOfLeadingZeros(~j3) + Long.numberOfLeadingZeros(j4) + Long.numberOfLeadingZeros(~j4);
        if (iNumberOfLeadingZeros > 65) {
            return j3 * j4;
        }
        long j5 = ((j3 ^ j4) >>> 63) + Long.MAX_VALUE;
        if ((iNumberOfLeadingZeros < 64) || ((j4 == Long.MIN_VALUE) & (j3 < 0))) {
            return j5;
        }
        long j6 = j3 * j4;
        return (j3 == 0 || j6 / j3 == j4) ? j6 : j5;
    }
}
