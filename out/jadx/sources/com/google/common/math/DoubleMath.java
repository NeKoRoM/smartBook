package com.google.common.math;

import com.google.common.annotations.GwtCompatible;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes10.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class DoubleMath {

    /* JADX INFO: renamed from: a */
    private static final double f87878a = Math.log(2.0d);

    /* JADX INFO: renamed from: b */
    static final double[] f87879b = {1.0d, 2.0922789888E13d, 2.631308369336935E35d, 1.2413915592536073E61d, 1.2688693218588417E89d, 7.156945704626381E118d, 9.916779348709496E149d, 1.974506857221074E182d, 3.856204823625804E215d, 5.5502938327393044E249d, 4.7147236359920616E284d};

    /* JADX INFO: renamed from: com.google.common.math.DoubleMath$1 */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class C113631 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f87880a;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f87880a = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87880a[RoundingMode.FLOOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87880a[RoundingMode.CEILING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87880a[RoundingMode.DOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87880a[RoundingMode.UP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87880a[RoundingMode.HALF_EVEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f87880a[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f87880a[RoundingMode.HALF_DOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81568a(double d3) {
        return DoubleUtils.m81573c(d3) && (d3 == 0.0d || 52 - Long.numberOfTrailingZeros(DoubleUtils.m81572b(d3)) <= Math.getExponent(d3));
    }

    /* JADX INFO: renamed from: b */
    static double m81569b(double d3, RoundingMode roundingMode) {
        if (!DoubleUtils.m81573c(d3)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (C113631.f87880a[roundingMode.ordinal()]) {
            case 1:
                MathPreconditions.m81593f(m81568a(d3));
                return d3;
            case 2:
                return (d3 >= 0.0d || m81568a(d3)) ? d3 : ((long) d3) - 1;
            case 3:
                return (d3 <= 0.0d || m81568a(d3)) ? d3 : ((long) d3) + 1;
            case 4:
                return d3;
            case 5:
                if (m81568a(d3)) {
                    return d3;
                }
                return ((long) d3) + ((long) (d3 > 0.0d ? 1 : -1));
            case 6:
                return Math.rint(d3);
            case 7:
                double dRint = Math.rint(d3);
                return Math.abs(d3 - dRint) == 0.5d ? d3 + Math.copySign(0.5d, d3) : dRint;
            case 8:
                double dRint2 = Math.rint(d3);
                return Math.abs(d3 - dRint2) == 0.5d ? d3 : dRint2;
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: c */
    public static long m81570c(double d3, RoundingMode roundingMode) {
        double dM81569b = m81569b(d3, roundingMode);
        MathPreconditions.m81588a(((-9.223372036854776E18d) - dM81569b < 1.0d) & (dM81569b < 9.223372036854776E18d), d3, roundingMode);
        return (long) dM81569b;
    }
}
