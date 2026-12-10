package com.google.common.hash;

import com.google.common.primitives.Longs;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes14.dex */
@ElementTypesAreNonnullByDefault
enum BloomFilterStrategies implements BloomFilter.Strategy {
    MURMUR128_MITZ_32 { // from class: com.google.common.hash.BloomFilterStrategies.1
        @Override // com.google.common.hash.BloomFilter.Strategy
        /* JADX INFO: renamed from: h */
        public boolean mo81412h(Object obj, Funnel funnel, int i3, LockFreeBitArray lockFreeBitArray) {
            long jM81417a = lockFreeBitArray.m81417a();
            long jMo81454c = Hashing.m81461a().mo81400a(obj, funnel).mo81454c();
            int i4 = (int) jMo81454c;
            int i5 = (int) (jMo81454c >>> 32);
            for (int i6 = 1; i6 <= i3; i6++) {
                int i7 = (i6 * i5) + i4;
                if (i7 < 0) {
                    i7 = ~i7;
                }
                if (!lockFreeBitArray.m81418b(((long) i7) % jM81417a)) {
                    return false;
                }
            }
            return true;
        }
    },
    MURMUR128_MITZ_64 { // from class: com.google.common.hash.BloomFilterStrategies.2
        /* JADX INFO: renamed from: b */
        private long m81414b(byte[] bArr) {
            return Longs.m81731d(bArr[7], bArr[6], bArr[5], bArr[4], bArr[3], bArr[2], bArr[1], bArr[0]);
        }

        /* JADX INFO: renamed from: c */
        private long m81415c(byte[] bArr) {
            return Longs.m81731d(bArr[15], bArr[14], bArr[13], bArr[12], bArr[11], bArr[10], bArr[9], bArr[8]);
        }

        @Override // com.google.common.hash.BloomFilter.Strategy
        /* JADX INFO: renamed from: h */
        public boolean mo81412h(Object obj, Funnel funnel, int i3, LockFreeBitArray lockFreeBitArray) {
            long jM81417a = lockFreeBitArray.m81417a();
            byte[] bArrMo81457j = Hashing.m81461a().mo81400a(obj, funnel).mo81457j();
            long jM81414b = m81414b(bArrMo81457j);
            long jM81415c = m81415c(bArrMo81457j);
            for (int i4 = 0; i4 < i3; i4++) {
                if (!lockFreeBitArray.m81418b((Long.MAX_VALUE & jM81414b) % jM81417a)) {
                    return false;
                }
                jM81414b += jM81415c;
            }
            return true;
        }
    };

    /* JADX INFO: loaded from: classes2.dex */
    static final class LockFreeBitArray {

        /* JADX INFO: renamed from: a */
        final AtomicLongArray f87651a;

        /* JADX INFO: renamed from: c */
        public static long[] m81416c(AtomicLongArray atomicLongArray) {
            int length = atomicLongArray.length();
            long[] jArr = new long[length];
            for (int i3 = 0; i3 < length; i3++) {
                jArr[i3] = atomicLongArray.get(i3);
            }
            return jArr;
        }

        /* JADX INFO: renamed from: a */
        long m81417a() {
            return ((long) this.f87651a.length()) * 64;
        }

        /* JADX INFO: renamed from: b */
        boolean m81418b(long j3) {
            return ((1 << ((int) j3)) & this.f87651a.get((int) (j3 >>> 6))) != 0;
        }

        public boolean equals(Object obj) {
            if (obj instanceof LockFreeBitArray) {
                return Arrays.equals(m81416c(this.f87651a), m81416c(((LockFreeBitArray) obj).f87651a));
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(m81416c(this.f87651a));
        }
    }
}
