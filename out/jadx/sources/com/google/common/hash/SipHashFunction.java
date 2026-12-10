package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class SipHashFunction extends AbstractHashFunction implements Serializable {

    /* JADX INFO: renamed from: g */
    static final HashFunction f87734g = new SipHashFunction(2, 4, 506097522914230528L, 1084818905618843912L);

    /* JADX INFO: renamed from: b */
    private final int f87735b;

    /* JADX INFO: renamed from: c */
    private final int f87736c;

    /* JADX INFO: renamed from: d */
    private final long f87737d;

    /* JADX INFO: renamed from: f */
    private final long f87738f;

    /* JADX INFO: loaded from: classes6.dex */
    private static final class SipHasher extends AbstractStreamingHasher {

        /* JADX INFO: renamed from: d */
        private final int f87739d;

        /* JADX INFO: renamed from: e */
        private final int f87740e;

        /* JADX INFO: renamed from: f */
        private long f87741f;

        /* JADX INFO: renamed from: g */
        private long f87742g;

        /* JADX INFO: renamed from: h */
        private long f87743h;

        /* JADX INFO: renamed from: i */
        private long f87744i;

        /* JADX INFO: renamed from: j */
        private long f87745j;

        /* JADX INFO: renamed from: k */
        private long f87746k;

        SipHasher(int i3, int i4, long j3, long j4) {
            super(8);
            this.f87745j = 0L;
            this.f87746k = 0L;
            this.f87739d = i3;
            this.f87740e = i4;
            this.f87741f = 8317987319222330741L ^ j3;
            this.f87742g = 7237128888997146477L ^ j4;
            this.f87743h = 7816392313619706465L ^ j3;
            this.f87744i = 8387220255154660723L ^ j4;
        }

        /* JADX INFO: renamed from: q */
        private void m81506q(long j3) {
            this.f87744i ^= j3;
            m81507r(this.f87739d);
            this.f87741f = j3 ^ this.f87741f;
        }

        /* JADX INFO: renamed from: r */
        private void m81507r(int i3) {
            for (int i4 = 0; i4 < i3; i4++) {
                long j3 = this.f87741f;
                long j4 = this.f87742g;
                this.f87741f = j3 + j4;
                this.f87743h += this.f87744i;
                this.f87742g = Long.rotateLeft(j4, 13);
                long jRotateLeft = Long.rotateLeft(this.f87744i, 16);
                long j5 = this.f87742g;
                long j6 = this.f87741f;
                this.f87742g = j5 ^ j6;
                this.f87744i = jRotateLeft ^ this.f87743h;
                long jRotateLeft2 = Long.rotateLeft(j6, 32);
                long j7 = this.f87743h;
                long j8 = this.f87742g;
                this.f87743h = j7 + j8;
                this.f87741f = jRotateLeft2 + this.f87744i;
                this.f87742g = Long.rotateLeft(j8, 17);
                long jRotateLeft3 = Long.rotateLeft(this.f87744i, 21);
                long j9 = this.f87742g;
                long j10 = this.f87743h;
                this.f87742g = j9 ^ j10;
                this.f87744i = jRotateLeft3 ^ this.f87741f;
                this.f87743h = Long.rotateLeft(j10, 32);
            }
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        /* JADX INFO: renamed from: b */
        protected HashCode mo81408b() {
            long j3 = this.f87746k ^ (this.f87745j << 56);
            this.f87746k = j3;
            m81506q(j3);
            this.f87743h ^= 255;
            m81507r(this.f87740e);
            return HashCode.m81451i(((this.f87741f ^ this.f87742g) ^ this.f87743h) ^ this.f87744i);
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        /* JADX INFO: renamed from: n */
        protected void mo81409n(ByteBuffer byteBuffer) {
            this.f87745j += 8;
            m81506q(byteBuffer.getLong());
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        /* JADX INFO: renamed from: o */
        protected void mo81410o(ByteBuffer byteBuffer) {
            this.f87745j += (long) byteBuffer.remaining();
            int i3 = 0;
            while (byteBuffer.hasRemaining()) {
                this.f87746k ^= (((long) byteBuffer.get()) & 255) << i3;
                i3 += 8;
            }
        }
    }

    SipHashFunction(int i3, int i4, long j3, long j4) {
        Preconditions.m79293g(i3 > 0, "The number of SipRound iterations (c=%s) during Compression must be positive.", i3);
        Preconditions.m79293g(i4 > 0, "The number of SipRound iterations (d=%s) during Finalization must be positive.", i4);
        this.f87735b = i3;
        this.f87736c = i4;
        this.f87737d = j3;
        this.f87738f = j4;
    }

    @Override // com.google.common.hash.HashFunction
    /* JADX INFO: renamed from: b */
    public int mo81420b() {
        return 64;
    }

    @Override // com.google.common.hash.HashFunction
    /* JADX INFO: renamed from: c */
    public Hasher mo81394c() {
        return new SipHasher(this.f87735b, this.f87736c, this.f87737d, this.f87738f);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SipHashFunction)) {
            return false;
        }
        SipHashFunction sipHashFunction = (SipHashFunction) obj;
        return this.f87735b == sipHashFunction.f87735b && this.f87736c == sipHashFunction.f87736c && this.f87737d == sipHashFunction.f87737d && this.f87738f == sipHashFunction.f87738f;
    }

    public int hashCode() {
        return (int) ((((long) ((SipHashFunction.class.hashCode() ^ this.f87735b) ^ this.f87736c)) ^ this.f87737d) ^ this.f87738f);
    }

    public String toString() {
        int i3 = this.f87735b;
        int i4 = this.f87736c;
        long j3 = this.f87737d;
        long j4 = this.f87738f;
        StringBuilder sb = new StringBuilder(81);
        sb.append("Hashing.sipHash");
        sb.append(i3);
        sb.append(i4);
        sb.append("(");
        sb.append(j3);
        sb.append(", ");
        sb.append(j4);
        sb.append(")");
        return sb.toString();
    }
}
