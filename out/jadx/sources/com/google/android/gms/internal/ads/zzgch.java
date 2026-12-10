package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes4.dex */
public final class zzgch {
    static {
        Math.log(2.0d);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:33:? A[RETURN, SYNTHETIC] */
    public static int zza(double d3, RoundingMode roundingMode) {
        boolean zZzd;
        boolean z2 = false;
        zzfwq.zzf(d3 > 0.0d && zzgci.zzb(d3), "x must be positive and finite");
        int exponent = Math.getExponent(d3);
        if (Math.getExponent(d3) < -1022) {
            return zza(d3 * 4.503599627370496E15d, roundingMode) - 52;
        }
        switch (zzgcg.zza[roundingMode.ordinal()]) {
            case 1:
                zzgcn.zzb(zzd(d3));
                return exponent;
            case 2:
                return exponent;
            case 3:
                z2 = !zzd(d3);
                if (z2) {
                    return exponent + 1;
                }
                return exponent;
            case 4:
                z2 = exponent < 0;
                zZzd = zzd(d3);
                z2 &= !zZzd;
                if (z2) {
                    return exponent + 1;
                }
                return exponent;
            case 5:
                z2 = exponent >= 0;
                zZzd = zzd(d3);
                z2 &= !zZzd;
                if (z2) {
                    return exponent + 1;
                }
                return exponent;
            case 6:
            case 7:
            case 8:
                double dLongBitsToDouble = Double.longBitsToDouble((Double.doubleToRawLongBits(d3) & 4503599627370495L) | 4607182418800017408L);
                if (dLongBitsToDouble * dLongBitsToDouble > 2.0d) {
                    z2 = true;
                }
                if (z2) {
                    return exponent + 1;
                }
                return exponent;
            default:
                throw new AssertionError();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0093  */
    /* JADX WARN: Code duplicated, block: B:48:0x0098  */
    /* JADX WARN: Code duplicated, block: B:50:0x009a  */
    /* JADX WARN: Instruction removed from duplicated block: B:50:0x009a, please report this as an issue */
    public static long zzb(double d3, RoundingMode roundingMode) {
        double dRint;
        long j3;
        long j4;
        boolean z2;
        if (!zzgci.zzb(d3)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (zzgcg.zza[roundingMode.ordinal()]) {
            case 1:
                zzgcn.zzb(zzc(d3));
                dRint = d3;
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                throw new ArithmeticException("rounded value is out of range for input " + d3 + " and rounding mode " + String.valueOf(roundingMode));
            case 2:
                if (d3 >= 0.0d || zzc(d3)) {
                    dRint = d3;
                } else {
                    j3 = (long) d3;
                    j4 = -1;
                    dRint = j3 + j4;
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                throw new ArithmeticException("rounded value is out of range for input " + d3 + " and rounding mode " + String.valueOf(roundingMode));
            case 3:
                if (d3 <= 0.0d || zzc(d3)) {
                    dRint = d3;
                } else {
                    j3 = (long) d3;
                    j4 = 1;
                    dRint = j3 + j4;
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                throw new ArithmeticException("rounded value is out of range for input " + d3 + " and rounding mode " + String.valueOf(roundingMode));
            case 4:
                dRint = d3;
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                throw new ArithmeticException("rounded value is out of range for input " + d3 + " and rounding mode " + String.valueOf(roundingMode));
            case 5:
                if (zzc(d3)) {
                    dRint = d3;
                } else {
                    dRint = ((long) d3) + ((long) (d3 > 0.0d ? 1 : -1));
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                throw new ArithmeticException("rounded value is out of range for input " + d3 + " and rounding mode " + String.valueOf(roundingMode));
            case 6:
                dRint = Math.rint(d3);
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                throw new ArithmeticException("rounded value is out of range for input " + d3 + " and rounding mode " + String.valueOf(roundingMode));
            case 7:
                dRint = Math.rint(d3);
                if (Math.abs(d3 - dRint) == 0.5d) {
                    dRint = Math.copySign(0.5d, d3) + d3;
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                throw new ArithmeticException("rounded value is out of range for input " + d3 + " and rounding mode " + String.valueOf(roundingMode));
            case 8:
                dRint = Math.rint(d3);
                if (Math.abs(d3 - dRint) == 0.5d) {
                    dRint = d3;
                }
                if ((-9.223372036854776E18d) - dRint < 1.0d) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (dRint < 9.223372036854776E18d)) {
                    return (long) dRint;
                }
                throw new ArithmeticException("rounded value is out of range for input " + d3 + " and rounding mode " + String.valueOf(roundingMode));
            default:
                throw new AssertionError();
        }
    }

    public static boolean zzc(double d3) {
        if (zzgci.zzb(d3)) {
            return d3 == 0.0d || 52 - Long.numberOfTrailingZeros(zzgci.zza(d3)) <= Math.getExponent(d3);
        }
        return false;
    }

    public static boolean zzd(double d3) {
        if (d3 > 0.0d && zzgci.zzb(d3)) {
            long jZza = zzgci.zza(d3);
            if ((jZza & ((-1) + jZza)) == 0) {
                return true;
            }
        }
        return false;
    }
}
