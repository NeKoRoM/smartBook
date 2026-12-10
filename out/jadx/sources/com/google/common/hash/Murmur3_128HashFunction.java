package com.google.common.hash;

import com.google.common.primitives.UnsignedBytes;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes5.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class Murmur3_128HashFunction extends AbstractHashFunction implements Serializable {

    /* JADX INFO: renamed from: c */
    static final HashFunction f87718c = new Murmur3_128HashFunction(0);

    /* JADX INFO: renamed from: d */
    static final HashFunction f87719d = new Murmur3_128HashFunction(Hashing.f87683a);

    /* JADX INFO: renamed from: b */
    private final int f87720b;

    /* JADX INFO: loaded from: classes12.dex */
    private static final class Murmur3_128Hasher extends AbstractStreamingHasher {

        /* JADX INFO: renamed from: d */
        private long f87721d;

        /* JADX INFO: renamed from: e */
        private long f87722e;

        /* JADX INFO: renamed from: f */
        private int f87723f;

        Murmur3_128Hasher(int i3) {
            super(16);
            long j3 = i3;
            this.f87721d = j3;
            this.f87722e = j3;
            this.f87723f = 0;
        }

        /* JADX INFO: renamed from: q */
        private void m81487q(long j3, long j4) {
            long jM81489s = m81489s(j3) ^ this.f87721d;
            this.f87721d = jM81489s;
            long jRotateLeft = Long.rotateLeft(jM81489s, 27);
            long j5 = this.f87722e;
            this.f87721d = ((jRotateLeft + j5) * 5) + 1390208809;
            long jM81490t = m81490t(j4) ^ j5;
            this.f87722e = jM81490t;
            this.f87722e = ((Long.rotateLeft(jM81490t, 31) + this.f87721d) * 5) + 944331445;
        }

        /* JADX INFO: renamed from: r */
        private static long m81488r(long j3) {
            long j4 = (j3 ^ (j3 >>> 33)) * (-49064778989728563L);
            long j5 = (j4 ^ (j4 >>> 33)) * (-4265267296055464877L);
            return j5 ^ (j5 >>> 33);
        }

        /* JADX INFO: renamed from: s */
        private static long m81489s(long j3) {
            return Long.rotateLeft(j3 * (-8663945395140668459L), 31) * 5545529020109919103L;
        }

        /* JADX INFO: renamed from: t */
        private static long m81490t(long j3) {
            return Long.rotateLeft(j3 * 5545529020109919103L, 33) * (-8663945395140668459L);
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        /* JADX INFO: renamed from: b */
        protected HashCode mo81408b() {
            long j3 = this.f87721d;
            int i3 = this.f87723f;
            long j4 = j3 ^ ((long) i3);
            long j5 = this.f87722e ^ ((long) i3);
            long j6 = j4 + j5;
            this.f87721d = j6;
            this.f87722e = j5 + j6;
            this.f87721d = m81488r(j6);
            long jM81488r = m81488r(this.f87722e);
            long j7 = this.f87721d + jM81488r;
            this.f87721d = j7;
            this.f87722e = jM81488r + j7;
            return HashCode.m81449f(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f87721d).putLong(this.f87722e).array());
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        /* JADX INFO: renamed from: n */
        protected void mo81409n(ByteBuffer byteBuffer) {
            m81487q(byteBuffer.getLong(), byteBuffer.getLong());
            this.f87723f += 16;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.common.hash.AbstractStreamingHasher
        /* JADX INFO: renamed from: o */
        protected void mo81410o(ByteBuffer byteBuffer) {
            long jM81763d;
            long jM81763d2;
            long jM81763d3;
            long jM81763d4;
            long jM81763d5;
            long jM81763d6;
            long jM81763d7;
            this.f87723f += byteBuffer.remaining();
            long jM81763d8 = 0;
            switch (byteBuffer.remaining()) {
                case 1:
                    jM81763d = 0;
                    jM81763d7 = jM81763d ^ ((long) UnsignedBytes.m81763d(byteBuffer.get(0)));
                    this.f87721d = m81489s(jM81763d7) ^ this.f87721d;
                    this.f87722e ^= m81490t(jM81763d8);
                    return;
                case 2:
                    jM81763d2 = 0;
                    jM81763d = jM81763d2 ^ (((long) UnsignedBytes.m81763d(byteBuffer.get(1))) << 8);
                    jM81763d7 = jM81763d ^ ((long) UnsignedBytes.m81763d(byteBuffer.get(0)));
                    this.f87721d = m81489s(jM81763d7) ^ this.f87721d;
                    this.f87722e ^= m81490t(jM81763d8);
                    return;
                case 3:
                    jM81763d3 = 0;
                    jM81763d2 = (((long) UnsignedBytes.m81763d(byteBuffer.get(2))) << 16) ^ jM81763d3;
                    jM81763d = jM81763d2 ^ (((long) UnsignedBytes.m81763d(byteBuffer.get(1))) << 8);
                    jM81763d7 = jM81763d ^ ((long) UnsignedBytes.m81763d(byteBuffer.get(0)));
                    this.f87721d = m81489s(jM81763d7) ^ this.f87721d;
                    this.f87722e ^= m81490t(jM81763d8);
                    return;
                case 4:
                    jM81763d4 = 0;
                    jM81763d3 = jM81763d4 ^ (((long) UnsignedBytes.m81763d(byteBuffer.get(3))) << 24);
                    jM81763d2 = (((long) UnsignedBytes.m81763d(byteBuffer.get(2))) << 16) ^ jM81763d3;
                    jM81763d = jM81763d2 ^ (((long) UnsignedBytes.m81763d(byteBuffer.get(1))) << 8);
                    jM81763d7 = jM81763d ^ ((long) UnsignedBytes.m81763d(byteBuffer.get(0)));
                    this.f87721d = m81489s(jM81763d7) ^ this.f87721d;
                    this.f87722e ^= m81490t(jM81763d8);
                    return;
                case 5:
                    jM81763d5 = 0;
                    jM81763d4 = jM81763d5 ^ (((long) UnsignedBytes.m81763d(byteBuffer.get(4))) << 32);
                    jM81763d3 = jM81763d4 ^ (((long) UnsignedBytes.m81763d(byteBuffer.get(3))) << 24);
                    jM81763d2 = (((long) UnsignedBytes.m81763d(byteBuffer.get(2))) << 16) ^ jM81763d3;
                    jM81763d = jM81763d2 ^ (((long) UnsignedBytes.m81763d(byteBuffer.get(1))) << 8);
                    jM81763d7 = jM81763d ^ ((long) UnsignedBytes.m81763d(byteBuffer.get(0)));
                    this.f87721d = m81489s(jM81763d7) ^ this.f87721d;
                    this.f87722e ^= m81490t(jM81763d8);
                    return;
                case 6:
                    jM81763d6 = 0;
                    jM81763d5 = (((long) UnsignedBytes.m81763d(byteBuffer.get(5))) << 40) ^ jM81763d6;
                    jM81763d4 = jM81763d5 ^ (((long) UnsignedBytes.m81763d(byteBuffer.get(4))) << 32);
                    jM81763d3 = jM81763d4 ^ (((long) UnsignedBytes.m81763d(byteBuffer.get(3))) << 24);
                    jM81763d2 = (((long) UnsignedBytes.m81763d(byteBuffer.get(2))) << 16) ^ jM81763d3;
                    jM81763d = jM81763d2 ^ (((long) UnsignedBytes.m81763d(byteBuffer.get(1))) << 8);
                    jM81763d7 = jM81763d ^ ((long) UnsignedBytes.m81763d(byteBuffer.get(0)));
                    this.f87721d = m81489s(jM81763d7) ^ this.f87721d;
                    this.f87722e ^= m81490t(jM81763d8);
                    return;
                case 7:
                    jM81763d6 = ((long) UnsignedBytes.m81763d(byteBuffer.get(6))) << 48;
                    jM81763d5 = (((long) UnsignedBytes.m81763d(byteBuffer.get(5))) << 40) ^ jM81763d6;
                    jM81763d4 = jM81763d5 ^ (((long) UnsignedBytes.m81763d(byteBuffer.get(4))) << 32);
                    jM81763d3 = jM81763d4 ^ (((long) UnsignedBytes.m81763d(byteBuffer.get(3))) << 24);
                    jM81763d2 = (((long) UnsignedBytes.m81763d(byteBuffer.get(2))) << 16) ^ jM81763d3;
                    jM81763d = jM81763d2 ^ (((long) UnsignedBytes.m81763d(byteBuffer.get(1))) << 8);
                    jM81763d7 = jM81763d ^ ((long) UnsignedBytes.m81763d(byteBuffer.get(0)));
                    this.f87721d = m81489s(jM81763d7) ^ this.f87721d;
                    this.f87722e ^= m81490t(jM81763d8);
                    return;
                case 8:
                    jM81763d7 = byteBuffer.getLong();
                    this.f87721d = m81489s(jM81763d7) ^ this.f87721d;
                    this.f87722e ^= m81490t(jM81763d8);
                    return;
                case 9:
                    jM81763d8 ^= (long) UnsignedBytes.m81763d(byteBuffer.get(8));
                    jM81763d7 = byteBuffer.getLong();
                    this.f87721d = m81489s(jM81763d7) ^ this.f87721d;
                    this.f87722e ^= m81490t(jM81763d8);
                    return;
                case 10:
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(9))) << 8;
                    jM81763d8 ^= (long) UnsignedBytes.m81763d(byteBuffer.get(8));
                    jM81763d7 = byteBuffer.getLong();
                    this.f87721d = m81489s(jM81763d7) ^ this.f87721d;
                    this.f87722e ^= m81490t(jM81763d8);
                    return;
                case 11:
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(10))) << 16;
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(9))) << 8;
                    jM81763d8 ^= (long) UnsignedBytes.m81763d(byteBuffer.get(8));
                    jM81763d7 = byteBuffer.getLong();
                    this.f87721d = m81489s(jM81763d7) ^ this.f87721d;
                    this.f87722e ^= m81490t(jM81763d8);
                    return;
                case 12:
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(11))) << 24;
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(10))) << 16;
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(9))) << 8;
                    jM81763d8 ^= (long) UnsignedBytes.m81763d(byteBuffer.get(8));
                    jM81763d7 = byteBuffer.getLong();
                    this.f87721d = m81489s(jM81763d7) ^ this.f87721d;
                    this.f87722e ^= m81490t(jM81763d8);
                    return;
                case 13:
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(12))) << 32;
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(11))) << 24;
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(10))) << 16;
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(9))) << 8;
                    jM81763d8 ^= (long) UnsignedBytes.m81763d(byteBuffer.get(8));
                    jM81763d7 = byteBuffer.getLong();
                    this.f87721d = m81489s(jM81763d7) ^ this.f87721d;
                    this.f87722e ^= m81490t(jM81763d8);
                    return;
                case 14:
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(13))) << 40;
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(12))) << 32;
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(11))) << 24;
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(10))) << 16;
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(9))) << 8;
                    jM81763d8 ^= (long) UnsignedBytes.m81763d(byteBuffer.get(8));
                    jM81763d7 = byteBuffer.getLong();
                    this.f87721d = m81489s(jM81763d7) ^ this.f87721d;
                    this.f87722e ^= m81490t(jM81763d8);
                    return;
                case 15:
                    jM81763d8 = ((long) UnsignedBytes.m81763d(byteBuffer.get(14))) << 48;
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(13))) << 40;
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(12))) << 32;
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(11))) << 24;
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(10))) << 16;
                    jM81763d8 ^= ((long) UnsignedBytes.m81763d(byteBuffer.get(9))) << 8;
                    jM81763d8 ^= (long) UnsignedBytes.m81763d(byteBuffer.get(8));
                    jM81763d7 = byteBuffer.getLong();
                    this.f87721d = m81489s(jM81763d7) ^ this.f87721d;
                    this.f87722e ^= m81490t(jM81763d8);
                    return;
                default:
                    throw new AssertionError("Should never get here.");
            }
        }
    }

    Murmur3_128HashFunction(int i3) {
        this.f87720b = i3;
    }

    @Override // com.google.common.hash.HashFunction
    /* JADX INFO: renamed from: b */
    public int mo81420b() {
        return 128;
    }

    @Override // com.google.common.hash.HashFunction
    /* JADX INFO: renamed from: c */
    public Hasher mo81394c() {
        return new Murmur3_128Hasher(this.f87720b);
    }

    public boolean equals(Object obj) {
        return (obj instanceof Murmur3_128HashFunction) && this.f87720b == ((Murmur3_128HashFunction) obj).f87720b;
    }

    public int hashCode() {
        return Murmur3_128HashFunction.class.hashCode() ^ this.f87720b;
    }

    public String toString() {
        int i3 = this.f87720b;
        StringBuilder sb = new StringBuilder(32);
        sb.append("Hashing.murmur3_128(");
        sb.append(i3);
        sb.append(")");
        return sb.toString();
    }
}
