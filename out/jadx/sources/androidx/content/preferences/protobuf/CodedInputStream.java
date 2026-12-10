package androidx.content.preferences.protobuf;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
public abstract class CodedInputStream {

    /* JADX INFO: renamed from: a */
    int f36644a;

    /* JADX INFO: renamed from: b */
    int f36645b;

    /* JADX INFO: renamed from: c */
    int f36646c;

    /* JADX INFO: renamed from: d */
    CodedInputStreamReader f36647d;

    /* JADX INFO: renamed from: e */
    private boolean f36648e;

    /* JADX INFO: loaded from: classes7.dex */
    private static final class ArrayDecoder extends CodedInputStream {

        /* JADX INFO: renamed from: f */
        private final byte[] f36649f;

        /* JADX INFO: renamed from: g */
        private final boolean f36650g;

        /* JADX INFO: renamed from: h */
        private int f36651h;

        /* JADX INFO: renamed from: i */
        private int f36652i;

        /* JADX INFO: renamed from: j */
        private int f36653j;

        /* JADX INFO: renamed from: k */
        private int f36654k;

        /* JADX INFO: renamed from: l */
        private int f36655l;

        /* JADX INFO: renamed from: m */
        private boolean f36656m;

        /* JADX INFO: renamed from: n */
        private int f36657n;

        private ArrayDecoder(byte[] bArr, int i3, int i4, boolean z2) {
            super();
            this.f36657n = Integer.MAX_VALUE;
            this.f36649f = bArr;
            this.f36651h = i4 + i3;
            this.f36653j = i3;
            this.f36654k = i3;
            this.f36650g = z2;
        }

        /* JADX INFO: renamed from: N */
        private void m29410N() {
            int i3 = this.f36651h + this.f36652i;
            this.f36651h = i3;
            int i4 = i3 - this.f36654k;
            int i5 = this.f36657n;
            if (i4 <= i5) {
                this.f36652i = 0;
                return;
            }
            int i6 = i4 - i5;
            this.f36652i = i6;
            this.f36651h = i3 - i6;
        }

        /* JADX INFO: renamed from: Q */
        private void m29411Q() throws InvalidProtocolBufferException {
            if (this.f36651h - this.f36653j >= 10) {
                m29412R();
            } else {
                m29413S();
            }
        }

        /* JADX INFO: renamed from: R */
        private void m29412R() throws InvalidProtocolBufferException {
            for (int i3 = 0; i3 < 10; i3++) {
                byte[] bArr = this.f36649f;
                int i4 = this.f36653j;
                this.f36653j = i4 + 1;
                if (bArr[i4] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m29766e();
        }

        /* JADX INFO: renamed from: S */
        private void m29413S() throws InvalidProtocolBufferException {
            for (int i3 = 0; i3 < 10; i3++) {
                if (m29414G() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m29766e();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: A */
        public String mo29386A() throws InvalidProtocolBufferException {
            int iM29418K = m29418K();
            if (iM29418K > 0) {
                int i3 = this.f36651h;
                int i4 = this.f36653j;
                if (iM29418K <= i3 - i4) {
                    String str = new String(this.f36649f, i4, iM29418K, Internal.f36896a);
                    this.f36653j += iM29418K;
                    return str;
                }
            }
            if (iM29418K == 0) {
                return "";
            }
            if (iM29418K < 0) {
                throw InvalidProtocolBufferException.m29767f();
            }
            throw InvalidProtocolBufferException.m29771m();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: B */
        public String mo29387B() throws InvalidProtocolBufferException {
            int iM29418K = m29418K();
            if (iM29418K > 0) {
                int i3 = this.f36651h;
                int i4 = this.f36653j;
                if (iM29418K <= i3 - i4) {
                    String strM30201h = Utf8.m30201h(this.f36649f, i4, iM29418K);
                    this.f36653j += iM29418K;
                    return strM30201h;
                }
            }
            if (iM29418K == 0) {
                return "";
            }
            if (iM29418K <= 0) {
                throw InvalidProtocolBufferException.m29767f();
            }
            throw InvalidProtocolBufferException.m29771m();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: C */
        public int mo29388C() throws InvalidProtocolBufferException {
            if (mo29394e()) {
                this.f36655l = 0;
                return 0;
            }
            int iM29418K = m29418K();
            this.f36655l = iM29418K;
            if (WireFormat.m30261a(iM29418K) != 0) {
                return this.f36655l;
            }
            throw InvalidProtocolBufferException.m29763b();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: D */
        public int mo29389D() {
            return m29418K();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: E */
        public long mo29390E() {
            return m29419L();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: F */
        public boolean mo29391F(int i3) throws InvalidProtocolBufferException {
            int iM30262b = WireFormat.m30262b(i3);
            if (iM30262b == 0) {
                m29411Q();
                return true;
            }
            if (iM30262b == 1) {
                m29422P(8);
                return true;
            }
            if (iM30262b == 2) {
                m29422P(m29418K());
                return true;
            }
            if (iM30262b == 3) {
                m29421O();
                mo29392a(WireFormat.m30263c(WireFormat.m30261a(i3), 4));
                return true;
            }
            if (iM30262b == 4) {
                return false;
            }
            if (iM30262b != 5) {
                throw InvalidProtocolBufferException.m29765d();
            }
            m29422P(4);
            return true;
        }

        /* JADX INFO: renamed from: G */
        public byte m29414G() throws InvalidProtocolBufferException {
            int i3 = this.f36653j;
            if (i3 == this.f36651h) {
                throw InvalidProtocolBufferException.m29771m();
            }
            byte[] bArr = this.f36649f;
            this.f36653j = i3 + 1;
            return bArr[i3];
        }

        /* JADX INFO: renamed from: H */
        public byte[] m29415H(int i3) throws InvalidProtocolBufferException {
            if (i3 > 0) {
                int i4 = this.f36651h;
                int i5 = this.f36653j;
                if (i3 <= i4 - i5) {
                    int i6 = i3 + i5;
                    this.f36653j = i6;
                    return Arrays.copyOfRange(this.f36649f, i5, i6);
                }
            }
            if (i3 > 0) {
                throw InvalidProtocolBufferException.m29771m();
            }
            if (i3 == 0) {
                return Internal.f36898c;
            }
            throw InvalidProtocolBufferException.m29767f();
        }

        /* JADX INFO: renamed from: I */
        public int m29416I() throws InvalidProtocolBufferException {
            int i3 = this.f36653j;
            if (this.f36651h - i3 < 4) {
                throw InvalidProtocolBufferException.m29771m();
            }
            byte[] bArr = this.f36649f;
            this.f36653j = i3 + 4;
            return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: J */
        public long m29417J() throws InvalidProtocolBufferException {
            int i3 = this.f36653j;
            if (this.f36651h - i3 < 8) {
                throw InvalidProtocolBufferException.m29771m();
            }
            byte[] bArr = this.f36649f;
            this.f36653j = i3 + 8;
            return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
        }

        /* JADX INFO: renamed from: K */
        public int m29418K() {
            int i3;
            int i4 = this.f36653j;
            int i5 = this.f36651h;
            if (i5 != i4) {
                byte[] bArr = this.f36649f;
                int i6 = i4 + 1;
                byte b3 = bArr[i4];
                if (b3 >= 0) {
                    this.f36653j = i6;
                    return b3;
                }
                if (i5 - i6 >= 9) {
                    int i7 = i4 + 2;
                    int i8 = (bArr[i6] << 7) ^ b3;
                    if (i8 < 0) {
                        i3 = i8 ^ (-128);
                    } else {
                        int i9 = i4 + 3;
                        int i10 = (bArr[i7] << Ascii.f52490SO) ^ i8;
                        if (i10 >= 0) {
                            i3 = i10 ^ 16256;
                        } else {
                            int i11 = i4 + 4;
                            int i12 = i10 ^ (bArr[i9] << Ascii.NAK);
                            if (i12 < 0) {
                                i3 = (-2080896) ^ i12;
                            } else {
                                i9 = i4 + 5;
                                byte b4 = bArr[i11];
                                int i13 = (i12 ^ (b4 << Ascii.f52483FS)) ^ 266354560;
                                if (b4 < 0) {
                                    i11 = i4 + 6;
                                    if (bArr[i9] < 0) {
                                        i9 = i4 + 7;
                                        if (bArr[i11] < 0) {
                                            i11 = i4 + 8;
                                            if (bArr[i9] < 0) {
                                                i9 = i4 + 9;
                                                if (bArr[i11] < 0) {
                                                    int i14 = i4 + 10;
                                                    if (bArr[i9] >= 0) {
                                                        i7 = i14;
                                                        i3 = i13;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i3 = i13;
                                }
                                i3 = i13;
                            }
                            i7 = i11;
                        }
                        i7 = i9;
                    }
                    this.f36653j = i7;
                    return i3;
                }
            }
            return (int) m29420M();
        }

        /* JADX INFO: renamed from: L */
        public long m29419L() {
            long j3;
            long j4;
            long j5;
            int i3 = this.f36653j;
            int i4 = this.f36651h;
            if (i4 != i3) {
                byte[] bArr = this.f36649f;
                int i5 = i3 + 1;
                byte b3 = bArr[i3];
                if (b3 >= 0) {
                    this.f36653j = i5;
                    return b3;
                }
                if (i4 - i5 >= 9) {
                    int i6 = i3 + 2;
                    int i7 = (bArr[i5] << 7) ^ b3;
                    if (i7 < 0) {
                        j3 = i7 ^ (-128);
                    } else {
                        int i8 = i3 + 3;
                        int i9 = (bArr[i6] << Ascii.f52490SO) ^ i7;
                        if (i9 >= 0) {
                            j3 = i9 ^ 16256;
                            i6 = i8;
                        } else {
                            int i10 = i3 + 4;
                            int i11 = i9 ^ (bArr[i8] << Ascii.NAK);
                            if (i11 < 0) {
                                long j6 = (-2080896) ^ i11;
                                i6 = i10;
                                j3 = j6;
                            } else {
                                long j7 = i11;
                                i6 = i3 + 5;
                                long j8 = j7 ^ (((long) bArr[i10]) << 28);
                                if (j8 >= 0) {
                                    j5 = 266354560;
                                } else {
                                    int i12 = i3 + 6;
                                    long j9 = j8 ^ (((long) bArr[i6]) << 35);
                                    if (j9 < 0) {
                                        j4 = -34093383808L;
                                    } else {
                                        i6 = i3 + 7;
                                        j8 = j9 ^ (((long) bArr[i12]) << 42);
                                        if (j8 >= 0) {
                                            j5 = 4363953127296L;
                                        } else {
                                            i12 = i3 + 8;
                                            j9 = j8 ^ (((long) bArr[i6]) << 49);
                                            if (j9 < 0) {
                                                j4 = -558586000294016L;
                                            } else {
                                                i6 = i3 + 9;
                                                long j10 = (j9 ^ (((long) bArr[i12]) << 56)) ^ 71499008037633920L;
                                                if (j10 < 0) {
                                                    int i13 = i3 + 10;
                                                    if (bArr[i6] >= 0) {
                                                        i6 = i13;
                                                    }
                                                }
                                                j3 = j10;
                                            }
                                        }
                                    }
                                    j3 = j9 ^ j4;
                                    i6 = i12;
                                }
                                j3 = j8 ^ j5;
                            }
                        }
                    }
                    this.f36653j = i6;
                    return j3;
                }
            }
            return m29420M();
        }

        /* JADX INFO: renamed from: M */
        long m29420M() throws InvalidProtocolBufferException {
            long j3 = 0;
            for (int i3 = 0; i3 < 64; i3 += 7) {
                byte bM29414G = m29414G();
                j3 |= ((long) (bM29414G & Ascii.DEL)) << i3;
                if ((bM29414G & 128) == 0) {
                    return j3;
                }
            }
            throw InvalidProtocolBufferException.m29766e();
        }

        /* JADX INFO: renamed from: O */
        public void m29421O() throws InvalidProtocolBufferException {
            int iMo29388C;
            do {
                iMo29388C = mo29388C();
                if (iMo29388C == 0) {
                    return;
                }
            } while (mo29391F(iMo29388C));
        }

        /* JADX INFO: renamed from: P */
        public void m29422P(int i3) throws InvalidProtocolBufferException {
            if (i3 >= 0) {
                int i4 = this.f36651h;
                int i5 = this.f36653j;
                if (i3 <= i4 - i5) {
                    this.f36653j = i5 + i3;
                    return;
                }
            }
            if (i3 >= 0) {
                throw InvalidProtocolBufferException.m29771m();
            }
            throw InvalidProtocolBufferException.m29767f();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: a */
        public void mo29392a(int i3) throws InvalidProtocolBufferException {
            if (this.f36655l != i3) {
                throw InvalidProtocolBufferException.m29762a();
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: d */
        public int mo29393d() {
            return this.f36653j - this.f36654k;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: e */
        public boolean mo29394e() {
            return this.f36653j == this.f36651h;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: l */
        public void mo29395l(int i3) {
            this.f36657n = i3;
            m29410N();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: m */
        public int mo29396m(int i3) throws InvalidProtocolBufferException {
            if (i3 < 0) {
                throw InvalidProtocolBufferException.m29767f();
            }
            int iMo29393d = i3 + mo29393d();
            int i4 = this.f36657n;
            if (iMo29393d > i4) {
                throw InvalidProtocolBufferException.m29771m();
            }
            this.f36657n = iMo29393d;
            m29410N();
            return i4;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: n */
        public boolean mo29397n() {
            return m29419L() != 0;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: o */
        public ByteString mo29398o() {
            int iM29418K = m29418K();
            if (iM29418K > 0) {
                int i3 = this.f36651h;
                int i4 = this.f36653j;
                if (iM29418K <= i3 - i4) {
                    ByteString byteStringM29341L = (this.f36650g && this.f36656m) ? ByteString.m29341L(this.f36649f, i4, iM29418K) : ByteString.m29346j(this.f36649f, i4, iM29418K);
                    this.f36653j += iM29418K;
                    return byteStringM29341L;
                }
            }
            return iM29418K == 0 ? ByteString.f36625c : ByteString.m29340I(m29415H(iM29418K));
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: p */
        public double mo29399p() {
            return Double.longBitsToDouble(m29417J());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: q */
        public int mo29400q() {
            return m29418K();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: r */
        public int mo29401r() {
            return m29416I();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: s */
        public long mo29402s() {
            return m29417J();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: t */
        public float mo29403t() {
            return Float.intBitsToFloat(m29416I());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: u */
        public int mo29404u() {
            return m29418K();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: v */
        public long mo29405v() {
            return m29419L();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: w */
        public int mo29406w() {
            return m29416I();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: x */
        public long mo29407x() {
            return m29417J();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: y */
        public int mo29408y() {
            return CodedInputStream.m29378b(m29418K());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: z */
        public long mo29409z() {
            return CodedInputStream.m29379c(m29419L());
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class IterableDirectByteBufferDecoder extends CodedInputStream {

        /* JADX INFO: renamed from: f */
        private Iterator f36658f;

        /* JADX INFO: renamed from: g */
        private ByteBuffer f36659g;

        /* JADX INFO: renamed from: h */
        private boolean f36660h;

        /* JADX INFO: renamed from: i */
        private boolean f36661i;

        /* JADX INFO: renamed from: j */
        private int f36662j;

        /* JADX INFO: renamed from: k */
        private int f36663k;

        /* JADX INFO: renamed from: l */
        private int f36664l;

        /* JADX INFO: renamed from: m */
        private int f36665m;

        /* JADX INFO: renamed from: n */
        private int f36666n;

        /* JADX INFO: renamed from: o */
        private int f36667o;

        /* JADX INFO: renamed from: p */
        private long f36668p;

        /* JADX INFO: renamed from: q */
        private long f36669q;

        /* JADX INFO: renamed from: r */
        private long f36670r;

        /* JADX INFO: renamed from: s */
        private long f36671s;

        /* JADX INFO: renamed from: G */
        private long m29423G() {
            return this.f36671s - this.f36668p;
        }

        /* JADX INFO: renamed from: H */
        private void m29424H() throws InvalidProtocolBufferException {
            if (!this.f36658f.hasNext()) {
                throw InvalidProtocolBufferException.m29771m();
            }
            m29430V();
        }

        /* JADX INFO: renamed from: J */
        private void m29425J(byte[] bArr, int i3, int i4) throws InvalidProtocolBufferException {
            if (i4 < 0 || i4 > m29427Q()) {
                if (i4 > 0) {
                    throw InvalidProtocolBufferException.m29771m();
                }
                if (i4 != 0) {
                    throw InvalidProtocolBufferException.m29767f();
                }
                return;
            }
            int i5 = i4;
            while (i5 > 0) {
                if (m29423G() == 0) {
                    m29424H();
                }
                int iMin = Math.min(i5, (int) m29423G());
                long j3 = iMin;
                UnsafeUtil.m30158n(this.f36668p, bArr, (i4 - i5) + i3, j3);
                i5 -= iMin;
                this.f36668p += j3;
            }
        }

        /* JADX INFO: renamed from: P */
        private void m29426P() {
            int i3 = this.f36662j + this.f36663k;
            this.f36662j = i3;
            int i4 = i3 - this.f36667o;
            int i5 = this.f36664l;
            if (i4 <= i5) {
                this.f36663k = 0;
                return;
            }
            int i6 = i4 - i5;
            this.f36663k = i6;
            this.f36662j = i3 - i6;
        }

        /* JADX INFO: renamed from: Q */
        private int m29427Q() {
            return (int) ((((long) (this.f36662j - this.f36666n)) - this.f36668p) + this.f36669q);
        }

        /* JADX INFO: renamed from: T */
        private void m29428T() throws InvalidProtocolBufferException {
            for (int i3 = 0; i3 < 10; i3++) {
                if (m29431I() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m29766e();
        }

        /* JADX INFO: renamed from: U */
        private ByteBuffer m29429U(int i3, int i4) {
            int iPosition = this.f36659g.position();
            int iLimit = this.f36659g.limit();
            try {
                try {
                    this.f36659g.position(i3);
                    this.f36659g.limit(i4);
                    ByteBuffer byteBufferSlice = this.f36659g.slice();
                    this.f36659g.position(iPosition);
                    this.f36659g.limit(iLimit);
                    return byteBufferSlice;
                } catch (IllegalArgumentException unused) {
                    throw InvalidProtocolBufferException.m29771m();
                }
            } catch (Throwable th) {
                this.f36659g.position(iPosition);
                this.f36659g.limit(iLimit);
                throw th;
            }
        }

        /* JADX INFO: renamed from: V */
        private void m29430V() {
            ByteBuffer byteBuffer = (ByteBuffer) this.f36658f.next();
            this.f36659g = byteBuffer;
            this.f36666n += (int) (this.f36668p - this.f36669q);
            long jPosition = byteBuffer.position();
            this.f36668p = jPosition;
            this.f36669q = jPosition;
            this.f36671s = this.f36659g.limit();
            long jM30153i = UnsafeUtil.m30153i(this.f36659g);
            this.f36670r = jM30153i;
            this.f36668p += jM30153i;
            this.f36669q += jM30153i;
            this.f36671s += jM30153i;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: A */
        public String mo29386A() throws InvalidProtocolBufferException {
            int iM29434M = m29434M();
            if (iM29434M > 0) {
                long j3 = iM29434M;
                long j4 = this.f36671s;
                long j5 = this.f36668p;
                if (j3 <= j4 - j5) {
                    byte[] bArr = new byte[iM29434M];
                    UnsafeUtil.m30158n(j5, bArr, 0L, j3);
                    String str = new String(bArr, Internal.f36896a);
                    this.f36668p += j3;
                    return str;
                }
            }
            if (iM29434M > 0 && iM29434M <= m29427Q()) {
                byte[] bArr2 = new byte[iM29434M];
                m29425J(bArr2, 0, iM29434M);
                return new String(bArr2, Internal.f36896a);
            }
            if (iM29434M == 0) {
                return "";
            }
            if (iM29434M < 0) {
                throw InvalidProtocolBufferException.m29767f();
            }
            throw InvalidProtocolBufferException.m29771m();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: B */
        public String mo29387B() throws InvalidProtocolBufferException {
            int iM29434M = m29434M();
            if (iM29434M > 0) {
                long j3 = iM29434M;
                long j4 = this.f36671s;
                long j5 = this.f36668p;
                if (j3 <= j4 - j5) {
                    String strM30200g = Utf8.m30200g(this.f36659g, (int) (j5 - this.f36669q), iM29434M);
                    this.f36668p += j3;
                    return strM30200g;
                }
            }
            if (iM29434M >= 0 && iM29434M <= m29427Q()) {
                byte[] bArr = new byte[iM29434M];
                m29425J(bArr, 0, iM29434M);
                return Utf8.m30201h(bArr, 0, iM29434M);
            }
            if (iM29434M == 0) {
                return "";
            }
            if (iM29434M <= 0) {
                throw InvalidProtocolBufferException.m29767f();
            }
            throw InvalidProtocolBufferException.m29771m();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: C */
        public int mo29388C() throws InvalidProtocolBufferException {
            if (mo29394e()) {
                this.f36665m = 0;
                return 0;
            }
            int iM29434M = m29434M();
            this.f36665m = iM29434M;
            if (WireFormat.m30261a(iM29434M) != 0) {
                return this.f36665m;
            }
            throw InvalidProtocolBufferException.m29763b();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: D */
        public int mo29389D() {
            return m29434M();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: E */
        public long mo29390E() {
            return m29435N();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: F */
        public boolean mo29391F(int i3) throws InvalidProtocolBufferException {
            int iM30262b = WireFormat.m30262b(i3);
            if (iM30262b == 0) {
                m29428T();
                return true;
            }
            if (iM30262b == 1) {
                m29438S(8);
                return true;
            }
            if (iM30262b == 2) {
                m29438S(m29434M());
                return true;
            }
            if (iM30262b == 3) {
                m29437R();
                mo29392a(WireFormat.m30263c(WireFormat.m30261a(i3), 4));
                return true;
            }
            if (iM30262b == 4) {
                return false;
            }
            if (iM30262b != 5) {
                throw InvalidProtocolBufferException.m29765d();
            }
            m29438S(4);
            return true;
        }

        /* JADX INFO: renamed from: I */
        public byte m29431I() throws InvalidProtocolBufferException {
            if (m29423G() == 0) {
                m29424H();
            }
            long j3 = this.f36668p;
            this.f36668p = 1 + j3;
            return UnsafeUtil.m30166v(j3);
        }

        /* JADX INFO: renamed from: K */
        public int m29432K() {
            if (m29423G() < 4) {
                return (m29431I() & 255) | ((m29431I() & 255) << 8) | ((m29431I() & 255) << 16) | ((m29431I() & 255) << 24);
            }
            long j3 = this.f36668p;
            this.f36668p = 4 + j3;
            return ((UnsafeUtil.m30166v(j3 + 3) & 255) << 24) | (UnsafeUtil.m30166v(j3) & 255) | ((UnsafeUtil.m30166v(1 + j3) & 255) << 8) | ((UnsafeUtil.m30166v(2 + j3) & 255) << 16);
        }

        /* JADX INFO: renamed from: L */
        public long m29433L() {
            if (m29423G() < 8) {
                return (((long) m29431I()) & 255) | ((((long) m29431I()) & 255) << 8) | ((((long) m29431I()) & 255) << 16) | ((((long) m29431I()) & 255) << 24) | ((((long) m29431I()) & 255) << 32) | ((((long) m29431I()) & 255) << 40) | ((((long) m29431I()) & 255) << 48) | ((((long) m29431I()) & 255) << 56);
            }
            long j3 = this.f36668p;
            this.f36668p = 8 + j3;
            return ((((long) UnsafeUtil.m30166v(j3 + 7)) & 255) << 56) | ((((long) UnsafeUtil.m30166v(2 + j3)) & 255) << 16) | (((long) UnsafeUtil.m30166v(j3)) & 255) | ((((long) UnsafeUtil.m30166v(1 + j3)) & 255) << 8) | ((((long) UnsafeUtil.m30166v(3 + j3)) & 255) << 24) | ((((long) UnsafeUtil.m30166v(4 + j3)) & 255) << 32) | ((((long) UnsafeUtil.m30166v(5 + j3)) & 255) << 40) | ((((long) UnsafeUtil.m30166v(6 + j3)) & 255) << 48);
        }

        /* JADX INFO: renamed from: M */
        public int m29434M() {
            int i3;
            long j3 = this.f36668p;
            if (this.f36671s != j3) {
                long j4 = j3 + 1;
                byte bM30166v = UnsafeUtil.m30166v(j3);
                if (bM30166v >= 0) {
                    this.f36668p++;
                    return bM30166v;
                }
                if (this.f36671s - this.f36668p >= 10) {
                    long j5 = 2 + j3;
                    int iM30166v = (UnsafeUtil.m30166v(j4) << 7) ^ bM30166v;
                    if (iM30166v < 0) {
                        i3 = iM30166v ^ (-128);
                    } else {
                        long j6 = 3 + j3;
                        int iM30166v2 = (UnsafeUtil.m30166v(j5) << Ascii.f52490SO) ^ iM30166v;
                        if (iM30166v2 >= 0) {
                            i3 = iM30166v2 ^ 16256;
                        } else {
                            long j7 = 4 + j3;
                            int iM30166v3 = iM30166v2 ^ (UnsafeUtil.m30166v(j6) << Ascii.NAK);
                            if (iM30166v3 < 0) {
                                i3 = (-2080896) ^ iM30166v3;
                            } else {
                                j6 = 5 + j3;
                                byte bM30166v2 = UnsafeUtil.m30166v(j7);
                                int i4 = (iM30166v3 ^ (bM30166v2 << Ascii.f52483FS)) ^ 266354560;
                                if (bM30166v2 < 0) {
                                    j7 = 6 + j3;
                                    if (UnsafeUtil.m30166v(j6) < 0) {
                                        j6 = 7 + j3;
                                        if (UnsafeUtil.m30166v(j7) < 0) {
                                            j7 = 8 + j3;
                                            if (UnsafeUtil.m30166v(j6) < 0) {
                                                j6 = 9 + j3;
                                                if (UnsafeUtil.m30166v(j7) < 0) {
                                                    long j8 = j3 + 10;
                                                    if (UnsafeUtil.m30166v(j6) >= 0) {
                                                        i3 = i4;
                                                        j5 = j8;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i3 = i4;
                                }
                                i3 = i4;
                            }
                            j5 = j7;
                        }
                        j5 = j6;
                    }
                    this.f36668p = j5;
                    return i3;
                }
            }
            return (int) m29436O();
        }

        /* JADX INFO: renamed from: N */
        public long m29435N() {
            long j3;
            long j4;
            long j5;
            long j6 = this.f36668p;
            if (this.f36671s != j6) {
                long j7 = j6 + 1;
                byte bM30166v = UnsafeUtil.m30166v(j6);
                if (bM30166v >= 0) {
                    this.f36668p++;
                    return bM30166v;
                }
                if (this.f36671s - this.f36668p >= 10) {
                    long j8 = 2 + j6;
                    int iM30166v = (UnsafeUtil.m30166v(j7) << 7) ^ bM30166v;
                    if (iM30166v < 0) {
                        j3 = iM30166v ^ (-128);
                    } else {
                        long j9 = 3 + j6;
                        int iM30166v2 = (UnsafeUtil.m30166v(j8) << Ascii.f52490SO) ^ iM30166v;
                        if (iM30166v2 >= 0) {
                            j3 = iM30166v2 ^ 16256;
                            j8 = j9;
                        } else {
                            long j10 = 4 + j6;
                            int iM30166v3 = iM30166v2 ^ (UnsafeUtil.m30166v(j9) << Ascii.NAK);
                            if (iM30166v3 < 0) {
                                j3 = (-2080896) ^ iM30166v3;
                                j8 = j10;
                            } else {
                                long j11 = 5 + j6;
                                long jM30166v = (((long) UnsafeUtil.m30166v(j10)) << 28) ^ ((long) iM30166v3);
                                if (jM30166v >= 0) {
                                    j5 = 266354560;
                                } else {
                                    long j12 = 6 + j6;
                                    long jM30166v2 = jM30166v ^ (((long) UnsafeUtil.m30166v(j11)) << 35);
                                    if (jM30166v2 < 0) {
                                        j4 = -34093383808L;
                                    } else {
                                        j11 = 7 + j6;
                                        jM30166v = jM30166v2 ^ (((long) UnsafeUtil.m30166v(j12)) << 42);
                                        if (jM30166v >= 0) {
                                            j5 = 4363953127296L;
                                        } else {
                                            j12 = 8 + j6;
                                            jM30166v2 = jM30166v ^ (((long) UnsafeUtil.m30166v(j11)) << 49);
                                            if (jM30166v2 < 0) {
                                                j4 = -558586000294016L;
                                            } else {
                                                j11 = 9 + j6;
                                                long jM30166v3 = (jM30166v2 ^ (((long) UnsafeUtil.m30166v(j12)) << 56)) ^ 71499008037633920L;
                                                if (jM30166v3 < 0) {
                                                    long j13 = j6 + 10;
                                                    if (UnsafeUtil.m30166v(j11) >= 0) {
                                                        j3 = jM30166v3;
                                                        j8 = j13;
                                                    }
                                                } else {
                                                    j3 = jM30166v3;
                                                    j8 = j11;
                                                }
                                            }
                                        }
                                    }
                                    j3 = j4 ^ jM30166v2;
                                    j8 = j12;
                                }
                                j3 = j5 ^ jM30166v;
                                j8 = j11;
                            }
                        }
                    }
                    this.f36668p = j8;
                    return j3;
                }
            }
            return m29436O();
        }

        /* JADX INFO: renamed from: O */
        long m29436O() throws InvalidProtocolBufferException {
            long j3 = 0;
            for (int i3 = 0; i3 < 64; i3 += 7) {
                byte bM29431I = m29431I();
                j3 |= ((long) (bM29431I & Ascii.DEL)) << i3;
                if ((bM29431I & 128) == 0) {
                    return j3;
                }
            }
            throw InvalidProtocolBufferException.m29766e();
        }

        /* JADX INFO: renamed from: R */
        public void m29437R() throws InvalidProtocolBufferException {
            int iMo29388C;
            do {
                iMo29388C = mo29388C();
                if (iMo29388C == 0) {
                    return;
                }
            } while (mo29391F(iMo29388C));
        }

        /* JADX INFO: renamed from: S */
        public void m29438S(int i3) throws InvalidProtocolBufferException {
            if (i3 < 0 || i3 > (((long) (this.f36662j - this.f36666n)) - this.f36668p) + this.f36669q) {
                if (i3 >= 0) {
                    throw InvalidProtocolBufferException.m29771m();
                }
                throw InvalidProtocolBufferException.m29767f();
            }
            while (i3 > 0) {
                if (m29423G() == 0) {
                    m29424H();
                }
                int iMin = Math.min(i3, (int) m29423G());
                i3 -= iMin;
                this.f36668p += (long) iMin;
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: a */
        public void mo29392a(int i3) throws InvalidProtocolBufferException {
            if (this.f36665m != i3) {
                throw InvalidProtocolBufferException.m29762a();
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: d */
        public int mo29393d() {
            return (int) ((((long) (this.f36666n - this.f36667o)) + this.f36668p) - this.f36669q);
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: e */
        public boolean mo29394e() {
            return (((long) this.f36666n) + this.f36668p) - this.f36669q == ((long) this.f36662j);
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: l */
        public void mo29395l(int i3) {
            this.f36664l = i3;
            m29426P();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: m */
        public int mo29396m(int i3) throws InvalidProtocolBufferException {
            if (i3 < 0) {
                throw InvalidProtocolBufferException.m29767f();
            }
            int iMo29393d = i3 + mo29393d();
            int i4 = this.f36664l;
            if (iMo29393d > i4) {
                throw InvalidProtocolBufferException.m29771m();
            }
            this.f36664l = iMo29393d;
            m29426P();
            return i4;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: n */
        public boolean mo29397n() {
            return m29435N() != 0;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: o */
        public ByteString mo29398o() throws InvalidProtocolBufferException {
            int iM29434M = m29434M();
            if (iM29434M > 0) {
                long j3 = iM29434M;
                long j4 = this.f36671s;
                long j5 = this.f36668p;
                if (j3 <= j4 - j5) {
                    if (this.f36660h && this.f36661i) {
                        int i3 = (int) (j5 - this.f36670r);
                        ByteString byteStringM29339H = ByteString.m29339H(m29429U(i3, iM29434M + i3));
                        this.f36668p += j3;
                        return byteStringM29339H;
                    }
                    byte[] bArr = new byte[iM29434M];
                    UnsafeUtil.m30158n(j5, bArr, 0L, j3);
                    this.f36668p += j3;
                    return ByteString.m29340I(bArr);
                }
            }
            if (iM29434M > 0 && iM29434M <= m29427Q()) {
                byte[] bArr2 = new byte[iM29434M];
                m29425J(bArr2, 0, iM29434M);
                return ByteString.m29340I(bArr2);
            }
            if (iM29434M == 0) {
                return ByteString.f36625c;
            }
            if (iM29434M < 0) {
                throw InvalidProtocolBufferException.m29767f();
            }
            throw InvalidProtocolBufferException.m29771m();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: p */
        public double mo29399p() {
            return Double.longBitsToDouble(m29433L());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: q */
        public int mo29400q() {
            return m29434M();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: r */
        public int mo29401r() {
            return m29432K();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: s */
        public long mo29402s() {
            return m29433L();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: t */
        public float mo29403t() {
            return Float.intBitsToFloat(m29432K());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: u */
        public int mo29404u() {
            return m29434M();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: v */
        public long mo29405v() {
            return m29435N();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: w */
        public int mo29406w() {
            return m29432K();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: x */
        public long mo29407x() {
            return m29433L();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: y */
        public int mo29408y() {
            return CodedInputStream.m29378b(m29434M());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: z */
        public long mo29409z() {
            return CodedInputStream.m29379c(m29435N());
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private static final class StreamDecoder extends CodedInputStream {

        /* JADX INFO: renamed from: f */
        private final InputStream f36672f;

        /* JADX INFO: renamed from: g */
        private final byte[] f36673g;

        /* JADX INFO: renamed from: h */
        private int f36674h;

        /* JADX INFO: renamed from: i */
        private int f36675i;

        /* JADX INFO: renamed from: j */
        private int f36676j;

        /* JADX INFO: renamed from: k */
        private int f36677k;

        /* JADX INFO: renamed from: l */
        private int f36678l;

        /* JADX INFO: renamed from: m */
        private int f36679m;

        /* JADX INFO: renamed from: n */
        private RefillCallback f36680n;

        /* JADX INFO: loaded from: classes10.dex */
        private interface RefillCallback {
            void onRefill();
        }

        /* JADX INFO: loaded from: classes10.dex */
        private class SkippedDataSink implements RefillCallback {

            /* JADX INFO: renamed from: a */
            private int f36681a;

            /* JADX INFO: renamed from: b */
            private ByteArrayOutputStream f36682b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ StreamDecoder f36683c;

            @Override // androidx.datastore.preferences.protobuf.CodedInputStream.StreamDecoder.RefillCallback
            public void onRefill() {
                if (this.f36682b == null) {
                    this.f36682b = new ByteArrayOutputStream();
                }
                this.f36682b.write(this.f36683c.f36673g, this.f36681a, this.f36683c.f36676j - this.f36681a);
                this.f36681a = 0;
            }
        }

        private StreamDecoder(InputStream inputStream, int i3) {
            super();
            this.f36679m = Integer.MAX_VALUE;
            this.f36680n = null;
            Internal.m29748b(inputStream, "input");
            this.f36672f = inputStream;
            this.f36673g = new byte[i3];
            this.f36674h = 0;
            this.f36676j = 0;
            this.f36678l = 0;
        }

        /* JADX INFO: renamed from: I */
        private ByteString m29441I(int i3) throws IOException {
            byte[] bArrM29443L = m29443L(i3);
            if (bArrM29443L != null) {
                return ByteString.m29345g(bArrM29443L);
            }
            int i4 = this.f36676j;
            int i5 = this.f36674h;
            int length = i5 - i4;
            this.f36678l += i5;
            this.f36676j = 0;
            this.f36674h = 0;
            List<byte[]> listM29444M = m29444M(i3 - length);
            byte[] bArr = new byte[i3];
            System.arraycopy(this.f36673g, i4, bArr, 0, length);
            for (byte[] bArr2 : listM29444M) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return ByteString.m29340I(bArr);
        }

        /* JADX INFO: renamed from: K */
        private byte[] m29442K(int i3, boolean z2) throws IOException {
            byte[] bArrM29443L = m29443L(i3);
            if (bArrM29443L != null) {
                return z2 ? (byte[]) bArrM29443L.clone() : bArrM29443L;
            }
            int i4 = this.f36676j;
            int i5 = this.f36674h;
            int length = i5 - i4;
            this.f36678l += i5;
            this.f36676j = 0;
            this.f36674h = 0;
            List<byte[]> listM29444M = m29444M(i3 - length);
            byte[] bArr = new byte[i3];
            System.arraycopy(this.f36673g, i4, bArr, 0, length);
            for (byte[] bArr2 : listM29444M) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: L */
        private byte[] m29443L(int i3) throws IOException {
            if (i3 == 0) {
                return Internal.f36898c;
            }
            if (i3 < 0) {
                throw InvalidProtocolBufferException.m29767f();
            }
            int i4 = this.f36678l;
            int i5 = this.f36676j;
            int i6 = i4 + i5 + i3;
            if (i6 - this.f36646c > 0) {
                throw InvalidProtocolBufferException.m29770k();
            }
            int i7 = this.f36679m;
            if (i6 > i7) {
                m29459V((i7 - i4) - i5);
                throw InvalidProtocolBufferException.m29771m();
            }
            int i8 = this.f36674h - i5;
            int i9 = i3 - i8;
            if (i9 >= 4096 && i9 > this.f36672f.available()) {
                return null;
            }
            byte[] bArr = new byte[i3];
            System.arraycopy(this.f36673g, this.f36676j, bArr, 0, i8);
            this.f36678l += this.f36674h;
            this.f36676j = 0;
            this.f36674h = 0;
            while (i8 < i3) {
                int i10 = this.f36672f.read(bArr, i8, i3 - i8);
                if (i10 == -1) {
                    throw InvalidProtocolBufferException.m29771m();
                }
                this.f36678l += i10;
                i8 += i10;
            }
            return bArr;
        }

        /* JADX INFO: renamed from: M */
        private List m29444M(int i3) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i3 > 0) {
                int iMin = Math.min(i3, 4096);
                byte[] bArr = new byte[iMin];
                int i4 = 0;
                while (i4 < iMin) {
                    int i5 = this.f36672f.read(bArr, i4, iMin - i4);
                    if (i5 == -1) {
                        throw InvalidProtocolBufferException.m29771m();
                    }
                    this.f36678l += i5;
                    i4 += i5;
                }
                i3 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: S */
        private void m29445S() {
            int i3 = this.f36674h + this.f36675i;
            this.f36674h = i3;
            int i4 = this.f36678l + i3;
            int i5 = this.f36679m;
            if (i4 <= i5) {
                this.f36675i = 0;
                return;
            }
            int i6 = i4 - i5;
            this.f36675i = i6;
            this.f36674h = i3 - i6;
        }

        /* JADX INFO: renamed from: T */
        private void m29446T(int i3) throws InvalidProtocolBufferException {
            if (m29451a0(i3)) {
                return;
            }
            if (i3 <= (this.f36646c - this.f36678l) - this.f36676j) {
                throw InvalidProtocolBufferException.m29771m();
            }
            throw InvalidProtocolBufferException.m29770k();
        }

        /* JADX INFO: renamed from: W */
        private void m29447W(int i3) throws InvalidProtocolBufferException {
            if (i3 < 0) {
                throw InvalidProtocolBufferException.m29767f();
            }
            int i4 = this.f36678l;
            int i5 = this.f36676j;
            int i6 = i4 + i5 + i3;
            int i7 = this.f36679m;
            if (i6 > i7) {
                m29459V((i7 - i4) - i5);
                throw InvalidProtocolBufferException.m29771m();
            }
            int i8 = 0;
            if (this.f36680n == null) {
                this.f36678l = i4 + i5;
                int i9 = this.f36674h - i5;
                this.f36674h = 0;
                this.f36676j = 0;
                i8 = i9;
                while (i8 < i3) {
                    try {
                        long j3 = i3 - i8;
                        long jSkip = this.f36672f.skip(j3);
                        if (jSkip < 0 || jSkip > j3) {
                            throw new IllegalStateException(this.f36672f.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                        }
                        if (jSkip == 0) {
                            break;
                        } else {
                            i8 += (int) jSkip;
                        }
                    } finally {
                        this.f36678l += i8;
                        m29445S();
                    }
                }
            }
            if (i8 >= i3) {
                return;
            }
            int i10 = this.f36674h;
            int i11 = i10 - this.f36676j;
            this.f36676j = i10;
            m29446T(1);
            while (true) {
                int i12 = i3 - i11;
                int i13 = this.f36674h;
                if (i12 <= i13) {
                    this.f36676j = i12;
                    return;
                } else {
                    i11 += i13;
                    this.f36676j = i13;
                    m29446T(1);
                }
            }
        }

        /* JADX INFO: renamed from: X */
        private void m29448X() throws InvalidProtocolBufferException {
            if (this.f36674h - this.f36676j >= 10) {
                m29449Y();
            } else {
                m29450Z();
            }
        }

        /* JADX INFO: renamed from: Y */
        private void m29449Y() throws InvalidProtocolBufferException {
            for (int i3 = 0; i3 < 10; i3++) {
                byte[] bArr = this.f36673g;
                int i4 = this.f36676j;
                this.f36676j = i4 + 1;
                if (bArr[i4] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m29766e();
        }

        /* JADX INFO: renamed from: Z */
        private void m29450Z() throws InvalidProtocolBufferException {
            for (int i3 = 0; i3 < 10; i3++) {
                if (m29452J() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m29766e();
        }

        /* JADX INFO: renamed from: a0 */
        private boolean m29451a0(int i3) throws IOException {
            int i4 = this.f36676j;
            if (i4 + i3 <= this.f36674h) {
                throw new IllegalStateException("refillBuffer() called when " + i3 + " bytes were already available in buffer");
            }
            int i5 = this.f36646c;
            int i6 = this.f36678l;
            if (i3 > (i5 - i6) - i4 || i6 + i4 + i3 > this.f36679m) {
                return false;
            }
            RefillCallback refillCallback = this.f36680n;
            if (refillCallback != null) {
                refillCallback.onRefill();
            }
            int i7 = this.f36676j;
            if (i7 > 0) {
                int i8 = this.f36674h;
                if (i8 > i7) {
                    byte[] bArr = this.f36673g;
                    System.arraycopy(bArr, i7, bArr, 0, i8 - i7);
                }
                this.f36678l += i7;
                this.f36674h -= i7;
                this.f36676j = 0;
            }
            InputStream inputStream = this.f36672f;
            byte[] bArr2 = this.f36673g;
            int i9 = this.f36674h;
            int i10 = inputStream.read(bArr2, i9, Math.min(bArr2.length - i9, (this.f36646c - this.f36678l) - i9));
            if (i10 == 0 || i10 < -1 || i10 > this.f36673g.length) {
                throw new IllegalStateException(this.f36672f.getClass() + "#read(byte[]) returned invalid result: " + i10 + "\nThe InputStream implementation is buggy.");
            }
            if (i10 <= 0) {
                return false;
            }
            this.f36674h += i10;
            m29445S();
            if (this.f36674h >= i3) {
                return true;
            }
            return m29451a0(i3);
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: A */
        public String mo29386A() throws InvalidProtocolBufferException {
            int iM29455P = m29455P();
            if (iM29455P > 0) {
                int i3 = this.f36674h;
                int i4 = this.f36676j;
                if (iM29455P <= i3 - i4) {
                    String str = new String(this.f36673g, i4, iM29455P, Internal.f36896a);
                    this.f36676j += iM29455P;
                    return str;
                }
            }
            if (iM29455P == 0) {
                return "";
            }
            if (iM29455P > this.f36674h) {
                return new String(m29442K(iM29455P, false), Internal.f36896a);
            }
            m29446T(iM29455P);
            String str2 = new String(this.f36673g, this.f36676j, iM29455P, Internal.f36896a);
            this.f36676j += iM29455P;
            return str2;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: B */
        public String mo29387B() throws IOException {
            byte[] bArrM29442K;
            int iM29455P = m29455P();
            int i3 = this.f36676j;
            int i4 = this.f36674h;
            if (iM29455P <= i4 - i3 && iM29455P > 0) {
                bArrM29442K = this.f36673g;
                this.f36676j = i3 + iM29455P;
            } else {
                if (iM29455P == 0) {
                    return "";
                }
                i3 = 0;
                if (iM29455P <= i4) {
                    m29446T(iM29455P);
                    bArrM29442K = this.f36673g;
                    this.f36676j = iM29455P;
                } else {
                    bArrM29442K = m29442K(iM29455P, false);
                }
            }
            return Utf8.m30201h(bArrM29442K, i3, iM29455P);
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: C */
        public int mo29388C() throws InvalidProtocolBufferException {
            if (mo29394e()) {
                this.f36677k = 0;
                return 0;
            }
            int iM29455P = m29455P();
            this.f36677k = iM29455P;
            if (WireFormat.m30261a(iM29455P) != 0) {
                return this.f36677k;
            }
            throw InvalidProtocolBufferException.m29763b();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: D */
        public int mo29389D() {
            return m29455P();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: E */
        public long mo29390E() {
            return m29456Q();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: F */
        public boolean mo29391F(int i3) throws InvalidProtocolBufferException {
            int iM30262b = WireFormat.m30262b(i3);
            if (iM30262b == 0) {
                m29448X();
                return true;
            }
            if (iM30262b == 1) {
                m29459V(8);
                return true;
            }
            if (iM30262b == 2) {
                m29459V(m29455P());
                return true;
            }
            if (iM30262b == 3) {
                m29458U();
                mo29392a(WireFormat.m30263c(WireFormat.m30261a(i3), 4));
                return true;
            }
            if (iM30262b == 4) {
                return false;
            }
            if (iM30262b != 5) {
                throw InvalidProtocolBufferException.m29765d();
            }
            m29459V(4);
            return true;
        }

        /* JADX INFO: renamed from: J */
        public byte m29452J() throws InvalidProtocolBufferException {
            if (this.f36676j == this.f36674h) {
                m29446T(1);
            }
            byte[] bArr = this.f36673g;
            int i3 = this.f36676j;
            this.f36676j = i3 + 1;
            return bArr[i3];
        }

        /* JADX INFO: renamed from: N */
        public int m29453N() throws InvalidProtocolBufferException {
            int i3 = this.f36676j;
            if (this.f36674h - i3 < 4) {
                m29446T(4);
                i3 = this.f36676j;
            }
            byte[] bArr = this.f36673g;
            this.f36676j = i3 + 4;
            return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
        }

        /* JADX INFO: renamed from: O */
        public long m29454O() throws InvalidProtocolBufferException {
            int i3 = this.f36676j;
            if (this.f36674h - i3 < 8) {
                m29446T(8);
                i3 = this.f36676j;
            }
            byte[] bArr = this.f36673g;
            this.f36676j = i3 + 8;
            return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
        }

        /* JADX INFO: renamed from: P */
        public int m29455P() {
            int i3;
            int i4 = this.f36676j;
            int i5 = this.f36674h;
            if (i5 != i4) {
                byte[] bArr = this.f36673g;
                int i6 = i4 + 1;
                byte b3 = bArr[i4];
                if (b3 >= 0) {
                    this.f36676j = i6;
                    return b3;
                }
                if (i5 - i6 >= 9) {
                    int i7 = i4 + 2;
                    int i8 = (bArr[i6] << 7) ^ b3;
                    if (i8 < 0) {
                        i3 = i8 ^ (-128);
                    } else {
                        int i9 = i4 + 3;
                        int i10 = (bArr[i7] << Ascii.f52490SO) ^ i8;
                        if (i10 >= 0) {
                            i3 = i10 ^ 16256;
                        } else {
                            int i11 = i4 + 4;
                            int i12 = i10 ^ (bArr[i9] << Ascii.NAK);
                            if (i12 < 0) {
                                i3 = (-2080896) ^ i12;
                            } else {
                                i9 = i4 + 5;
                                byte b4 = bArr[i11];
                                int i13 = (i12 ^ (b4 << Ascii.f52483FS)) ^ 266354560;
                                if (b4 < 0) {
                                    i11 = i4 + 6;
                                    if (bArr[i9] < 0) {
                                        i9 = i4 + 7;
                                        if (bArr[i11] < 0) {
                                            i11 = i4 + 8;
                                            if (bArr[i9] < 0) {
                                                i9 = i4 + 9;
                                                if (bArr[i11] < 0) {
                                                    int i14 = i4 + 10;
                                                    if (bArr[i9] >= 0) {
                                                        i7 = i14;
                                                        i3 = i13;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i3 = i13;
                                }
                                i3 = i13;
                            }
                            i7 = i11;
                        }
                        i7 = i9;
                    }
                    this.f36676j = i7;
                    return i3;
                }
            }
            return (int) m29457R();
        }

        /* JADX INFO: renamed from: Q */
        public long m29456Q() {
            long j3;
            long j4;
            long j5;
            int i3 = this.f36676j;
            int i4 = this.f36674h;
            if (i4 != i3) {
                byte[] bArr = this.f36673g;
                int i5 = i3 + 1;
                byte b3 = bArr[i3];
                if (b3 >= 0) {
                    this.f36676j = i5;
                    return b3;
                }
                if (i4 - i5 >= 9) {
                    int i6 = i3 + 2;
                    int i7 = (bArr[i5] << 7) ^ b3;
                    if (i7 < 0) {
                        j3 = i7 ^ (-128);
                    } else {
                        int i8 = i3 + 3;
                        int i9 = (bArr[i6] << Ascii.f52490SO) ^ i7;
                        if (i9 >= 0) {
                            j3 = i9 ^ 16256;
                            i6 = i8;
                        } else {
                            int i10 = i3 + 4;
                            int i11 = i9 ^ (bArr[i8] << Ascii.NAK);
                            if (i11 < 0) {
                                long j6 = (-2080896) ^ i11;
                                i6 = i10;
                                j3 = j6;
                            } else {
                                long j7 = i11;
                                i6 = i3 + 5;
                                long j8 = j7 ^ (((long) bArr[i10]) << 28);
                                if (j8 >= 0) {
                                    j5 = 266354560;
                                } else {
                                    int i12 = i3 + 6;
                                    long j9 = j8 ^ (((long) bArr[i6]) << 35);
                                    if (j9 < 0) {
                                        j4 = -34093383808L;
                                    } else {
                                        i6 = i3 + 7;
                                        j8 = j9 ^ (((long) bArr[i12]) << 42);
                                        if (j8 >= 0) {
                                            j5 = 4363953127296L;
                                        } else {
                                            i12 = i3 + 8;
                                            j9 = j8 ^ (((long) bArr[i6]) << 49);
                                            if (j9 < 0) {
                                                j4 = -558586000294016L;
                                            } else {
                                                i6 = i3 + 9;
                                                long j10 = (j9 ^ (((long) bArr[i12]) << 56)) ^ 71499008037633920L;
                                                if (j10 < 0) {
                                                    int i13 = i3 + 10;
                                                    if (bArr[i6] >= 0) {
                                                        i6 = i13;
                                                    }
                                                }
                                                j3 = j10;
                                            }
                                        }
                                    }
                                    j3 = j9 ^ j4;
                                    i6 = i12;
                                }
                                j3 = j8 ^ j5;
                            }
                        }
                    }
                    this.f36676j = i6;
                    return j3;
                }
            }
            return m29457R();
        }

        /* JADX INFO: renamed from: R */
        long m29457R() throws InvalidProtocolBufferException {
            long j3 = 0;
            for (int i3 = 0; i3 < 64; i3 += 7) {
                byte bM29452J = m29452J();
                j3 |= ((long) (bM29452J & Ascii.DEL)) << i3;
                if ((bM29452J & 128) == 0) {
                    return j3;
                }
            }
            throw InvalidProtocolBufferException.m29766e();
        }

        /* JADX INFO: renamed from: U */
        public void m29458U() throws InvalidProtocolBufferException {
            int iMo29388C;
            do {
                iMo29388C = mo29388C();
                if (iMo29388C == 0) {
                    return;
                }
            } while (mo29391F(iMo29388C));
        }

        /* JADX INFO: renamed from: V */
        public void m29459V(int i3) throws InvalidProtocolBufferException {
            int i4 = this.f36674h;
            int i5 = this.f36676j;
            if (i3 > i4 - i5 || i3 < 0) {
                m29447W(i3);
            } else {
                this.f36676j = i5 + i3;
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: a */
        public void mo29392a(int i3) throws InvalidProtocolBufferException {
            if (this.f36677k != i3) {
                throw InvalidProtocolBufferException.m29762a();
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: d */
        public int mo29393d() {
            return this.f36678l + this.f36676j;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: e */
        public boolean mo29394e() {
            return this.f36676j == this.f36674h && !m29451a0(1);
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: l */
        public void mo29395l(int i3) {
            this.f36679m = i3;
            m29445S();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: m */
        public int mo29396m(int i3) throws InvalidProtocolBufferException {
            if (i3 < 0) {
                throw InvalidProtocolBufferException.m29767f();
            }
            int i4 = i3 + this.f36678l + this.f36676j;
            int i5 = this.f36679m;
            if (i4 > i5) {
                throw InvalidProtocolBufferException.m29771m();
            }
            this.f36679m = i4;
            m29445S();
            return i5;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: n */
        public boolean mo29397n() {
            return m29456Q() != 0;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: o */
        public ByteString mo29398o() {
            int iM29455P = m29455P();
            int i3 = this.f36674h;
            int i4 = this.f36676j;
            if (iM29455P > i3 - i4 || iM29455P <= 0) {
                return iM29455P == 0 ? ByteString.f36625c : m29441I(iM29455P);
            }
            ByteString byteStringM29346j = ByteString.m29346j(this.f36673g, i4, iM29455P);
            this.f36676j += iM29455P;
            return byteStringM29346j;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: p */
        public double mo29399p() {
            return Double.longBitsToDouble(m29454O());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: q */
        public int mo29400q() {
            return m29455P();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: r */
        public int mo29401r() {
            return m29453N();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: s */
        public long mo29402s() {
            return m29454O();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: t */
        public float mo29403t() {
            return Float.intBitsToFloat(m29453N());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: u */
        public int mo29404u() {
            return m29455P();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: v */
        public long mo29405v() {
            return m29456Q();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: w */
        public int mo29406w() {
            return m29453N();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: x */
        public long mo29407x() {
            return m29454O();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: y */
        public int mo29408y() {
            return CodedInputStream.m29378b(m29455P());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: z */
        public long mo29409z() {
            return CodedInputStream.m29379c(m29456Q());
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class UnsafeDirectNioDecoder extends CodedInputStream {

        /* JADX INFO: renamed from: f */
        private final ByteBuffer f36684f;

        /* JADX INFO: renamed from: g */
        private final boolean f36685g;

        /* JADX INFO: renamed from: h */
        private final long f36686h;

        /* JADX INFO: renamed from: i */
        private long f36687i;

        /* JADX INFO: renamed from: j */
        private long f36688j;

        /* JADX INFO: renamed from: k */
        private long f36689k;

        /* JADX INFO: renamed from: l */
        private int f36690l;

        /* JADX INFO: renamed from: m */
        private int f36691m;

        /* JADX INFO: renamed from: n */
        private boolean f36692n;

        /* JADX INFO: renamed from: o */
        private int f36693o;

        private UnsafeDirectNioDecoder(ByteBuffer byteBuffer, boolean z2) {
            super();
            this.f36693o = Integer.MAX_VALUE;
            this.f36684f = byteBuffer;
            long jM30153i = UnsafeUtil.m30153i(byteBuffer);
            this.f36686h = jM30153i;
            this.f36687i = ((long) byteBuffer.limit()) + jM30153i;
            long jPosition = jM30153i + ((long) byteBuffer.position());
            this.f36688j = jPosition;
            this.f36689k = jPosition;
            this.f36685g = z2;
        }

        /* JADX INFO: renamed from: G */
        private int m29460G(long j3) {
            return (int) (j3 - this.f36686h);
        }

        /* JADX INFO: renamed from: H */
        static boolean m29461H() {
            return UnsafeUtil.m30129I();
        }

        /* JADX INFO: renamed from: O */
        private void m29462O() {
            long j3 = this.f36687i + ((long) this.f36690l);
            this.f36687i = j3;
            int i3 = (int) (j3 - this.f36689k);
            int i4 = this.f36693o;
            if (i3 <= i4) {
                this.f36690l = 0;
                return;
            }
            int i5 = i3 - i4;
            this.f36690l = i5;
            this.f36687i = j3 - ((long) i5);
        }

        /* JADX INFO: renamed from: P */
        private int m29463P() {
            return (int) (this.f36687i - this.f36688j);
        }

        /* JADX INFO: renamed from: S */
        private void m29464S() throws InvalidProtocolBufferException {
            if (m29463P() >= 10) {
                m29465T();
            } else {
                m29466U();
            }
        }

        /* JADX INFO: renamed from: T */
        private void m29465T() throws InvalidProtocolBufferException {
            for (int i3 = 0; i3 < 10; i3++) {
                long j3 = this.f36688j;
                this.f36688j = 1 + j3;
                if (UnsafeUtil.m30166v(j3) >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m29766e();
        }

        /* JADX INFO: renamed from: U */
        private void m29466U() throws InvalidProtocolBufferException {
            for (int i3 = 0; i3 < 10; i3++) {
                if (m29468I() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.m29766e();
        }

        /* JADX INFO: renamed from: V */
        private ByteBuffer m29467V(long j3, long j4) {
            int iPosition = this.f36684f.position();
            int iLimit = this.f36684f.limit();
            try {
                try {
                    this.f36684f.position(m29460G(j3));
                    this.f36684f.limit(m29460G(j4));
                    ByteBuffer byteBufferSlice = this.f36684f.slice();
                    this.f36684f.position(iPosition);
                    this.f36684f.limit(iLimit);
                    return byteBufferSlice;
                } catch (IllegalArgumentException unused) {
                    throw InvalidProtocolBufferException.m29771m();
                }
            } catch (Throwable th) {
                this.f36684f.position(iPosition);
                this.f36684f.limit(iLimit);
                throw th;
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: A */
        public String mo29386A() throws InvalidProtocolBufferException {
            int iM29471L = m29471L();
            if (iM29471L <= 0 || iM29471L > m29463P()) {
                if (iM29471L == 0) {
                    return "";
                }
                if (iM29471L < 0) {
                    throw InvalidProtocolBufferException.m29767f();
                }
                throw InvalidProtocolBufferException.m29771m();
            }
            byte[] bArr = new byte[iM29471L];
            long j3 = iM29471L;
            UnsafeUtil.m30158n(this.f36688j, bArr, 0L, j3);
            String str = new String(bArr, Internal.f36896a);
            this.f36688j += j3;
            return str;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: B */
        public String mo29387B() throws InvalidProtocolBufferException {
            int iM29471L = m29471L();
            if (iM29471L > 0 && iM29471L <= m29463P()) {
                String strM30200g = Utf8.m30200g(this.f36684f, m29460G(this.f36688j), iM29471L);
                this.f36688j += (long) iM29471L;
                return strM30200g;
            }
            if (iM29471L == 0) {
                return "";
            }
            if (iM29471L <= 0) {
                throw InvalidProtocolBufferException.m29767f();
            }
            throw InvalidProtocolBufferException.m29771m();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: C */
        public int mo29388C() throws InvalidProtocolBufferException {
            if (mo29394e()) {
                this.f36691m = 0;
                return 0;
            }
            int iM29471L = m29471L();
            this.f36691m = iM29471L;
            if (WireFormat.m30261a(iM29471L) != 0) {
                return this.f36691m;
            }
            throw InvalidProtocolBufferException.m29763b();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: D */
        public int mo29389D() {
            return m29471L();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: E */
        public long mo29390E() {
            return m29472M();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: F */
        public boolean mo29391F(int i3) throws InvalidProtocolBufferException {
            int iM30262b = WireFormat.m30262b(i3);
            if (iM30262b == 0) {
                m29464S();
                return true;
            }
            if (iM30262b == 1) {
                m29475R(8);
                return true;
            }
            if (iM30262b == 2) {
                m29475R(m29471L());
                return true;
            }
            if (iM30262b == 3) {
                m29474Q();
                mo29392a(WireFormat.m30263c(WireFormat.m30261a(i3), 4));
                return true;
            }
            if (iM30262b == 4) {
                return false;
            }
            if (iM30262b != 5) {
                throw InvalidProtocolBufferException.m29765d();
            }
            m29475R(4);
            return true;
        }

        /* JADX INFO: renamed from: I */
        public byte m29468I() throws InvalidProtocolBufferException {
            long j3 = this.f36688j;
            if (j3 == this.f36687i) {
                throw InvalidProtocolBufferException.m29771m();
            }
            this.f36688j = 1 + j3;
            return UnsafeUtil.m30166v(j3);
        }

        /* JADX INFO: renamed from: J */
        public int m29469J() throws InvalidProtocolBufferException {
            long j3 = this.f36688j;
            if (this.f36687i - j3 < 4) {
                throw InvalidProtocolBufferException.m29771m();
            }
            this.f36688j = 4 + j3;
            return ((UnsafeUtil.m30166v(j3 + 3) & 255) << 24) | (UnsafeUtil.m30166v(j3) & 255) | ((UnsafeUtil.m30166v(1 + j3) & 255) << 8) | ((UnsafeUtil.m30166v(2 + j3) & 255) << 16);
        }

        /* JADX INFO: renamed from: K */
        public long m29470K() throws InvalidProtocolBufferException {
            long j3 = this.f36688j;
            if (this.f36687i - j3 < 8) {
                throw InvalidProtocolBufferException.m29771m();
            }
            this.f36688j = 8 + j3;
            return ((((long) UnsafeUtil.m30166v(j3 + 7)) & 255) << 56) | (((long) UnsafeUtil.m30166v(j3)) & 255) | ((((long) UnsafeUtil.m30166v(1 + j3)) & 255) << 8) | ((((long) UnsafeUtil.m30166v(2 + j3)) & 255) << 16) | ((((long) UnsafeUtil.m30166v(3 + j3)) & 255) << 24) | ((((long) UnsafeUtil.m30166v(4 + j3)) & 255) << 32) | ((((long) UnsafeUtil.m30166v(5 + j3)) & 255) << 40) | ((((long) UnsafeUtil.m30166v(6 + j3)) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        
            if (androidx.content.preferences.protobuf.UnsafeUtil.m30166v(r3) < 0) goto L34;
         */
        /* JADX INFO: renamed from: L */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int m29471L() {
            int i3;
            long j3 = this.f36688j;
            if (this.f36687i != j3) {
                long j4 = 1 + j3;
                byte bM30166v = UnsafeUtil.m30166v(j3);
                if (bM30166v >= 0) {
                    this.f36688j = j4;
                    return bM30166v;
                }
                if (this.f36687i - j4 >= 9) {
                    long j5 = 2 + j3;
                    int iM30166v = (UnsafeUtil.m30166v(j4) << 7) ^ bM30166v;
                    if (iM30166v < 0) {
                        i3 = iM30166v ^ (-128);
                    } else {
                        long j6 = 3 + j3;
                        int iM30166v2 = iM30166v ^ (UnsafeUtil.m30166v(j5) << Ascii.f52490SO);
                        if (iM30166v2 >= 0) {
                            i3 = iM30166v2 ^ 16256;
                        } else {
                            j5 = 4 + j3;
                            int iM30166v3 = iM30166v2 ^ (UnsafeUtil.m30166v(j6) << Ascii.NAK);
                            if (iM30166v3 < 0) {
                                i3 = (-2080896) ^ iM30166v3;
                            } else {
                                j6 = 5 + j3;
                                byte bM30166v2 = UnsafeUtil.m30166v(j5);
                                int i4 = (iM30166v3 ^ (bM30166v2 << Ascii.f52483FS)) ^ 266354560;
                                if (bM30166v2 < 0) {
                                    j5 = 6 + j3;
                                    if (UnsafeUtil.m30166v(j6) < 0) {
                                        j6 = 7 + j3;
                                        if (UnsafeUtil.m30166v(j5) < 0) {
                                            j5 = 8 + j3;
                                            if (UnsafeUtil.m30166v(j6) < 0) {
                                                j6 = j3 + 9;
                                                if (UnsafeUtil.m30166v(j5) < 0) {
                                                    j5 = 10 + j3;
                                                }
                                            }
                                        }
                                    }
                                    i3 = i4;
                                }
                                i3 = i4;
                            }
                        }
                        j5 = j6;
                    }
                    this.f36688j = j5;
                    return i3;
                }
            }
            return (int) m29473N();
        }

        /* JADX INFO: renamed from: M */
        public long m29472M() {
            long j3;
            long j4;
            long j5;
            int i3;
            long j6 = this.f36688j;
            if (this.f36687i != j6) {
                long j7 = 1 + j6;
                byte bM30166v = UnsafeUtil.m30166v(j6);
                if (bM30166v >= 0) {
                    this.f36688j = j7;
                    return bM30166v;
                }
                if (this.f36687i - j7 >= 9) {
                    long j8 = 2 + j6;
                    int iM30166v = (UnsafeUtil.m30166v(j7) << 7) ^ bM30166v;
                    if (iM30166v >= 0) {
                        long j9 = 3 + j6;
                        int iM30166v2 = iM30166v ^ (UnsafeUtil.m30166v(j8) << Ascii.f52490SO);
                        if (iM30166v2 >= 0) {
                            j3 = iM30166v2 ^ 16256;
                            j8 = j9;
                        } else {
                            j8 = 4 + j6;
                            int iM30166v3 = iM30166v2 ^ (UnsafeUtil.m30166v(j9) << Ascii.NAK);
                            if (iM30166v3 < 0) {
                                i3 = (-2080896) ^ iM30166v3;
                            } else {
                                long j10 = 5 + j6;
                                long jM30166v = ((long) iM30166v3) ^ (((long) UnsafeUtil.m30166v(j8)) << 28);
                                if (jM30166v >= 0) {
                                    j5 = 266354560;
                                } else {
                                    long j11 = 6 + j6;
                                    long jM30166v2 = jM30166v ^ (((long) UnsafeUtil.m30166v(j10)) << 35);
                                    if (jM30166v2 < 0) {
                                        j4 = -34093383808L;
                                    } else {
                                        j10 = 7 + j6;
                                        jM30166v = jM30166v2 ^ (((long) UnsafeUtil.m30166v(j11)) << 42);
                                        if (jM30166v >= 0) {
                                            j5 = 4363953127296L;
                                        } else {
                                            j11 = 8 + j6;
                                            jM30166v2 = jM30166v ^ (((long) UnsafeUtil.m30166v(j10)) << 49);
                                            if (jM30166v2 < 0) {
                                                j4 = -558586000294016L;
                                            } else {
                                                long j12 = j6 + 9;
                                                long jM30166v3 = (jM30166v2 ^ (((long) UnsafeUtil.m30166v(j11)) << 56)) ^ 71499008037633920L;
                                                if (jM30166v3 < 0) {
                                                    long j13 = j6 + 10;
                                                    if (UnsafeUtil.m30166v(j12) >= 0) {
                                                        j8 = j13;
                                                        j3 = jM30166v3;
                                                    }
                                                } else {
                                                    j3 = jM30166v3;
                                                    j8 = j12;
                                                }
                                            }
                                        }
                                    }
                                    j3 = j4 ^ jM30166v2;
                                    j8 = j11;
                                }
                                j3 = j5 ^ jM30166v;
                                j8 = j10;
                            }
                        }
                        this.f36688j = j8;
                        return j3;
                    }
                    i3 = iM30166v ^ (-128);
                    j3 = i3;
                    this.f36688j = j8;
                    return j3;
                }
            }
            return m29473N();
        }

        /* JADX INFO: renamed from: N */
        long m29473N() throws InvalidProtocolBufferException {
            long j3 = 0;
            for (int i3 = 0; i3 < 64; i3 += 7) {
                byte bM29468I = m29468I();
                j3 |= ((long) (bM29468I & Ascii.DEL)) << i3;
                if ((bM29468I & 128) == 0) {
                    return j3;
                }
            }
            throw InvalidProtocolBufferException.m29766e();
        }

        /* JADX INFO: renamed from: Q */
        public void m29474Q() throws InvalidProtocolBufferException {
            int iMo29388C;
            do {
                iMo29388C = mo29388C();
                if (iMo29388C == 0) {
                    return;
                }
            } while (mo29391F(iMo29388C));
        }

        /* JADX INFO: renamed from: R */
        public void m29475R(int i3) throws InvalidProtocolBufferException {
            if (i3 >= 0 && i3 <= m29463P()) {
                this.f36688j += (long) i3;
            } else {
                if (i3 >= 0) {
                    throw InvalidProtocolBufferException.m29771m();
                }
                throw InvalidProtocolBufferException.m29767f();
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: a */
        public void mo29392a(int i3) throws InvalidProtocolBufferException {
            if (this.f36691m != i3) {
                throw InvalidProtocolBufferException.m29762a();
            }
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: d */
        public int mo29393d() {
            return (int) (this.f36688j - this.f36689k);
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: e */
        public boolean mo29394e() {
            return this.f36688j == this.f36687i;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: l */
        public void mo29395l(int i3) {
            this.f36693o = i3;
            m29462O();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: m */
        public int mo29396m(int i3) throws InvalidProtocolBufferException {
            if (i3 < 0) {
                throw InvalidProtocolBufferException.m29767f();
            }
            int iMo29393d = i3 + mo29393d();
            int i4 = this.f36693o;
            if (iMo29393d > i4) {
                throw InvalidProtocolBufferException.m29771m();
            }
            this.f36693o = iMo29393d;
            m29462O();
            return i4;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: n */
        public boolean mo29397n() {
            return m29472M() != 0;
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: o */
        public ByteString mo29398o() throws InvalidProtocolBufferException {
            int iM29471L = m29471L();
            if (iM29471L <= 0 || iM29471L > m29463P()) {
                if (iM29471L == 0) {
                    return ByteString.f36625c;
                }
                if (iM29471L < 0) {
                    throw InvalidProtocolBufferException.m29767f();
                }
                throw InvalidProtocolBufferException.m29771m();
            }
            if (this.f36685g && this.f36692n) {
                long j3 = this.f36688j;
                long j4 = iM29471L;
                ByteBuffer byteBufferM29467V = m29467V(j3, j3 + j4);
                this.f36688j += j4;
                return ByteString.m29339H(byteBufferM29467V);
            }
            byte[] bArr = new byte[iM29471L];
            long j5 = iM29471L;
            UnsafeUtil.m30158n(this.f36688j, bArr, 0L, j5);
            this.f36688j += j5;
            return ByteString.m29340I(bArr);
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: p */
        public double mo29399p() {
            return Double.longBitsToDouble(m29470K());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: q */
        public int mo29400q() {
            return m29471L();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: r */
        public int mo29401r() {
            return m29469J();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: s */
        public long mo29402s() {
            return m29470K();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: t */
        public float mo29403t() {
            return Float.intBitsToFloat(m29469J());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: u */
        public int mo29404u() {
            return m29471L();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: v */
        public long mo29405v() {
            return m29472M();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: w */
        public int mo29406w() {
            return m29469J();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: x */
        public long mo29407x() {
            return m29470K();
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: y */
        public int mo29408y() {
            return CodedInputStream.m29378b(m29471L());
        }

        @Override // androidx.content.preferences.protobuf.CodedInputStream
        /* JADX INFO: renamed from: z */
        public long mo29409z() {
            return CodedInputStream.m29379c(m29472M());
        }
    }

    private CodedInputStream() {
        this.f36645b = 100;
        this.f36646c = Integer.MAX_VALUE;
        this.f36648e = false;
    }

    /* JADX INFO: renamed from: b */
    public static int m29378b(int i3) {
        return (-(i3 & 1)) ^ (i3 >>> 1);
    }

    /* JADX INFO: renamed from: c */
    public static long m29379c(long j3) {
        return (-(j3 & 1)) ^ (j3 >>> 1);
    }

    /* JADX INFO: renamed from: f */
    public static CodedInputStream m29380f(InputStream inputStream) {
        return m29381g(inputStream, 4096);
    }

    /* JADX INFO: renamed from: g */
    public static CodedInputStream m29381g(InputStream inputStream, int i3) {
        if (i3 > 0) {
            return inputStream == null ? m29383i(Internal.f36898c) : new StreamDecoder(inputStream, i3);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    /* JADX INFO: renamed from: h */
    static CodedInputStream m29382h(ByteBuffer byteBuffer, boolean z2) {
        if (byteBuffer.hasArray()) {
            return m29385k(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), z2);
        }
        if (byteBuffer.isDirect() && UnsafeDirectNioDecoder.m29461H()) {
            return new UnsafeDirectNioDecoder(byteBuffer, z2);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return m29385k(bArr, 0, iRemaining, true);
    }

    /* JADX INFO: renamed from: i */
    public static CodedInputStream m29383i(byte[] bArr) {
        return m29384j(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: j */
    public static CodedInputStream m29384j(byte[] bArr, int i3, int i4) {
        return m29385k(bArr, i3, i4, false);
    }

    /* JADX INFO: renamed from: k */
    static CodedInputStream m29385k(byte[] bArr, int i3, int i4, boolean z2) {
        ArrayDecoder arrayDecoder = new ArrayDecoder(bArr, i3, i4, z2);
        try {
            arrayDecoder.mo29396m(i4);
            return arrayDecoder;
        } catch (InvalidProtocolBufferException e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    /* JADX INFO: renamed from: A */
    public abstract String mo29386A();

    /* JADX INFO: renamed from: B */
    public abstract String mo29387B();

    /* JADX INFO: renamed from: C */
    public abstract int mo29388C();

    /* JADX INFO: renamed from: D */
    public abstract int mo29389D();

    /* JADX INFO: renamed from: E */
    public abstract long mo29390E();

    /* JADX INFO: renamed from: F */
    public abstract boolean mo29391F(int i3);

    /* JADX INFO: renamed from: a */
    public abstract void mo29392a(int i3);

    /* JADX INFO: renamed from: d */
    public abstract int mo29393d();

    /* JADX INFO: renamed from: e */
    public abstract boolean mo29394e();

    /* JADX INFO: renamed from: l */
    public abstract void mo29395l(int i3);

    /* JADX INFO: renamed from: m */
    public abstract int mo29396m(int i3);

    /* JADX INFO: renamed from: n */
    public abstract boolean mo29397n();

    /* JADX INFO: renamed from: o */
    public abstract ByteString mo29398o();

    /* JADX INFO: renamed from: p */
    public abstract double mo29399p();

    /* JADX INFO: renamed from: q */
    public abstract int mo29400q();

    /* JADX INFO: renamed from: r */
    public abstract int mo29401r();

    /* JADX INFO: renamed from: s */
    public abstract long mo29402s();

    /* JADX INFO: renamed from: t */
    public abstract float mo29403t();

    /* JADX INFO: renamed from: u */
    public abstract int mo29404u();

    /* JADX INFO: renamed from: v */
    public abstract long mo29405v();

    /* JADX INFO: renamed from: w */
    public abstract int mo29406w();

    /* JADX INFO: renamed from: x */
    public abstract long mo29407x();

    /* JADX INFO: renamed from: y */
    public abstract int mo29408y();

    /* JADX INFO: renamed from: z */
    public abstract long mo29409z();
}
