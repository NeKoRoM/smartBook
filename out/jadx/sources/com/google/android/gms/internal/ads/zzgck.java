package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes10.dex */
public final class zzgck {
    public static int zza(int i3, int i4) {
        long j3 = ((long) i3) + ((long) i4);
        int i5 = (int) j3;
        if (j3 == i5) {
            return i5;
        }
        throw new ArithmeticException("overflow: checkedAdd(" + i3 + ", " + i4 + ")");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        if (((r0 & 1) & (r7 != java.math.RoundingMode.HALF_EVEN ? 0 : 1)) != 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
    
        if (r1 > 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        if (r5 > 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0047, code lost:
    
        if (r5 < 0) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int zzb(int i3, int i4, RoundingMode roundingMode) {
        roundingMode.getClass();
        if (i4 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i5 = i3 / i4;
        int i6 = i3 - (i4 * i5);
        if (i6 != 0) {
            int i7 = ((i3 ^ i4) >> 31) | 1;
            switch (zzgcj.zza[roundingMode.ordinal()]) {
                case 1:
                    zzgcn.zzb(false);
                case 2:
                    return i5;
                case 3:
                    break;
                case 4:
                    return i5 + i7;
                case 5:
                    break;
                case 6:
                case 7:
                case 8:
                    int iAbs = Math.abs(i6);
                    int iAbs2 = iAbs - (Math.abs(i4) - iAbs);
                    if (iAbs2 == 0) {
                        if (roundingMode != RoundingMode.HALF_UP) {
                            break;
                        }
                        return i5 + i7;
                    }
                    break;
                default:
                    throw new AssertionError();
            }
        }
        return i5;
    }

    public static int zzc(int i3, RoundingMode roundingMode) {
        if (i3 <= 0) {
            throw new IllegalArgumentException("x (0) must be > 0");
        }
        switch (zzgcj.zza[roundingMode.ordinal()]) {
            case 1:
                zzgcn.zzb(((i3 + (-1)) & i3) == 0);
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
                return (31 - iNumberOfLeadingZeros) + ((((-1257966797) >>> iNumberOfLeadingZeros) - i3) >>> 31);
            default:
                throw new AssertionError();
        }
        return 31 - Integer.numberOfLeadingZeros(i3);
    }
}
