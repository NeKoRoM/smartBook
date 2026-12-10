package com.google.common.hash;

import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
final class Fingerprint2011 extends AbstractNonStreamingHashFunction {

    /* JADX INFO: renamed from: b */
    static final HashFunction f87667b = new Fingerprint2011();

    Fingerprint2011() {
    }

    /* JADX INFO: renamed from: f */
    static long m81431f(byte[] bArr, int i3, int i4) {
        long jM81434j;
        if (i4 <= 32) {
            jM81434j = m81435k(bArr, i3, i4, -1397348546323613475L);
        } else {
            jM81434j = i4 <= 64 ? m81434j(bArr, i3, i4) : m81432g(bArr, i3, i4);
        }
        long jM81433i = m81433i(jM81434j + (i4 >= 9 ? LittleEndianByteArray.m81470b(bArr, (i3 + i4) - 8) : -6505348102511208375L), i4 >= 8 ? LittleEndianByteArray.m81470b(bArr, i3) : -6505348102511208375L);
        return (jM81433i == 0 || jM81433i == 1) ? jM81433i - 2 : jM81433i;
    }

    /* JADX INFO: renamed from: g */
    private static long m81432g(byte[] bArr, int i3, int i4) {
        long jM81470b = LittleEndianByteArray.m81470b(bArr, i3);
        int i5 = i3 + i4;
        long jM81470b2 = LittleEndianByteArray.m81470b(bArr, i5 - 16) ^ (-8261664234251669945L);
        long jM81470b3 = LittleEndianByteArray.m81470b(bArr, i5 - 56) ^ (-6505348102511208375L);
        long[] jArr = new long[2];
        long[] jArr2 = new long[2];
        long j3 = i4;
        m81437n(bArr, i5 - 64, j3, jM81470b2, jArr);
        m81437n(bArr, i5 - 32, j3 * (-8261664234251669945L), -6505348102511208375L, jArr2);
        long jM81436m = jM81470b3 + (m81436m(jArr[1]) * (-8261664234251669945L));
        long jRotateRight = Long.rotateRight(jM81436m + jM81470b, 39) * (-8261664234251669945L);
        long jRotateRight2 = Long.rotateRight(jM81470b2, 33) * (-8261664234251669945L);
        int i6 = i3;
        int i7 = (i4 - 1) & (-64);
        while (true) {
            long jRotateRight3 = Long.rotateRight(jRotateRight + jRotateRight2 + jArr[0] + LittleEndianByteArray.m81470b(bArr, i6 + 16), 37) * (-8261664234251669945L);
            long jRotateRight4 = Long.rotateRight(jRotateRight2 + jArr[1] + LittleEndianByteArray.m81470b(bArr, i6 + 48), 42) * (-8261664234251669945L);
            long j4 = jRotateRight3 ^ jArr2[1];
            long j5 = jRotateRight4 ^ jArr[0];
            long jRotateRight5 = Long.rotateRight(jM81436m ^ jArr2[0], 33);
            m81437n(bArr, i6, jArr[1] * (-8261664234251669945L), j4 + jArr2[0], jArr);
            m81437n(bArr, i6 + 32, jArr2[1] + jRotateRight5, j5, jArr2);
            i6 += 64;
            i7 -= 64;
            if (i7 == 0) {
                return m81433i(m81433i(jArr[0], jArr2[0]) + (m81436m(j5) * (-8261664234251669945L)) + j4, m81433i(jArr[1], jArr2[1]) + jRotateRight5);
            }
            jRotateRight = jRotateRight5;
            jM81436m = j4;
            jRotateRight2 = j5;
        }
    }

    /* JADX INFO: renamed from: i */
    static long m81433i(long j3, long j4) {
        long j5 = (j4 ^ j3) * (-4132994306676758123L);
        long j6 = (j3 ^ (j5 ^ (j5 >>> 47))) * (-4132994306676758123L);
        return (j6 ^ (j6 >>> 47)) * (-4132994306676758123L);
    }

    /* JADX INFO: renamed from: j */
    private static long m81434j(byte[] bArr, int i3, int i4) {
        long jM81470b = LittleEndianByteArray.m81470b(bArr, i3 + 24);
        int i5 = i3 + i4;
        int i6 = i5 - 16;
        long jM81470b2 = LittleEndianByteArray.m81470b(bArr, i3) + ((((long) i4) + LittleEndianByteArray.m81470b(bArr, i6)) * (-6505348102511208375L));
        long jRotateRight = Long.rotateRight(jM81470b2 + jM81470b, 52);
        long jRotateRight2 = Long.rotateRight(jM81470b2, 37);
        long jM81470b3 = jM81470b2 + LittleEndianByteArray.m81470b(bArr, i3 + 8);
        long jRotateRight3 = jRotateRight2 + Long.rotateRight(jM81470b3, 7);
        int i7 = i3 + 16;
        long jM81470b4 = jM81470b3 + LittleEndianByteArray.m81470b(bArr, i7);
        long j3 = jM81470b + jM81470b4;
        long jRotateRight4 = jRotateRight + Long.rotateRight(jM81470b4, 31) + jRotateRight3;
        long jM81470b5 = LittleEndianByteArray.m81470b(bArr, i7) + LittleEndianByteArray.m81470b(bArr, i5 - 32);
        long jM81470b6 = LittleEndianByteArray.m81470b(bArr, i5 - 8);
        long jRotateRight5 = Long.rotateRight(jM81470b5 + jM81470b6, 52);
        long jRotateRight6 = Long.rotateRight(jM81470b5, 37);
        long jM81470b7 = jM81470b5 + LittleEndianByteArray.m81470b(bArr, i5 - 24);
        long jRotateRight7 = jRotateRight6 + Long.rotateRight(jM81470b7, 7);
        long jM81470b8 = jM81470b7 + LittleEndianByteArray.m81470b(bArr, i6);
        return m81436m((m81436m(((j3 + jRotateRight5 + Long.rotateRight(jM81470b8, 31) + jRotateRight7) * (-4288712594273399085L)) + ((jM81470b6 + jM81470b8 + jRotateRight4) * (-6505348102511208375L))) * (-6505348102511208375L)) + jRotateRight4) * (-4288712594273399085L);
    }

    /* JADX INFO: renamed from: k */
    static long m81435k(byte[] bArr, int i3, int i4, long j3) {
        int i5 = i4 & (-8);
        int i6 = i4 & 7;
        long jM81471c = j3 ^ (((long) i4) * (-4132994306676758123L));
        for (int i7 = 0; i7 < i5; i7 += 8) {
            jM81471c = (jM81471c ^ (m81436m(LittleEndianByteArray.m81470b(bArr, i3 + i7) * (-4132994306676758123L)) * (-4132994306676758123L))) * (-4132994306676758123L);
        }
        if (i6 != 0) {
            jM81471c = (LittleEndianByteArray.m81471c(bArr, i3 + i5, i6) ^ jM81471c) * (-4132994306676758123L);
        }
        return m81436m(m81436m(jM81471c) * (-4132994306676758123L));
    }

    /* JADX INFO: renamed from: m */
    private static long m81436m(long j3) {
        return j3 ^ (j3 >>> 47);
    }

    /* JADX INFO: renamed from: n */
    private static void m81437n(byte[] bArr, int i3, long j3, long j4, long[] jArr) {
        long jM81470b = LittleEndianByteArray.m81470b(bArr, i3);
        long jM81470b2 = LittleEndianByteArray.m81470b(bArr, i3 + 8);
        long jM81470b3 = LittleEndianByteArray.m81470b(bArr, i3 + 16);
        long jM81470b4 = LittleEndianByteArray.m81470b(bArr, i3 + 24);
        long j5 = j3 + jM81470b;
        long j6 = jM81470b2 + j5 + jM81470b3;
        long jRotateRight = Long.rotateRight(j4 + j5 + jM81470b4, 51) + Long.rotateRight(j6, 23);
        jArr[0] = j6 + jM81470b4;
        jArr[1] = jRotateRight + j5;
    }

    @Override // com.google.common.hash.HashFunction
    /* JADX INFO: renamed from: b */
    public int mo81420b() {
        return 64;
    }

    @Override // com.google.common.hash.AbstractNonStreamingHashFunction
    /* JADX INFO: renamed from: d */
    public HashCode mo81401d(byte[] bArr, int i3, int i4) {
        Preconditions.m79308v(i3, i3 + i4, bArr.length);
        return HashCode.m81451i(m81431f(bArr, i3, i4));
    }

    public String toString() {
        return "Hashing.fingerprint2011()";
    }
}
