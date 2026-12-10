package com.google.common.hash;

import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
@ElementTypesAreNonnullByDefault
final class FarmHashFingerprint64 extends AbstractNonStreamingHashFunction {

    /* JADX INFO: renamed from: b */
    static final HashFunction f87666b = new FarmHashFingerprint64();

    FarmHashFingerprint64() {
    }

    /* JADX INFO: renamed from: f */
    static long m81423f(byte[] bArr, int i3, int i4) {
        if (i4 <= 32) {
            return i4 <= 16 ? m81424g(bArr, i3, i4) : m81426j(bArr, i3, i4);
        }
        return i4 <= 64 ? m81427k(bArr, i3, i4) : m81428m(bArr, i3, i4);
    }

    /* JADX INFO: renamed from: g */
    private static long m81424g(byte[] bArr, int i3, int i4) {
        if (i4 >= 8) {
            long j3 = ((long) (i4 * 2)) - 7286425919675154353L;
            long jM81470b = LittleEndianByteArray.m81470b(bArr, i3) - 7286425919675154353L;
            long jM81470b2 = LittleEndianByteArray.m81470b(bArr, (i3 + i4) - 8);
            return m81425i((Long.rotateRight(jM81470b2, 37) * j3) + jM81470b, (Long.rotateRight(jM81470b, 25) + jM81470b2) * j3, j3);
        }
        if (i4 >= 4) {
            return m81425i(((long) i4) + ((((long) LittleEndianByteArray.m81469a(bArr, i3)) & 4294967295L) << 3), ((long) LittleEndianByteArray.m81469a(bArr, (i3 + i4) - 4)) & 4294967295L, ((long) (i4 * 2)) - 7286425919675154353L);
        }
        if (i4 <= 0) {
            return -7286425919675154353L;
        }
        return m81429n((((long) ((bArr[i3] & 255) + ((bArr[(i4 >> 1) + i3] & 255) << 8))) * (-7286425919675154353L)) ^ (((long) (i4 + ((bArr[i3 + (i4 - 1)] & 255) << 2))) * (-4348849565147123417L))) * (-7286425919675154353L);
    }

    /* JADX INFO: renamed from: i */
    private static long m81425i(long j3, long j4, long j5) {
        long j6 = (j3 ^ j4) * j5;
        long j7 = ((j6 ^ (j6 >>> 47)) ^ j4) * j5;
        return (j7 ^ (j7 >>> 47)) * j5;
    }

    /* JADX INFO: renamed from: j */
    private static long m81426j(byte[] bArr, int i3, int i4) {
        long j3 = ((long) (i4 * 2)) - 7286425919675154353L;
        long jM81470b = LittleEndianByteArray.m81470b(bArr, i3) * (-5435081209227447693L);
        long jM81470b2 = LittleEndianByteArray.m81470b(bArr, i3 + 8);
        int i5 = i3 + i4;
        long jM81470b3 = LittleEndianByteArray.m81470b(bArr, i5 - 8) * j3;
        return m81425i((LittleEndianByteArray.m81470b(bArr, i5 - 16) * (-7286425919675154353L)) + Long.rotateRight(jM81470b + jM81470b2, 43) + Long.rotateRight(jM81470b3, 30), jM81470b + Long.rotateRight(jM81470b2 - 7286425919675154353L, 18) + jM81470b3, j3);
    }

    /* JADX INFO: renamed from: k */
    private static long m81427k(byte[] bArr, int i3, int i4) {
        long j3 = ((long) (i4 * 2)) - 7286425919675154353L;
        long jM81470b = LittleEndianByteArray.m81470b(bArr, i3) * (-7286425919675154353L);
        long jM81470b2 = LittleEndianByteArray.m81470b(bArr, i3 + 8);
        int i5 = i3 + i4;
        long jM81470b3 = LittleEndianByteArray.m81470b(bArr, i5 - 8) * j3;
        long jRotateRight = Long.rotateRight(jM81470b + jM81470b2, 43) + Long.rotateRight(jM81470b3, 30) + (LittleEndianByteArray.m81470b(bArr, i5 - 16) * (-7286425919675154353L));
        long jM81425i = m81425i(jRotateRight, jM81470b3 + Long.rotateRight(jM81470b2 - 7286425919675154353L, 18) + jM81470b, j3);
        long jM81470b4 = LittleEndianByteArray.m81470b(bArr, i3 + 16) * j3;
        long jM81470b5 = LittleEndianByteArray.m81470b(bArr, i3 + 24);
        long jM81470b6 = (jRotateRight + LittleEndianByteArray.m81470b(bArr, i5 - 32)) * j3;
        return m81425i(((jM81425i + LittleEndianByteArray.m81470b(bArr, i5 - 24)) * j3) + Long.rotateRight(jM81470b4 + jM81470b5, 43) + Long.rotateRight(jM81470b6, 30), jM81470b4 + Long.rotateRight(jM81470b5 + jM81470b, 18) + jM81470b6, j3);
    }

    /* JADX INFO: renamed from: m */
    private static long m81428m(byte[] bArr, int i3, int i4) {
        long j3 = 81;
        long j4 = (j3 * (-5435081209227447693L)) + 113;
        long jM81429n = m81429n((j4 * (-7286425919675154353L)) + 113) * (-7286425919675154353L);
        long[] jArr = new long[2];
        long[] jArr2 = new long[2];
        long jM81470b = (j3 * (-7286425919675154353L)) + LittleEndianByteArray.m81470b(bArr, i3);
        int i5 = i4 - 1;
        int i6 = i3 + ((i5 / 64) * 64);
        int i7 = i5 & 63;
        int i8 = i6 + i7;
        int i9 = i8 - 63;
        int i10 = i3;
        while (true) {
            long jRotateRight = Long.rotateRight(jM81470b + j4 + jArr[0] + LittleEndianByteArray.m81470b(bArr, i10 + 8), 37) * (-5435081209227447693L);
            long jRotateRight2 = Long.rotateRight(j4 + jArr[1] + LittleEndianByteArray.m81470b(bArr, i10 + 48), 42) * (-5435081209227447693L);
            long j5 = jRotateRight ^ jArr2[1];
            long jM81470b2 = jRotateRight2 + jArr[0] + LittleEndianByteArray.m81470b(bArr, i10 + 40);
            long jRotateRight3 = Long.rotateRight(jM81429n + jArr2[0], 33) * (-5435081209227447693L);
            m81430o(bArr, i10, jArr[1] * (-5435081209227447693L), j5 + jArr2[0], jArr);
            m81430o(bArr, i10 + 32, jRotateRight3 + jArr2[1], jM81470b2 + LittleEndianByteArray.m81470b(bArr, i10 + 16), jArr2);
            int i11 = i10 + 64;
            if (i11 == i6) {
                long j6 = (-5435081209227447693L) + ((j5 & 255) << 1);
                long j7 = jArr2[0] + ((long) i7);
                jArr2[0] = j7;
                long j8 = jArr[0] + j7;
                jArr[0] = j8;
                jArr2[0] = jArr2[0] + j8;
                long jRotateRight4 = Long.rotateRight(jRotateRight3 + jM81470b2 + jArr[0] + LittleEndianByteArray.m81470b(bArr, i8 - 55), 37) * j6;
                long jRotateRight5 = Long.rotateRight(jM81470b2 + jArr[1] + LittleEndianByteArray.m81470b(bArr, i8 - 15), 42) * j6;
                long j9 = jRotateRight4 ^ (jArr2[1] * 9);
                long jM81470b3 = jRotateRight5 + (jArr[0] * 9) + LittleEndianByteArray.m81470b(bArr, i8 - 23);
                long jRotateRight6 = Long.rotateRight(j5 + jArr2[0], 33) * j6;
                m81430o(bArr, i9, jArr[1] * j6, j9 + jArr2[0], jArr);
                m81430o(bArr, i8 - 31, jRotateRight6 + jArr2[1], jM81470b3 + LittleEndianByteArray.m81470b(bArr, i8 - 47), jArr2);
                return m81425i(m81425i(jArr[0], jArr2[0], j6) + (m81429n(jM81470b3) * (-4348849565147123417L)) + j9, m81425i(jArr[1], jArr2[1], j6) + jRotateRight6, j6);
            }
            i10 = i11;
            jM81429n = j5;
            j4 = jM81470b2;
            jM81470b = jRotateRight3;
        }
    }

    /* JADX INFO: renamed from: n */
    private static long m81429n(long j3) {
        return j3 ^ (j3 >>> 47);
    }

    /* JADX INFO: renamed from: o */
    private static void m81430o(byte[] bArr, int i3, long j3, long j4, long[] jArr) {
        long jM81470b = LittleEndianByteArray.m81470b(bArr, i3);
        long jM81470b2 = LittleEndianByteArray.m81470b(bArr, i3 + 8);
        long jM81470b3 = LittleEndianByteArray.m81470b(bArr, i3 + 16);
        long jM81470b4 = LittleEndianByteArray.m81470b(bArr, i3 + 24);
        long j5 = j3 + jM81470b;
        long j6 = jM81470b2 + j5 + jM81470b3;
        long jRotateRight = Long.rotateRight(j4 + j5 + jM81470b4, 21) + Long.rotateRight(j6, 44);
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
        return HashCode.m81451i(m81423f(bArr, i3, i4));
    }

    public String toString() {
        return "Hashing.farmHashFingerprint64()";
    }
}
