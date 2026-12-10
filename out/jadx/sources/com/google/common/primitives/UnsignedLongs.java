package com.google.common.primitives;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.math.BigInteger;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@Beta
@GwtCompatible
public final class UnsignedLongs {

    /* JADX INFO: loaded from: classes10.dex */
    enum LexicographicalComparator implements Comparator<long[]> {
        INSTANCE;

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compare(long[] jArr, long[] jArr2) {
            int iMin = Math.min(jArr.length, jArr2.length);
            for (int i3 = 0; i3 < iMin; i3++) {
                long j3 = jArr[i3];
                long j4 = jArr2[i3];
                if (j3 != j4) {
                    return UnsignedLongs.m81781a(j3, j4);
                }
            }
            return jArr.length - jArr2.length;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "UnsignedLongs.lexicographicalComparator()";
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class ParseOverflowDetection {

        /* JADX INFO: renamed from: a */
        static final long[] f88149a = new long[37];

        /* JADX INFO: renamed from: b */
        static final int[] f88150b = new int[37];

        /* JADX INFO: renamed from: c */
        static final int[] f88151c = new int[37];

        static {
            BigInteger bigInteger = new BigInteger("10000000000000000", 16);
            for (int i3 = 2; i3 <= 36; i3++) {
                long j3 = i3;
                f88149a[i3] = UnsignedLongs.m81782b(-1L, j3);
                f88150b[i3] = (int) UnsignedLongs.m81784d(-1L, j3);
                f88151c[i3] = bigInteger.toString(i3).length() - 1;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m81781a(long j3, long j4) {
        return Longs.m81730c(m81783c(j3), m81783c(j4));
    }

    /* JADX INFO: renamed from: b */
    public static long m81782b(long j3, long j4) {
        if (j4 < 0) {
            return m81781a(j3, j4) < 0 ? 0L : 1L;
        }
        if (j3 >= 0) {
            return j3 / j4;
        }
        long j5 = ((j3 >>> 1) / j4) << 1;
        return j5 + ((long) (m81781a(j3 - (j5 * j4), j4) < 0 ? 0 : 1));
    }

    /* JADX INFO: renamed from: c */
    private static long m81783c(long j3) {
        return j3 ^ Long.MIN_VALUE;
    }

    /* JADX INFO: renamed from: d */
    public static long m81784d(long j3, long j4) {
        if (j4 < 0) {
            return m81781a(j3, j4) < 0 ? j3 : j3 - j4;
        }
        if (j3 >= 0) {
            return j3 % j4;
        }
        long j5 = j3 - ((((j3 >>> 1) / j4) << 1) * j4);
        if (m81781a(j5, j4) < 0) {
            j4 = 0;
        }
        return j5 - j4;
    }

    /* JADX INFO: renamed from: e */
    public static String m81785e(long j3) {
        return m81786f(j3, 10);
    }

    /* JADX INFO: renamed from: f */
    public static String m81786f(long j3, int i3) {
        Preconditions.m79293g(i3 >= 2 && i3 <= 36, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", i3);
        if (j3 == 0) {
            return "0";
        }
        if (j3 > 0) {
            return Long.toString(j3, i3);
        }
        int i4 = 64;
        char[] cArr = new char[64];
        int i5 = i3 - 1;
        if ((i3 & i5) == 0) {
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(i3);
            do {
                i4--;
                cArr[i4] = Character.forDigit(((int) j3) & i5, i3);
                j3 >>>= iNumberOfTrailingZeros;
            } while (j3 != 0);
        } else {
            long jM81782b = (i3 & 1) == 0 ? (j3 >>> 1) / ((long) (i3 >>> 1)) : m81782b(j3, i3);
            long j4 = i3;
            int i6 = 63;
            cArr[63] = Character.forDigit((int) (j3 - (jM81782b * j4)), i3);
            while (jM81782b > 0) {
                i6--;
                cArr[i6] = Character.forDigit((int) (jM81782b % j4), i3);
                jM81782b /= j4;
            }
            i4 = i6;
        }
        return new String(cArr, i4, 64 - i4);
    }
}
