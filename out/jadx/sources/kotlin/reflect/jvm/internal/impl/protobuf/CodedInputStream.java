package kotlin.reflect.jvm.internal.impl.protobuf;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes13.dex */
public final class CodedInputStream {

    /* JADX INFO: renamed from: a */
    private final byte[] f178893a;

    /* JADX INFO: renamed from: b */
    private final boolean f178894b;

    /* JADX INFO: renamed from: c */
    private int f178895c;

    /* JADX INFO: renamed from: d */
    private int f178896d;

    /* JADX INFO: renamed from: e */
    private int f178897e;

    /* JADX INFO: renamed from: f */
    private final InputStream f178898f;

    /* JADX INFO: renamed from: g */
    private int f178899g;

    /* JADX INFO: renamed from: h */
    private boolean f178900h;

    /* JADX INFO: renamed from: i */
    private int f178901i;

    /* JADX INFO: renamed from: j */
    private int f178902j;

    /* JADX INFO: renamed from: k */
    private int f178903k;

    /* JADX INFO: renamed from: l */
    private int f178904l;

    /* JADX INFO: renamed from: m */
    private int f178905m;

    /* JADX INFO: renamed from: n */
    private RefillCallback f178906n;

    /* JADX INFO: loaded from: classes2.dex */
    private interface RefillCallback {
        void onRefill();
    }

    private CodedInputStream(InputStream inputStream) {
        this.f178900h = false;
        this.f178902j = Integer.MAX_VALUE;
        this.f178904l = 64;
        this.f178905m = 67108864;
        this.f178906n = null;
        this.f178893a = new byte[4096];
        this.f178895c = 0;
        this.f178897e = 0;
        this.f178901i = 0;
        this.f178898f = inputStream;
        this.f178894b = false;
    }

    private CodedInputStream(LiteralByteString literalByteString) {
        this.f178900h = false;
        this.f178902j = Integer.MAX_VALUE;
        this.f178904l = 64;
        this.f178905m = 67108864;
        this.f178906n = null;
        this.f178893a = literalByteString.f178954c;
        int iMo155730D = literalByteString.mo155730D();
        this.f178897e = iMo155730D;
        this.f178895c = iMo155730D + literalByteString.size();
        this.f178901i = -this.f178897e;
        this.f178898f = null;
        this.f178894b = true;
    }

    /* JADX INFO: renamed from: B */
    public static int m155759B(int i3, InputStream inputStream) throws IOException {
        if ((i3 & 128) == 0) {
            return i3;
        }
        int i4 = i3 & 127;
        int i5 = 7;
        while (i5 < 32) {
            int i6 = inputStream.read();
            if (i6 == -1) {
                throw InvalidProtocolBufferException.m155956m();
            }
            i4 |= (i6 & 127) << i5;
            if ((i6 & 128) == 0) {
                return i4;
            }
            i5 += 7;
        }
        while (i5 < 64) {
            int i7 = inputStream.read();
            if (i7 == -1) {
                throw InvalidProtocolBufferException.m155956m();
            }
            if ((i7 & 128) == 0) {
                return i4;
            }
            i5 += 7;
        }
        throw InvalidProtocolBufferException.m155952f();
    }

    /* JADX INFO: renamed from: N */
    private void m155760N() {
        int i3 = this.f178895c + this.f178896d;
        this.f178895c = i3;
        int i4 = this.f178901i + i3;
        int i5 = this.f178902j;
        if (i4 <= i5) {
            this.f178896d = 0;
            return;
        }
        int i6 = i4 - i5;
        this.f178896d = i6;
        this.f178895c = i3 - i6;
    }

    /* JADX INFO: renamed from: O */
    private void m155761O(int i3) throws InvalidProtocolBufferException {
        if (!m155763T(i3)) {
            throw InvalidProtocolBufferException.m155956m();
        }
    }

    /* JADX INFO: renamed from: S */
    private void m155762S(int i3) throws InvalidProtocolBufferException {
        if (i3 < 0) {
            throw InvalidProtocolBufferException.m155953g();
        }
        int i4 = this.f178901i;
        int i5 = this.f178897e;
        int i6 = i4 + i5 + i3;
        int i7 = this.f178902j;
        if (i6 > i7) {
            m155784R((i7 - i4) - i5);
            throw InvalidProtocolBufferException.m155956m();
        }
        int i8 = this.f178895c;
        int i9 = i8 - i5;
        this.f178897e = i8;
        m155761O(1);
        while (true) {
            int i10 = i3 - i9;
            int i11 = this.f178895c;
            if (i10 <= i11) {
                this.f178897e = i10;
                return;
            } else {
                i9 += i11;
                this.f178897e = i11;
                m155761O(1);
            }
        }
    }

    /* JADX INFO: renamed from: T */
    private boolean m155763T(int i3) throws IOException {
        int i4 = this.f178897e;
        if (i4 + i3 <= this.f178895c) {
            StringBuilder sb = new StringBuilder(77);
            sb.append("refillBuffer() called when ");
            sb.append(i3);
            sb.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb.toString());
        }
        if (this.f178901i + i4 + i3 > this.f178902j) {
            return false;
        }
        RefillCallback refillCallback = this.f178906n;
        if (refillCallback != null) {
            refillCallback.onRefill();
        }
        if (this.f178898f != null) {
            int i5 = this.f178897e;
            if (i5 > 0) {
                int i6 = this.f178895c;
                if (i6 > i5) {
                    byte[] bArr = this.f178893a;
                    System.arraycopy(bArr, i5, bArr, 0, i6 - i5);
                }
                this.f178901i += i5;
                this.f178895c -= i5;
                this.f178897e = 0;
            }
            InputStream inputStream = this.f178898f;
            byte[] bArr2 = this.f178893a;
            int i7 = this.f178895c;
            int i8 = inputStream.read(bArr2, i7, bArr2.length - i7);
            if (i8 == 0 || i8 < -1 || i8 > this.f178893a.length) {
                StringBuilder sb2 = new StringBuilder(102);
                sb2.append("InputStream#read(byte[]) returned invalid result: ");
                sb2.append(i8);
                sb2.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb2.toString());
            }
            if (i8 > 0) {
                this.f178895c += i8;
                if ((this.f178901i + i3) - this.f178905m > 0) {
                    throw InvalidProtocolBufferException.m155955k();
                }
                m155760N();
                if (this.f178895c >= i3) {
                    return true;
                }
                return m155763T(i3);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static int m155764b(int i3) {
        return (-(i3 & 1)) ^ (i3 >>> 1);
    }

    /* JADX INFO: renamed from: c */
    public static long m155765c(long j3) {
        return (-(j3 & 1)) ^ (j3 >>> 1);
    }

    /* JADX INFO: renamed from: d */
    private void m155766d(int i3) throws InvalidProtocolBufferException {
        if (this.f178895c - this.f178897e < i3) {
            m155761O(i3);
        }
    }

    /* JADX INFO: renamed from: g */
    public static CodedInputStream m155767g(InputStream inputStream) {
        return new CodedInputStream(inputStream);
    }

    /* JADX INFO: renamed from: h */
    static CodedInputStream m155768h(LiteralByteString literalByteString) {
        CodedInputStream codedInputStream = new CodedInputStream(literalByteString);
        try {
            codedInputStream.m155789j(literalByteString.size());
            return codedInputStream;
        } catch (InvalidProtocolBufferException e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    /* JADX INFO: renamed from: x */
    private byte[] m155769x(int i3) throws InvalidProtocolBufferException {
        if (i3 <= 0) {
            if (i3 == 0) {
                return Internal.f178942a;
            }
            throw InvalidProtocolBufferException.m155953g();
        }
        int i4 = this.f178901i;
        int i5 = this.f178897e;
        int i6 = i4 + i5 + i3;
        int i7 = this.f178902j;
        if (i6 > i7) {
            m155784R((i7 - i4) - i5);
            throw InvalidProtocolBufferException.m155956m();
        }
        if (i3 < 4096) {
            byte[] bArr = new byte[i3];
            int i8 = this.f178895c - i5;
            System.arraycopy(this.f178893a, i5, bArr, 0, i8);
            this.f178897e = this.f178895c;
            int i9 = i3 - i8;
            m155766d(i9);
            System.arraycopy(this.f178893a, 0, bArr, i8, i9);
            this.f178897e = i9;
            return bArr;
        }
        int i10 = this.f178895c;
        this.f178901i = i4 + i10;
        this.f178897e = 0;
        this.f178895c = 0;
        int length = i10 - i5;
        int i11 = i3 - length;
        ArrayList<byte[]> arrayList = new ArrayList();
        while (i11 > 0) {
            int iMin = Math.min(i11, 4096);
            byte[] bArr2 = new byte[iMin];
            int i12 = 0;
            while (i12 < iMin) {
                InputStream inputStream = this.f178898f;
                int i13 = inputStream == null ? -1 : inputStream.read(bArr2, i12, iMin - i12);
                if (i13 == -1) {
                    throw InvalidProtocolBufferException.m155956m();
                }
                this.f178901i += i13;
                i12 += i13;
            }
            i11 -= iMin;
            arrayList.add(bArr2);
        }
        byte[] bArr3 = new byte[i3];
        System.arraycopy(this.f178893a, i5, bArr3, 0, length);
        for (byte[] bArr4 : arrayList) {
            System.arraycopy(bArr4, 0, bArr3, length, bArr4.length);
            length += bArr4.length;
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: A */
    public int m155770A() {
        int i3;
        int i4 = this.f178897e;
        int i5 = this.f178895c;
        if (i5 != i4) {
            byte[] bArr = this.f178893a;
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            if (b3 >= 0) {
                this.f178897e = i6;
                return b3;
            }
            if (i5 - i6 >= 9) {
                int i7 = i4 + 2;
                int i8 = (bArr[i6] << 7) ^ b3;
                long j3 = i8;
                if (j3 < 0) {
                    i3 = (int) ((-128) ^ j3);
                } else {
                    int i9 = i4 + 3;
                    int i10 = (bArr[i7] << Ascii.f52490SO) ^ i8;
                    long j4 = i10;
                    if (j4 >= 0) {
                        i3 = (int) (16256 ^ j4);
                    } else {
                        int i11 = i4 + 4;
                        int i12 = i10 ^ (bArr[i9] << Ascii.NAK);
                        long j5 = i12;
                        if (j5 < 0) {
                            i3 = (int) ((-2080896) ^ j5);
                        } else {
                            i9 = i4 + 5;
                            byte b4 = bArr[i11];
                            int i13 = (int) (((long) (i12 ^ (b4 << Ascii.f52483FS))) ^ 266354560);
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
                this.f178897e = i7;
                return i3;
            }
        }
        return (int) m155772D();
    }

    /* JADX INFO: renamed from: C */
    public long m155771C() {
        long j3;
        long j4;
        long j5;
        int i3 = this.f178897e;
        int i4 = this.f178895c;
        if (i4 != i3) {
            byte[] bArr = this.f178893a;
            int i5 = i3 + 1;
            byte b3 = bArr[i3];
            if (b3 >= 0) {
                this.f178897e = i5;
                return b3;
            }
            if (i4 - i5 >= 9) {
                int i6 = i3 + 2;
                long j6 = (bArr[i5] << 7) ^ b3;
                if (j6 >= 0) {
                    int i7 = i3 + 3;
                    long j7 = j6 ^ ((long) (bArr[i6] << Ascii.f52490SO));
                    if (j7 >= 0) {
                        j5 = 16256;
                    } else {
                        i6 = i3 + 4;
                        j6 = j7 ^ ((long) (bArr[i7] << Ascii.NAK));
                        if (j6 < 0) {
                            j4 = -2080896;
                        } else {
                            i7 = i3 + 5;
                            j7 = j6 ^ (((long) bArr[i6]) << 28);
                            if (j7 >= 0) {
                                j5 = 266354560;
                            } else {
                                i6 = i3 + 6;
                                j6 = j7 ^ (((long) bArr[i7]) << 35);
                                if (j6 >= 0) {
                                    i7 = i3 + 7;
                                    j7 = j6 ^ (((long) bArr[i6]) << 42);
                                    if (j7 >= 0) {
                                        j5 = 4363953127296L;
                                    } else {
                                        i6 = i3 + 8;
                                        j6 = j7 ^ (((long) bArr[i7]) << 49);
                                        if (j6 < 0) {
                                            j4 = -558586000294016L;
                                        } else {
                                            i7 = i3 + 9;
                                            long j8 = (j6 ^ (((long) bArr[i6]) << 56)) ^ 71499008037633920L;
                                            if (j8 < 0) {
                                                i6 = i3 + 10;
                                                if (bArr[i7] >= 0) {
                                                    j3 = j8;
                                                }
                                            } else {
                                                j3 = j8;
                                                i6 = i7;
                                            }
                                        }
                                    }
                                    this.f178897e = i6;
                                    return j3;
                                }
                                j4 = -34093383808L;
                            }
                        }
                    }
                    j3 = j7 ^ j5;
                    i6 = i7;
                    this.f178897e = i6;
                    return j3;
                }
                j4 = -128;
                j3 = j6 ^ j4;
                this.f178897e = i6;
                return j3;
            }
        }
        return m155772D();
    }

    /* JADX INFO: renamed from: D */
    long m155772D() throws InvalidProtocolBufferException {
        long j3 = 0;
        for (int i3 = 0; i3 < 64; i3 += 7) {
            byte bM155802w = m155802w();
            j3 |= ((long) (bM155802w & Ascii.DEL)) << i3;
            if ((bM155802w & 128) == 0) {
                return j3;
            }
        }
        throw InvalidProtocolBufferException.m155952f();
    }

    /* JADX INFO: renamed from: E */
    public int m155773E() {
        return m155803y();
    }

    /* JADX INFO: renamed from: F */
    public long m155774F() {
        return m155804z();
    }

    /* JADX INFO: renamed from: G */
    public int m155775G() {
        return m155764b(m155770A());
    }

    /* JADX INFO: renamed from: H */
    public long m155776H() {
        return m155765c(m155771C());
    }

    /* JADX INFO: renamed from: I */
    public String m155777I() {
        int iM155770A = m155770A();
        int i3 = this.f178895c;
        int i4 = this.f178897e;
        if (iM155770A > i3 - i4 || iM155770A <= 0) {
            return iM155770A == 0 ? "" : new String(m155769x(iM155770A), C16907C.UTF8_NAME);
        }
        String str = new String(this.f178893a, i4, iM155770A, C16907C.UTF8_NAME);
        this.f178897e += iM155770A;
        return str;
    }

    /* JADX INFO: renamed from: J */
    public String m155778J() throws InvalidProtocolBufferException {
        byte[] bArrM155769x;
        int iM155770A = m155770A();
        int i3 = this.f178897e;
        if (iM155770A <= this.f178895c - i3 && iM155770A > 0) {
            bArrM155769x = this.f178893a;
            this.f178897e = i3 + iM155770A;
        } else {
            if (iM155770A == 0) {
                return "";
            }
            bArrM155769x = m155769x(iM155770A);
            i3 = 0;
        }
        if (Utf8.m156030f(bArrM155769x, i3, i3 + iM155770A)) {
            return new String(bArrM155769x, i3, iM155770A, C16907C.UTF8_NAME);
        }
        throw InvalidProtocolBufferException.m155950d();
    }

    /* JADX INFO: renamed from: K */
    public int m155779K() throws InvalidProtocolBufferException {
        if (m155787f()) {
            this.f178899g = 0;
            return 0;
        }
        int iM155770A = m155770A();
        this.f178899g = iM155770A;
        if (WireFormat.m156034a(iM155770A) != 0) {
            return this.f178899g;
        }
        throw InvalidProtocolBufferException.m155949c();
    }

    /* JADX INFO: renamed from: L */
    public int m155780L() {
        return m155770A();
    }

    /* JADX INFO: renamed from: M */
    public long m155781M() {
        return m155771C();
    }

    /* JADX INFO: renamed from: P */
    public boolean m155782P(int i3, CodedOutputStream codedOutputStream) throws InvalidProtocolBufferException {
        int iM156035b = WireFormat.m156035b(i3);
        if (iM156035b == 0) {
            long jM155799t = m155799t();
            codedOutputStream.m155871o0(i3);
            codedOutputStream.m155882z0(jM155799t);
            return true;
        }
        if (iM156035b == 1) {
            long jM155804z = m155804z();
            codedOutputStream.m155871o0(i3);
            codedOutputStream.m155852V(jM155804z);
            return true;
        }
        if (iM156035b == 2) {
            ByteString byteStringM155791l = m155791l();
            codedOutputStream.m155871o0(i3);
            codedOutputStream.m155846P(byteStringM155791l);
            return true;
        }
        if (iM156035b == 3) {
            codedOutputStream.m155871o0(i3);
            m155783Q(codedOutputStream);
            int iM156036c = WireFormat.m156036c(WireFormat.m156034a(i3), 4);
            m155785a(iM156036c);
            codedOutputStream.m155871o0(iM156036c);
            return true;
        }
        if (iM156035b == 4) {
            return false;
        }
        if (iM156035b != 5) {
            throw InvalidProtocolBufferException.m155951e();
        }
        int iM155803y = m155803y();
        codedOutputStream.m155871o0(i3);
        codedOutputStream.m155851U(iM155803y);
        return true;
    }

    /* JADX INFO: renamed from: Q */
    public void m155783Q(CodedOutputStream codedOutputStream) throws InvalidProtocolBufferException {
        int iM155779K;
        do {
            iM155779K = m155779K();
            if (iM155779K == 0) {
                return;
            }
        } while (m155782P(iM155779K, codedOutputStream));
    }

    /* JADX INFO: renamed from: R */
    public void m155784R(int i3) throws InvalidProtocolBufferException {
        int i4 = this.f178895c;
        int i5 = this.f178897e;
        if (i3 > i4 - i5 || i3 < 0) {
            m155762S(i3);
        } else {
            this.f178897e = i5 + i3;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m155785a(int i3) throws InvalidProtocolBufferException {
        if (this.f178899g != i3) {
            throw InvalidProtocolBufferException.m155948b();
        }
    }

    /* JADX INFO: renamed from: e */
    public int m155786e() {
        int i3 = this.f178902j;
        if (i3 == Integer.MAX_VALUE) {
            return -1;
        }
        return i3 - (this.f178901i + this.f178897e);
    }

    /* JADX INFO: renamed from: f */
    public boolean m155787f() {
        return this.f178897e == this.f178895c && !m155763T(1);
    }

    /* JADX INFO: renamed from: i */
    public void m155788i(int i3) {
        this.f178902j = i3;
        m155760N();
    }

    /* JADX INFO: renamed from: j */
    public int m155789j(int i3) throws InvalidProtocolBufferException {
        if (i3 < 0) {
            throw InvalidProtocolBufferException.m155953g();
        }
        int i4 = i3 + this.f178901i + this.f178897e;
        int i5 = this.f178902j;
        if (i4 > i5) {
            throw InvalidProtocolBufferException.m155956m();
        }
        this.f178902j = i4;
        m155760N();
        return i5;
    }

    /* JADX INFO: renamed from: k */
    public boolean m155790k() {
        return m155771C() != 0;
    }

    /* JADX INFO: renamed from: l */
    public ByteString m155791l() {
        int iM155770A = m155770A();
        int i3 = this.f178895c;
        int i4 = this.f178897e;
        if (iM155770A > i3 - i4 || iM155770A <= 0) {
            return iM155770A == 0 ? ByteString.f178886b : new LiteralByteString(m155769x(iM155770A));
        }
        ByteString boundedByteString = (this.f178894b && this.f178900h) ? new BoundedByteString(this.f178893a, this.f178897e, iM155770A) : ByteString.m155737f(this.f178893a, i4, iM155770A);
        this.f178897e += iM155770A;
        return boundedByteString;
    }

    /* JADX INFO: renamed from: m */
    public double m155792m() {
        return Double.longBitsToDouble(m155804z());
    }

    /* JADX INFO: renamed from: n */
    public int m155793n() {
        return m155770A();
    }

    /* JADX INFO: renamed from: o */
    public int m155794o() {
        return m155803y();
    }

    /* JADX INFO: renamed from: p */
    public long m155795p() {
        return m155804z();
    }

    /* JADX INFO: renamed from: q */
    public float m155796q() {
        return Float.intBitsToFloat(m155803y());
    }

    /* JADX INFO: renamed from: r */
    public void m155797r(int i3, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        int i4 = this.f178903k;
        if (i4 >= this.f178904l) {
            throw InvalidProtocolBufferException.m155954i();
        }
        this.f178903k = i4 + 1;
        builder.mo154317j(this, extensionRegistryLite);
        m155785a(WireFormat.m156036c(i3, 4));
        this.f178903k--;
    }

    /* JADX INFO: renamed from: s */
    public int m155798s() {
        return m155770A();
    }

    /* JADX INFO: renamed from: t */
    public long m155799t() {
        return m155771C();
    }

    /* JADX INFO: renamed from: u */
    public MessageLite m155800u(Parser parser, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        int iM155770A = m155770A();
        if (this.f178903k >= this.f178904l) {
            throw InvalidProtocolBufferException.m155954i();
        }
        int iM155789j = m155789j(iM155770A);
        this.f178903k++;
        MessageLite messageLite = (MessageLite) parser.mo154293d(this, extensionRegistryLite);
        m155785a(0);
        this.f178903k--;
        m155788i(iM155789j);
        return messageLite;
    }

    /* JADX INFO: renamed from: v */
    public void m155801v(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        int iM155770A = m155770A();
        if (this.f178903k >= this.f178904l) {
            throw InvalidProtocolBufferException.m155954i();
        }
        int iM155789j = m155789j(iM155770A);
        this.f178903k++;
        builder.mo154317j(this, extensionRegistryLite);
        m155785a(0);
        this.f178903k--;
        m155788i(iM155789j);
    }

    /* JADX INFO: renamed from: w */
    public byte m155802w() throws InvalidProtocolBufferException {
        if (this.f178897e == this.f178895c) {
            m155761O(1);
        }
        byte[] bArr = this.f178893a;
        int i3 = this.f178897e;
        this.f178897e = i3 + 1;
        return bArr[i3];
    }

    /* JADX INFO: renamed from: y */
    public int m155803y() throws InvalidProtocolBufferException {
        int i3 = this.f178897e;
        if (this.f178895c - i3 < 4) {
            m155761O(4);
            i3 = this.f178897e;
        }
        byte[] bArr = this.f178893a;
        this.f178897e = i3 + 4;
        return ((bArr[i3 + 3] & 255) << 24) | (bArr[i3] & 255) | ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3 + 2] & 255) << 16);
    }

    /* JADX INFO: renamed from: z */
    public long m155804z() throws InvalidProtocolBufferException {
        int i3 = this.f178897e;
        if (this.f178895c - i3 < 8) {
            m155761O(8);
            i3 = this.f178897e;
        }
        byte[] bArr = this.f178893a;
        this.f178897e = i3 + 8;
        return ((((long) bArr[i3 + 7]) & 255) << 56) | (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
    }
}
