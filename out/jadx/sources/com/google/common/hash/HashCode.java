package com.google.common.hash;

import com.applovin.exoplayer2.common.base.Ascii;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
@ElementTypesAreNonnullByDefault
public abstract class HashCode {

    /* JADX INFO: renamed from: b */
    private static final char[] f87679b = "0123456789abcdef".toCharArray();

    /* JADX INFO: loaded from: classes2.dex */
    private static final class BytesHashCode extends HashCode implements Serializable {

        /* JADX INFO: renamed from: c */
        final byte[] f87680c;

        BytesHashCode(byte[] bArr) {
            this.f87680c = (byte[]) Preconditions.m79303q(bArr);
        }

        @Override // com.google.common.hash.HashCode
        /* JADX INFO: renamed from: a */
        public byte[] mo81452a() {
            return (byte[]) this.f87680c.clone();
        }

        @Override // com.google.common.hash.HashCode
        /* JADX INFO: renamed from: b */
        public int mo81453b() {
            byte[] bArr = this.f87680c;
            Preconditions.m79311y(bArr.length >= 4, "HashCode#asInt() requires >= 4 bytes (it only has %s bytes).", bArr.length);
            byte[] bArr2 = this.f87680c;
            return ((bArr2[3] & 255) << 24) | (bArr2[0] & 255) | ((bArr2[1] & 255) << 8) | ((bArr2[2] & 255) << 16);
        }

        @Override // com.google.common.hash.HashCode
        /* JADX INFO: renamed from: c */
        public long mo81454c() {
            byte[] bArr = this.f87680c;
            Preconditions.m79311y(bArr.length >= 8, "HashCode#asLong() requires >= 8 bytes (it only has %s bytes).", bArr.length);
            return m81460n();
        }

        @Override // com.google.common.hash.HashCode
        /* JADX INFO: renamed from: d */
        public int mo81455d() {
            return this.f87680c.length * 8;
        }

        @Override // com.google.common.hash.HashCode
        /* JADX INFO: renamed from: e */
        boolean mo81456e(HashCode hashCode) {
            if (this.f87680c.length != hashCode.mo81457j().length) {
                return false;
            }
            int i3 = 0;
            boolean z2 = true;
            while (true) {
                byte[] bArr = this.f87680c;
                if (i3 >= bArr.length) {
                    return z2;
                }
                z2 &= bArr[i3] == hashCode.mo81457j()[i3];
                i3++;
            }
        }

        @Override // com.google.common.hash.HashCode
        /* JADX INFO: renamed from: j */
        byte[] mo81457j() {
            return this.f87680c;
        }

        @Override // com.google.common.hash.HashCode
        /* JADX INFO: renamed from: m */
        void mo81459m(byte[] bArr, int i3, int i4) {
            System.arraycopy(this.f87680c, 0, bArr, i3, i4);
        }

        /* JADX INFO: renamed from: n */
        public long m81460n() {
            long j3 = this.f87680c[0] & 255;
            for (int i3 = 1; i3 < Math.min(this.f87680c.length, 8); i3++) {
                j3 |= (((long) this.f87680c[i3]) & 255) << (i3 * 8);
            }
            return j3;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class IntHashCode extends HashCode implements Serializable {

        /* JADX INFO: renamed from: c */
        final int f87681c;

        IntHashCode(int i3) {
            this.f87681c = i3;
        }

        @Override // com.google.common.hash.HashCode
        /* JADX INFO: renamed from: a */
        public byte[] mo81452a() {
            int i3 = this.f87681c;
            return new byte[]{(byte) i3, (byte) (i3 >> 8), (byte) (i3 >> 16), (byte) (i3 >> 24)};
        }

        @Override // com.google.common.hash.HashCode
        /* JADX INFO: renamed from: b */
        public int mo81453b() {
            return this.f87681c;
        }

        @Override // com.google.common.hash.HashCode
        /* JADX INFO: renamed from: c */
        public long mo81454c() {
            throw new IllegalStateException("this HashCode only has 32 bits; cannot create a long");
        }

        @Override // com.google.common.hash.HashCode
        /* JADX INFO: renamed from: d */
        public int mo81455d() {
            return 32;
        }

        @Override // com.google.common.hash.HashCode
        /* JADX INFO: renamed from: e */
        boolean mo81456e(HashCode hashCode) {
            return this.f87681c == hashCode.mo81453b();
        }

        @Override // com.google.common.hash.HashCode
        /* JADX INFO: renamed from: m */
        void mo81459m(byte[] bArr, int i3, int i4) {
            for (int i5 = 0; i5 < i4; i5++) {
                bArr[i3 + i5] = (byte) (this.f87681c >> (i5 * 8));
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static final class LongHashCode extends HashCode implements Serializable {

        /* JADX INFO: renamed from: c */
        final long f87682c;

        LongHashCode(long j3) {
            this.f87682c = j3;
        }

        @Override // com.google.common.hash.HashCode
        /* JADX INFO: renamed from: a */
        public byte[] mo81452a() {
            long j3 = this.f87682c;
            return new byte[]{(byte) j3, (byte) (j3 >> 8), (byte) (j3 >> 16), (byte) (j3 >> 24), (byte) (j3 >> 32), (byte) (j3 >> 40), (byte) (j3 >> 48), (byte) (j3 >> 56)};
        }

        @Override // com.google.common.hash.HashCode
        /* JADX INFO: renamed from: b */
        public int mo81453b() {
            return (int) this.f87682c;
        }

        @Override // com.google.common.hash.HashCode
        /* JADX INFO: renamed from: c */
        public long mo81454c() {
            return this.f87682c;
        }

        @Override // com.google.common.hash.HashCode
        /* JADX INFO: renamed from: d */
        public int mo81455d() {
            return 64;
        }

        @Override // com.google.common.hash.HashCode
        /* JADX INFO: renamed from: e */
        boolean mo81456e(HashCode hashCode) {
            return this.f87682c == hashCode.mo81454c();
        }

        @Override // com.google.common.hash.HashCode
        /* JADX INFO: renamed from: m */
        void mo81459m(byte[] bArr, int i3, int i4) {
            for (int i5 = 0; i5 < i4; i5++) {
                bArr[i3 + i5] = (byte) (this.f87682c >> (i5 * 8));
            }
        }
    }

    HashCode() {
    }

    /* JADX INFO: renamed from: f */
    static HashCode m81449f(byte[] bArr) {
        return new BytesHashCode(bArr);
    }

    /* JADX INFO: renamed from: g */
    public static HashCode m81450g(int i3) {
        return new IntHashCode(i3);
    }

    /* JADX INFO: renamed from: i */
    public static HashCode m81451i(long j3) {
        return new LongHashCode(j3);
    }

    /* JADX INFO: renamed from: a */
    public abstract byte[] mo81452a();

    /* JADX INFO: renamed from: b */
    public abstract int mo81453b();

    /* JADX INFO: renamed from: c */
    public abstract long mo81454c();

    /* JADX INFO: renamed from: d */
    public abstract int mo81455d();

    /* JADX INFO: renamed from: e */
    abstract boolean mo81456e(HashCode hashCode);

    public final boolean equals(Object obj) {
        if (!(obj instanceof HashCode)) {
            return false;
        }
        HashCode hashCode = (HashCode) obj;
        return mo81455d() == hashCode.mo81455d() && mo81456e(hashCode);
    }

    public final int hashCode() {
        if (mo81455d() >= 32) {
            return mo81453b();
        }
        byte[] bArrMo81457j = mo81457j();
        int i3 = bArrMo81457j[0] & 255;
        for (int i4 = 1; i4 < bArrMo81457j.length; i4++) {
            i3 |= (bArrMo81457j[i4] & 255) << (i4 * 8);
        }
        return i3;
    }

    /* JADX INFO: renamed from: j */
    byte[] mo81457j() {
        return mo81452a();
    }

    /* JADX INFO: renamed from: k */
    public int m81458k(byte[] bArr, int i3, int i4) {
        int iM81718l = Ints.m81718l(i4, mo81455d() / 8);
        Preconditions.m79308v(i3, i3 + iM81718l, bArr.length);
        mo81459m(bArr, i3, iM81718l);
        return iM81718l;
    }

    /* JADX INFO: renamed from: m */
    abstract void mo81459m(byte[] bArr, int i3, int i4);

    public final String toString() {
        byte[] bArrMo81457j = mo81457j();
        StringBuilder sb = new StringBuilder(bArrMo81457j.length * 2);
        for (byte b3 : bArrMo81457j) {
            char[] cArr = f87679b;
            sb.append(cArr[(b3 >> 4) & 15]);
            sb.append(cArr[b3 & Ascii.f52489SI]);
        }
        return sb.toString();
    }
}
