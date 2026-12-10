package androidx.compose.animation.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001a7\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a7\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a/\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a/\u0010\u0012\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0011\u001a7\u0010\u0014\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a?\u0010\u0017\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"", "stiffness", "dampingRatio", "initialVelocity", "initialDisplacement", "delta", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FFFFF)J", "", "a", "(DDDDD)J", "Landroidx/compose/animation/core/ComplexDouble;", "firstRoot", "p0", "v0", "g", "(Landroidx/compose/animation/core/ComplexDouble;DDD)D", "c", "secondRoot", "e", "(Landroidx/compose/animation/core/ComplexDouble;Landroidx/compose/animation/core/ComplexDouble;DDD)D", "initialPosition", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/animation/core/ComplexDouble;Landroidx/compose/animation/core/ComplexDouble;DDDD)J", "animation-core_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SpringEstimationKt {
    /* JADX INFO: renamed from: a */
    public static final long m3506a(double d3, double d4, double d5, double d6, double d7) {
        double dSqrt = 2.0d * d4 * Math.sqrt(d3);
        double d8 = (dSqrt * dSqrt) - (4.0d * d3);
        double d9 = -dSqrt;
        ComplexDouble complexDoubleM3337a = ComplexDoubleKt.m3337a(d8);
        complexDoubleM3337a._real += d9;
        complexDoubleM3337a._real *= 0.5d;
        complexDoubleM3337a._imaginary *= 0.5d;
        ComplexDouble complexDoubleM3337a2 = ComplexDoubleKt.m3337a(d8);
        double d10 = -1;
        complexDoubleM3337a2._real *= d10;
        complexDoubleM3337a2._imaginary *= d10;
        complexDoubleM3337a2._real += d9;
        complexDoubleM3337a2._real *= 0.5d;
        complexDoubleM3337a2._imaginary *= 0.5d;
        return m3509d(complexDoubleM3337a, complexDoubleM3337a2, d4, d5, d6, d7);
    }

    /* JADX INFO: renamed from: b */
    public static final long m3507b(float f3, float f4, float f5, float f6, float f7) {
        if (f4 == 0.0f) {
            return 9223372036854L;
        }
        return m3506a(f3, f4, f5, f6, f7);
    }

    /* JADX INFO: renamed from: c */
    private static final double m3508c(ComplexDouble complexDouble, double d3, double d4, double d5) {
        double d6 = d5;
        double d7 = complexDouble.get_real();
        double d8 = d7 * d3;
        double d9 = d4 - d8;
        double dLog = Math.log(Math.abs(d6 / d3)) / d7;
        double dLog2 = Math.log(Math.abs(d6 / d9));
        double dLog3 = dLog2;
        for (int i3 = 0; i3 < 6; i3++) {
            dLog3 = dLog2 - Math.log(Math.abs(dLog3 / d7));
        }
        double d10 = dLog3 / d7;
        if (!((Double.isInfinite(dLog) || Double.isNaN(dLog)) ? false : true)) {
            dLog = d10;
        } else if ((Double.isInfinite(d10) || Double.isNaN(d10)) ? false : true) {
            dLog = Math.max(dLog, d10);
        }
        double d11 = (-(d8 + d9)) / (d7 * d9);
        double d12 = d7 * d11;
        double dExp = (Math.exp(d12) * d3) + (d9 * d11 * Math.exp(d12));
        if (Double.isNaN(d11) || d11 <= 0.0d) {
            d6 = -d6;
        } else if (d11 <= 0.0d || (-dExp) >= d6) {
            dLog = (-(2.0d / d7)) - (d3 / d9);
        } else {
            if (d9 < 0.0d && d3 > 0.0d) {
                dLog = 0.0d;
            }
            d6 = -d6;
        }
        double dAbs = Double.MAX_VALUE;
        int i4 = 0;
        while (dAbs > 0.001d && i4 < 100) {
            i4++;
            double d13 = d7 * dLog;
            double d14 = d6;
            double dExp2 = dLog - ((((d3 + (d9 * dLog)) * Math.exp(d13)) + d6) / ((((((double) 1) + d13) * d9) + d8) * Math.exp(d13)));
            dAbs = Math.abs(dLog - dExp2);
            dLog = dExp2;
            d6 = d14;
        }
        return dLog;
    }

    /* JADX INFO: renamed from: d */
    private static final long m3509d(ComplexDouble complexDouble, ComplexDouble complexDouble2, double d3, double d4, double d5, double d6) {
        double dM3512g;
        double d7 = d4;
        if (d5 == 0.0d && d7 == 0.0d) {
            return 0L;
        }
        if (d5 < 0.0d) {
            d7 = -d7;
        }
        double dAbs = Math.abs(d5);
        if (d3 > 1.0d) {
            dM3512g = m3510e(complexDouble, complexDouble2, dAbs, d7, d6);
        } else {
            dM3512g = d3 < 1.0d ? m3512g(complexDouble, dAbs, d7, d6) : m3508c(complexDouble, dAbs, d7, d6);
        }
        return (long) (dM3512g * 1000.0d);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d7  */
    /* JADX INFO: renamed from: e */
    private static final double m3510e(ComplexDouble complexDouble, ComplexDouble complexDouble2, double d3, double d4, double d5) {
        double dLog;
        double d6;
        double d7;
        double d8;
        int i3;
        double d9 = d5;
        double d10 = complexDouble.get_real();
        double d11 = complexDouble2.get_real();
        double d12 = d10 - d11;
        double d13 = ((d10 * d3) - d4) / d12;
        double d14 = d3 - d13;
        double dLog2 = Math.log(Math.abs(d9 / d14)) / d10;
        double dLog3 = Math.log(Math.abs(d9 / d13)) / d11;
        if ((Double.isInfinite(dLog2) || Double.isNaN(dLog2)) ? false : true) {
            if ((Double.isInfinite(dLog3) || Double.isNaN(dLog3)) ? false : true) {
                dLog2 = Math.max(dLog2, dLog3);
            }
            dLog = dLog2;
        } else {
            dLog = dLog3;
        }
        double d15 = d14 * d10;
        double dLog4 = Math.log(d15 / ((-d13) * d11)) / (d11 - d10);
        if (!Double.isNaN(dLog4) && dLog4 > 0.0d) {
            if (dLog4 > 0.0d) {
                d6 = d13;
                if ((-m3511f(d14, d10, dLog4, d13, d11)) < d9) {
                    if (d6 > 0.0d && d14 < 0.0d) {
                        dLog = 0.0d;
                    }
                }
                d7 = d6 * d11;
                if (Math.abs((Math.exp(d10 * dLog) * d15) + (Math.exp(d11 * dLog) * d7)) < 1.0E-4d) {
                    return dLog;
                }
                d8 = Double.MAX_VALUE;
                i3 = 0;
                while (d8 > 0.001d && i3 < 100) {
                    i3++;
                    double d16 = d10 * dLog;
                    double d17 = d11 * dLog;
                    double dExp = dLog - ((((Math.exp(d16) * d14) + (Math.exp(d17) * d6)) + d9) / ((Math.exp(d16) * d15) + (Math.exp(d17) * d7)));
                    double dAbs = Math.abs(dLog - dExp);
                    dLog = dExp;
                    d8 = dAbs;
                }
                return dLog;
            }
            d6 = d13;
            dLog = Math.log((-((d6 * d11) * d11)) / (d15 * d10)) / d12;
            d7 = d6 * d11;
            if (Math.abs((Math.exp(d10 * dLog) * d15) + (Math.exp(d11 * dLog) * d7)) < 1.0E-4d) {
                return dLog;
            }
            d8 = Double.MAX_VALUE;
            i3 = 0;
            while (d8 > 0.001d) {
                i3++;
                double d18 = d10 * dLog;
                double d19 = d11 * dLog;
                double dExp2 = dLog - ((((Math.exp(d18) * d14) + (Math.exp(d19) * d6)) + d9) / ((Math.exp(d18) * d15) + (Math.exp(d19) * d7)));
                double dAbs2 = Math.abs(dLog - dExp2);
                dLog = dExp2;
                d8 = dAbs2;
            }
            return dLog;
        }
        d6 = d13;
        d9 = -d9;
        d7 = d6 * d11;
        if (Math.abs((Math.exp(d10 * dLog) * d15) + (Math.exp(d11 * dLog) * d7)) < 1.0E-4d) {
            return dLog;
        }
        d8 = Double.MAX_VALUE;
        i3 = 0;
        while (d8 > 0.001d) {
            i3++;
            double d110 = d10 * dLog;
            double d111 = d11 * dLog;
            double dExp3 = dLog - ((((Math.exp(d110) * d14) + (Math.exp(d111) * d6)) + d9) / ((Math.exp(d110) * d15) + (Math.exp(d111) * d7)));
            double dAbs3 = Math.abs(dLog - dExp3);
            dLog = dExp3;
            d8 = dAbs3;
        }
        return dLog;
    }

    /* JADX INFO: renamed from: f */
    private static final double m3511f(double d3, double d4, double d5, double d6, double d7) {
        return (d3 * Math.exp(d4 * d5)) + (d6 * Math.exp(d7 * d5));
    }

    /* JADX INFO: renamed from: g */
    private static final double m3512g(ComplexDouble complexDouble, double d3, double d4, double d5) {
        double d6 = complexDouble.get_real();
        double d7 = (d4 - (d6 * d3)) / complexDouble.get_imaginary();
        return Math.log(d5 / Math.sqrt((d3 * d3) + (d7 * d7))) / d6;
    }
}
