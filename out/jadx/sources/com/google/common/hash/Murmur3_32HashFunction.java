package com.google.common.hash;

import com.google.common.base.Charsets;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes14.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class Murmur3_32HashFunction extends AbstractHashFunction implements Serializable {

    /* JADX INFO: renamed from: d */
    static final HashFunction f87724d = new Murmur3_32HashFunction(0, false);

    /* JADX INFO: renamed from: f */
    static final HashFunction f87725f = new Murmur3_32HashFunction(0, true);

    /* JADX INFO: renamed from: g */
    static final HashFunction f87726g = new Murmur3_32HashFunction(Hashing.f87683a, true);

    /* JADX INFO: renamed from: b */
    private final int f87727b;

    /* JADX INFO: renamed from: c */
    private final boolean f87728c;

    /* JADX INFO: loaded from: classes7.dex */
    @CanIgnoreReturnValue
    private static final class Murmur3_32Hasher extends AbstractHasher {

        /* JADX INFO: renamed from: a */
        private int f87729a;

        /* JADX INFO: renamed from: b */
        private long f87730b;

        /* JADX INFO: renamed from: c */
        private int f87731c;

        /* JADX INFO: renamed from: d */
        private int f87732d = 0;

        /* JADX INFO: renamed from: e */
        private boolean f87733e = false;

        Murmur3_32Hasher(int i3) {
            this.f87729a = i3;
        }

        /* JADX INFO: renamed from: b */
        private void m81505b(int i3, long j3) {
            long j4 = this.f87730b;
            int i4 = this.f87731c;
            long j5 = ((j3 & 4294967295L) << i4) | j4;
            this.f87730b = j5;
            int i5 = i4 + (i3 * 8);
            this.f87731c = i5;
            this.f87732d += i3;
            if (i5 >= 32) {
                this.f87729a = Murmur3_32HashFunction.m81503r(this.f87729a, Murmur3_32HashFunction.m81504s((int) j5));
                this.f87730b >>>= 32;
                this.f87731c -= 32;
            }
        }

        @Override // com.google.common.hash.AbstractHasher
        /* JADX INFO: renamed from: a */
        public Hasher mo81384a(char c3) {
            m81505b(2, c3);
            return this;
        }

        @Override // com.google.common.hash.Hasher
        /* JADX INFO: renamed from: c */
        public HashCode mo81396c() {
            Preconditions.m79309w(!this.f87733e);
            this.f87733e = true;
            int iM81504s = this.f87729a ^ Murmur3_32HashFunction.m81504s((int) this.f87730b);
            this.f87729a = iM81504s;
            return Murmur3_32HashFunction.m81501p(iM81504s, this.f87732d);
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        /* JADX INFO: renamed from: d */
        public Hasher mo81385d(byte b3) {
            m81505b(1, b3 & 255);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
        /* JADX INFO: renamed from: e */
        public Hasher mo81386e(int i3) {
            m81505b(4, i3);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
        /* JADX INFO: renamed from: f */
        public Hasher mo81387f(long j3) {
            m81505b(4, (int) j3);
            m81505b(4, j3 >>> 32);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
        /* JADX INFO: renamed from: i */
        public Hasher mo81389i(byte[] bArr, int i3, int i4) {
            Preconditions.m79308v(i3, i3 + i4, bArr.length);
            int i5 = 0;
            while (true) {
                int i6 = i5 + 4;
                if (i6 > i4) {
                    break;
                }
                m81505b(4, Murmur3_32HashFunction.m81502q(bArr, i5 + i3));
                i5 = i6;
            }
            while (i5 < i4) {
                mo81385d(bArr[i3 + i5]);
                i5++;
            }
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
        /* JADX INFO: renamed from: j */
        public Hasher mo81398j(CharSequence charSequence, Charset charset) {
            if (!Charsets.f85968c.equals(charset)) {
                return super.mo81398j(charSequence, charset);
            }
            int length = charSequence.length();
            int i3 = 0;
            while (true) {
                int i4 = i3 + 4;
                if (i4 > length) {
                    break;
                }
                char cCharAt = charSequence.charAt(i3);
                char cCharAt2 = charSequence.charAt(i3 + 1);
                char cCharAt3 = charSequence.charAt(i3 + 2);
                char cCharAt4 = charSequence.charAt(i3 + 3);
                if (cCharAt >= 128 || cCharAt2 >= 128 || cCharAt3 >= 128 || cCharAt4 >= 128) {
                    break;
                }
                m81505b(4, (cCharAt2 << '\b') | cCharAt | (cCharAt3 << 16) | (cCharAt4 << 24));
                i3 = i4;
            }
            while (i3 < length) {
                char cCharAt5 = charSequence.charAt(i3);
                if (cCharAt5 < 128) {
                    m81505b(1, cCharAt5);
                } else if (cCharAt5 < 2048) {
                    m81505b(2, Murmur3_32HashFunction.m81499n(cCharAt5));
                } else if (cCharAt5 < 55296 || cCharAt5 > 57343) {
                    m81505b(3, Murmur3_32HashFunction.m81498m(cCharAt5));
                } else {
                    int iCodePointAt = Character.codePointAt(charSequence, i3);
                    if (iCodePointAt == cCharAt5) {
                        mo81388g(charSequence.subSequence(i3, length).toString().getBytes(charset));
                        return this;
                    }
                    i3++;
                    m81505b(4, Murmur3_32HashFunction.m81500o(iCodePointAt));
                }
                i3++;
            }
            return this;
        }
    }

    Murmur3_32HashFunction(int i3, boolean z2) {
        this.f87727b = i3;
        this.f87728c = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static long m81498m(char c3) {
        return ((long) (c3 >>> '\f')) | 224 | ((long) ((((c3 >>> 6) & 63) | 128) << 8)) | ((long) (((c3 & '?') | 128) << 16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static long m81499n(char c3) {
        return ((long) (c3 >>> 6)) | 192 | ((long) (((c3 & '?') | 128) << 8));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static long m81500o(int i3) {
        return ((long) (i3 >>> 18)) | 240 | ((((long) ((i3 >>> 12) & 63)) | 128) << 8) | ((((long) ((i3 >>> 6) & 63)) | 128) << 16) | ((((long) (i3 & 63)) | 128) << 24);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static HashCode m81501p(int i3, int i4) {
        int i5 = i3 ^ i4;
        int i6 = (i5 ^ (i5 >>> 16)) * (-2048144789);
        int i7 = (i6 ^ (i6 >>> 13)) * (-1028477387);
        return HashCode.m81450g(i7 ^ (i7 >>> 16));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static int m81502q(byte[] bArr, int i3) {
        return Ints.m81713g(bArr[i3 + 3], bArr[i3 + 2], bArr[i3 + 1], bArr[i3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static int m81503r(int i3, int i4) {
        return (Integer.rotateLeft(i3 ^ i4, 13) * 5) - 430675100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static int m81504s(int i3) {
        return Integer.rotateLeft(i3 * (-862048943), 15) * 461845907;
    }

    @Override // com.google.common.hash.HashFunction
    /* JADX INFO: renamed from: b */
    public int mo81420b() {
        return 32;
    }

    @Override // com.google.common.hash.HashFunction
    /* JADX INFO: renamed from: c */
    public Hasher mo81394c() {
        return new Murmur3_32Hasher(this.f87727b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Murmur3_32HashFunction)) {
            return false;
        }
        Murmur3_32HashFunction murmur3_32HashFunction = (Murmur3_32HashFunction) obj;
        return this.f87727b == murmur3_32HashFunction.f87727b && this.f87728c == murmur3_32HashFunction.f87728c;
    }

    public int hashCode() {
        return Murmur3_32HashFunction.class.hashCode() ^ this.f87727b;
    }

    public String toString() {
        int i3 = this.f87727b;
        StringBuilder sb = new StringBuilder(31);
        sb.append("Hashing.murmur3_32(");
        sb.append(i3);
        sb.append(")");
        return sb.toString();
    }
}
