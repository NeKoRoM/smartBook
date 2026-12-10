package kotlin.reflect.jvm.internal.impl.protobuf;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes2.dex */
public final class CodedOutputStream {

    /* JADX INFO: renamed from: a */
    private final byte[] f178907a;

    /* JADX INFO: renamed from: b */
    private final int f178908b;

    /* JADX INFO: renamed from: e */
    private final OutputStream f178911e;

    /* JADX INFO: renamed from: d */
    private int f178910d = 0;

    /* JADX INFO: renamed from: c */
    private int f178909c = 0;

    public static class OutOfSpaceException extends IOException {
        OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    private CodedOutputStream(OutputStream outputStream, byte[] bArr) {
        this.f178911e = outputStream;
        this.f178907a = bArr;
        this.f178908b = bArr.length;
    }

    /* JADX INFO: renamed from: A */
    public static int m155805A(int i3, long j3) {
        return m155808D(i3) + m155806B(j3);
    }

    /* JADX INFO: renamed from: B */
    public static int m155806B(long j3) {
        return m155837w(m155812H(j3));
    }

    /* JADX INFO: renamed from: C */
    public static int m155807C(String str) {
        try {
            byte[] bytes = str.getBytes(C16907C.UTF8_NAME);
            return m155836v(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException e3) {
            throw new RuntimeException("UTF-8 not supported.", e3);
        }
    }

    /* JADX INFO: renamed from: D */
    public static int m155808D(int i3) {
        return m155836v(WireFormat.m156036c(i3, 0));
    }

    /* JADX INFO: renamed from: E */
    public static int m155809E(int i3) {
        return m155836v(i3);
    }

    /* JADX INFO: renamed from: F */
    public static int m155810F(long j3) {
        return m155837w(j3);
    }

    /* JADX INFO: renamed from: G */
    public static int m155811G(int i3) {
        return (i3 >> 31) ^ (i3 << 1);
    }

    /* JADX INFO: renamed from: H */
    public static long m155812H(long j3) {
        return (j3 >> 63) ^ (j3 << 1);
    }

    /* JADX INFO: renamed from: J */
    public static CodedOutputStream m155813J(OutputStream outputStream, int i3) {
        return new CodedOutputStream(outputStream, new byte[i3]);
    }

    /* JADX INFO: renamed from: K */
    private void m155814K() throws IOException {
        OutputStream outputStream = this.f178911e;
        if (outputStream == null) {
            throw new OutOfSpaceException();
        }
        outputStream.write(this.f178907a, 0, this.f178909c);
        this.f178909c = 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m155815a(int i3, boolean z2) {
        return m155808D(i3) + m155816b(z2);
    }

    /* JADX INFO: renamed from: b */
    public static int m155816b(boolean z2) {
        return 1;
    }

    /* JADX INFO: renamed from: c */
    public static int m155817c(byte[] bArr) {
        return m155836v(bArr.length) + bArr.length;
    }

    /* JADX INFO: renamed from: d */
    public static int m155818d(int i3, ByteString byteString) {
        return m155808D(i3) + m155819e(byteString);
    }

    /* JADX INFO: renamed from: e */
    public static int m155819e(ByteString byteString) {
        return m155836v(byteString.size()) + byteString.size();
    }

    /* JADX INFO: renamed from: f */
    public static int m155820f(int i3, double d3) {
        return m155808D(i3) + m155821g(d3);
    }

    /* JADX INFO: renamed from: g */
    public static int m155821g(double d3) {
        return 8;
    }

    /* JADX INFO: renamed from: h */
    public static int m155822h(int i3, int i4) {
        return m155808D(i3) + m155823i(i4);
    }

    /* JADX INFO: renamed from: i */
    public static int m155823i(int i3) {
        return m155830p(i3);
    }

    /* JADX INFO: renamed from: j */
    public static int m155824j(int i3) {
        return 4;
    }

    /* JADX INFO: renamed from: k */
    public static int m155825k(long j3) {
        return 8;
    }

    /* JADX INFO: renamed from: l */
    public static int m155826l(int i3, float f3) {
        return m155808D(i3) + m155827m(f3);
    }

    /* JADX INFO: renamed from: m */
    public static int m155827m(float f3) {
        return 4;
    }

    /* JADX INFO: renamed from: n */
    public static int m155828n(MessageLite messageLite) {
        return messageLite.getSerializedSize();
    }

    /* JADX INFO: renamed from: o */
    public static int m155829o(int i3, int i4) {
        return m155808D(i3) + m155830p(i4);
    }

    /* JADX INFO: renamed from: p */
    public static int m155830p(int i3) {
        if (i3 >= 0) {
            return m155836v(i3);
        }
        return 10;
    }

    /* JADX INFO: renamed from: q */
    public static int m155831q(long j3) {
        return m155837w(j3);
    }

    /* JADX INFO: renamed from: r */
    public static int m155832r(LazyFieldLite lazyFieldLite) {
        int iM155962b = lazyFieldLite.m155962b();
        return m155836v(iM155962b) + iM155962b;
    }

    /* JADX INFO: renamed from: s */
    public static int m155833s(int i3, MessageLite messageLite) {
        return m155808D(i3) + m155834t(messageLite);
    }

    /* JADX INFO: renamed from: t */
    public static int m155834t(MessageLite messageLite) {
        int serializedSize = messageLite.getSerializedSize();
        return m155836v(serializedSize) + serializedSize;
    }

    /* JADX INFO: renamed from: u */
    static int m155835u(int i3) {
        if (i3 > 4096) {
            return 4096;
        }
        return i3;
    }

    /* JADX INFO: renamed from: v */
    public static int m155836v(int i3) {
        if ((i3 & (-128)) == 0) {
            return 1;
        }
        if ((i3 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i3) == 0) {
            return 3;
        }
        return (i3 & (-268435456)) == 0 ? 4 : 5;
    }

    /* JADX INFO: renamed from: w */
    public static int m155837w(long j3) {
        if (((-128) & j3) == 0) {
            return 1;
        }
        if (((-16384) & j3) == 0) {
            return 2;
        }
        if (((-2097152) & j3) == 0) {
            return 3;
        }
        if (((-268435456) & j3) == 0) {
            return 4;
        }
        if (((-34359738368L) & j3) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j3) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j3) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j3) == 0) {
            return 8;
        }
        return (j3 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    /* JADX INFO: renamed from: x */
    public static int m155838x(int i3) {
        return 4;
    }

    /* JADX INFO: renamed from: y */
    public static int m155839y(long j3) {
        return 8;
    }

    /* JADX INFO: renamed from: z */
    public static int m155840z(int i3) {
        return m155836v(m155811G(i3));
    }

    /* JADX INFO: renamed from: I */
    public void m155841I() throws IOException {
        if (this.f178911e != null) {
            m155814K();
        }
    }

    /* JADX INFO: renamed from: L */
    public void m155842L(int i3, boolean z2) {
        m155879w0(i3, 0);
        m155843M(z2);
    }

    /* JADX INFO: renamed from: M */
    public void m155843M(boolean z2) throws IOException {
        m155864h0(z2 ? 1 : 0);
    }

    /* JADX INFO: renamed from: N */
    public void m155844N(byte[] bArr) throws IOException {
        m155871o0(bArr.length);
        m155867k0(bArr);
    }

    /* JADX INFO: renamed from: O */
    public void m155845O(int i3, ByteString byteString) {
        m155879w0(i3, 2);
        m155846P(byteString);
    }

    /* JADX INFO: renamed from: P */
    public void m155846P(ByteString byteString) {
        m155871o0(byteString.size());
        m155865i0(byteString);
    }

    /* JADX INFO: renamed from: Q */
    public void m155847Q(int i3, double d3) {
        m155879w0(i3, 1);
        m155848R(d3);
    }

    /* JADX INFO: renamed from: R */
    public void m155848R(double d3) throws IOException {
        m155870n0(Double.doubleToRawLongBits(d3));
    }

    /* JADX INFO: renamed from: S */
    public void m155849S(int i3, int i4) {
        m155879w0(i3, 0);
        m155850T(i4);
    }

    /* JADX INFO: renamed from: T */
    public void m155850T(int i3) {
        m155858b0(i3);
    }

    /* JADX INFO: renamed from: U */
    public void m155851U(int i3) {
        m155869m0(i3);
    }

    /* JADX INFO: renamed from: V */
    public void m155852V(long j3) {
        m155870n0(j3);
    }

    /* JADX INFO: renamed from: W */
    public void m155853W(int i3, float f3) {
        m155879w0(i3, 5);
        m155854X(f3);
    }

    /* JADX INFO: renamed from: X */
    public void m155854X(float f3) throws IOException {
        m155869m0(Float.floatToRawIntBits(f3));
    }

    /* JADX INFO: renamed from: Y */
    public void m155855Y(int i3, MessageLite messageLite) {
        m155879w0(i3, 3);
        m155856Z(messageLite);
        m155879w0(i3, 4);
    }

    /* JADX INFO: renamed from: Z */
    public void m155856Z(MessageLite messageLite) {
        messageLite.mo154287a(this);
    }

    /* JADX INFO: renamed from: a0 */
    public void m155857a0(int i3, int i4) {
        m155879w0(i3, 0);
        m155858b0(i4);
    }

    /* JADX INFO: renamed from: b0 */
    public void m155858b0(int i3) {
        if (i3 >= 0) {
            m155871o0(i3);
        } else {
            m155872p0(i3);
        }
    }

    /* JADX INFO: renamed from: c0 */
    public void m155859c0(long j3) throws IOException {
        m155872p0(j3);
    }

    /* JADX INFO: renamed from: d0 */
    public void m155860d0(int i3, MessageLite messageLite) {
        m155879w0(i3, 2);
        m155861e0(messageLite);
    }

    /* JADX INFO: renamed from: e0 */
    public void m155861e0(MessageLite messageLite) {
        m155871o0(messageLite.getSerializedSize());
        messageLite.mo154287a(this);
    }

    /* JADX INFO: renamed from: f0 */
    public void m155862f0(int i3, MessageLite messageLite) {
        m155879w0(1, 3);
        m155880x0(2, i3);
        m155860d0(3, messageLite);
        m155879w0(1, 4);
    }

    /* JADX INFO: renamed from: g0 */
    public void m155863g0(byte b3) throws IOException {
        if (this.f178909c == this.f178908b) {
            m155814K();
        }
        byte[] bArr = this.f178907a;
        int i3 = this.f178909c;
        this.f178909c = i3 + 1;
        bArr[i3] = b3;
        this.f178910d++;
    }

    /* JADX INFO: renamed from: h0 */
    public void m155864h0(int i3) throws IOException {
        m155863g0((byte) i3);
    }

    /* JADX INFO: renamed from: i0 */
    public void m155865i0(ByteString byteString) {
        m155866j0(byteString, 0, byteString.size());
    }

    /* JADX INFO: renamed from: j0 */
    public void m155866j0(ByteString byteString, int i3, int i4) throws IOException {
        int i5 = this.f178908b;
        int i6 = this.f178909c;
        if (i5 - i6 >= i4) {
            byteString.m155742h(this.f178907a, i3, i6, i4);
            this.f178909c += i4;
            this.f178910d += i4;
            return;
        }
        int i7 = i5 - i6;
        byteString.m155742h(this.f178907a, i3, i6, i7);
        int i8 = i3 + i7;
        int i9 = i4 - i7;
        this.f178909c = this.f178908b;
        this.f178910d += i7;
        m155814K();
        if (i9 <= this.f178908b) {
            byteString.m155742h(this.f178907a, i8, 0, i9);
            this.f178909c = i9;
        } else {
            byteString.m155753z(this.f178911e, i8, i9);
        }
        this.f178910d += i9;
    }

    /* JADX INFO: renamed from: k0 */
    public void m155867k0(byte[] bArr) throws IOException {
        m155868l0(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: l0 */
    public void m155868l0(byte[] bArr, int i3, int i4) throws IOException {
        int i5 = this.f178908b;
        int i6 = this.f178909c;
        if (i5 - i6 >= i4) {
            System.arraycopy(bArr, i3, this.f178907a, i6, i4);
            this.f178909c += i4;
            this.f178910d += i4;
            return;
        }
        int i7 = i5 - i6;
        System.arraycopy(bArr, i3, this.f178907a, i6, i7);
        int i8 = i3 + i7;
        int i9 = i4 - i7;
        this.f178909c = this.f178908b;
        this.f178910d += i7;
        m155814K();
        if (i9 <= this.f178908b) {
            System.arraycopy(bArr, i8, this.f178907a, 0, i9);
            this.f178909c = i9;
        } else {
            this.f178911e.write(bArr, i8, i9);
        }
        this.f178910d += i9;
    }

    /* JADX INFO: renamed from: m0 */
    public void m155869m0(int i3) throws IOException {
        m155864h0(i3 & 255);
        m155864h0((i3 >> 8) & 255);
        m155864h0((i3 >> 16) & 255);
        m155864h0((i3 >> 24) & 255);
    }

    /* JADX INFO: renamed from: n0 */
    public void m155870n0(long j3) throws IOException {
        m155864h0(((int) j3) & 255);
        m155864h0(((int) (j3 >> 8)) & 255);
        m155864h0(((int) (j3 >> 16)) & 255);
        m155864h0(((int) (j3 >> 24)) & 255);
        m155864h0(((int) (j3 >> 32)) & 255);
        m155864h0(((int) (j3 >> 40)) & 255);
        m155864h0(((int) (j3 >> 48)) & 255);
        m155864h0(((int) (j3 >> 56)) & 255);
    }

    /* JADX INFO: renamed from: o0 */
    public void m155871o0(int i3) {
        while ((i3 & (-128)) != 0) {
            m155864h0((i3 & 127) | 128);
            i3 >>>= 7;
        }
        m155864h0(i3);
    }

    /* JADX INFO: renamed from: p0 */
    public void m155872p0(long j3) throws IOException {
        while (((-128) & j3) != 0) {
            m155864h0((((int) j3) & 127) | 128);
            j3 >>>= 7;
        }
        m155864h0((int) j3);
    }

    /* JADX INFO: renamed from: q0 */
    public void m155873q0(int i3) throws IOException {
        m155869m0(i3);
    }

    /* JADX INFO: renamed from: r0 */
    public void m155874r0(long j3) throws IOException {
        m155870n0(j3);
    }

    /* JADX INFO: renamed from: s0 */
    public void m155875s0(int i3) {
        m155871o0(m155811G(i3));
    }

    /* JADX INFO: renamed from: t0 */
    public void m155876t0(int i3, long j3) {
        m155879w0(i3, 0);
        m155877u0(j3);
    }

    /* JADX INFO: renamed from: u0 */
    public void m155877u0(long j3) throws IOException {
        m155872p0(m155812H(j3));
    }

    /* JADX INFO: renamed from: v0 */
    public void m155878v0(String str) throws IOException {
        byte[] bytes = str.getBytes(C16907C.UTF8_NAME);
        m155871o0(bytes.length);
        m155867k0(bytes);
    }

    /* JADX INFO: renamed from: w0 */
    public void m155879w0(int i3, int i4) {
        m155871o0(WireFormat.m156036c(i3, i4));
    }

    /* JADX INFO: renamed from: x0 */
    public void m155880x0(int i3, int i4) {
        m155879w0(i3, 0);
        m155881y0(i4);
    }

    /* JADX INFO: renamed from: y0 */
    public void m155881y0(int i3) {
        m155871o0(i3);
    }

    /* JADX INFO: renamed from: z0 */
    public void m155882z0(long j3) {
        m155872p0(j3);
    }
}
