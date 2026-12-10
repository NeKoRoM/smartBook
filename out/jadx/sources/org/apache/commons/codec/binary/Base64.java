package org.apache.commons.codec.binary;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C14170v8;
import okio.Utf8;
import org.apache.commons.codec.CodecPolicy;

/* JADX INFO: loaded from: classes4.dex */
public class Base64 extends BaseNCodec {

    /* JADX INFO: renamed from: o */
    private static final byte[] f184351o = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: p */
    private static final byte[] f184352p = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* JADX INFO: renamed from: q */
    private static final byte[] f184353q = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.f52493VT, Ascii.f52482FF, Ascii.f52480CR, Ascii.f52490SO, Ascii.f52489SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.f52481EM, -1, -1, -1, -1, Utf8.REPLACEMENT_BYTE, -1, Ascii.SUB, Ascii.ESC, Ascii.f52483FS, Ascii.f52484GS, Ascii.f52488RS, Ascii.f52492US, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};

    /* JADX INFO: renamed from: j */
    private final byte[] f184354j;

    /* JADX INFO: renamed from: k */
    private final byte[] f184355k;

    /* JADX INFO: renamed from: l */
    private final byte[] f184356l;

    /* JADX INFO: renamed from: m */
    private final int f184357m;

    /* JADX INFO: renamed from: n */
    private final int f184358n;

    public Base64(int i3, byte[] bArr, boolean z2) {
        this(i3, bArr, z2, BaseNCodec.f184359h);
    }

    public Base64(int i3, byte[] bArr, boolean z2, CodecPolicy codecPolicy) {
        super(3, 4, i3, bArr == null ? 0 : bArr.length, (byte) 61, codecPolicy);
        this.f184355k = f184353q;
        if (bArr == null) {
            this.f184358n = 4;
            this.f184356l = null;
        } else {
            if (m161992e(bArr)) {
                throw new IllegalArgumentException("lineSeparator must not contain base64 characters: [" + StringUtils.m162005c(bArr) + C14170v8.i.f104248e);
            }
            if (i3 > 0) {
                this.f184358n = bArr.length + 4;
                byte[] bArr2 = new byte[bArr.length];
                this.f184356l = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                this.f184358n = 4;
                this.f184356l = null;
            }
        }
        this.f184357m = this.f184358n - 1;
        this.f184354j = z2 ? f184352p : f184351o;
    }

    public Base64(boolean z2) {
        this(76, BaseNCodec.f184360i, z2);
    }

    /* JADX INFO: renamed from: s */
    public static byte[] m161982s(byte[] bArr) {
        return m161983t(bArr, false);
    }

    /* JADX INFO: renamed from: t */
    public static byte[] m161983t(byte[] bArr, boolean z2) {
        return m161984u(bArr, z2, false);
    }

    /* JADX INFO: renamed from: u */
    public static byte[] m161984u(byte[] bArr, boolean z2, boolean z3) {
        return m161985v(bArr, z2, z3, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: v */
    public static byte[] m161985v(byte[] bArr, boolean z2, boolean z3, int i3) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        Base64 base64 = z2 ? new Base64(z3) : new Base64(0, BaseNCodec.f184360i, z3);
        long jM161997m = base64.m161997m(bArr);
        if (jM161997m <= i3) {
            return base64.m161993i(bArr);
        }
        throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + jM161997m + ") than the specified maximum size of " + i3);
    }

    /* JADX INFO: renamed from: w */
    private void m161986w(int i3, BaseNCodec.Context context) {
        if (m161999p() && (i3 & context.f184368a) != 0) {
            throw new IllegalArgumentException("Strict decoding: Last encoded character (before the paddings if any) is a valid base 64 alphabet but not a possible encoding. Expected the discarded bits from the character to be zero.");
        }
    }

    /* JADX INFO: renamed from: x */
    private void m161987x() {
        if (m161999p()) {
            throw new IllegalArgumentException("Strict decoding: Last encoded character (before the paddings if any) is a valid base 64 alphabet but not a possible encoding. Decoding requires at least two trailing 6-bit characters to create bytes.");
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    /* JADX INFO: renamed from: g */
    void mo161977g(byte[] bArr, int i3, int i4, BaseNCodec.Context context) {
        byte b3;
        if (context.f184373f) {
            return;
        }
        if (i4 < 0) {
            context.f184373f = true;
        }
        int i5 = 0;
        while (i5 < i4) {
            byte[] bArrM161995k = m161995k(this.f184357m, context);
            int i6 = i3 + 1;
            byte b4 = bArr[i3];
            if (b4 == this.f184362b) {
                context.f184373f = true;
                break;
            }
            if (b4 >= 0) {
                byte[] bArr2 = f184353q;
                if (b4 < bArr2.length && (b3 = bArr2[b4]) >= 0) {
                    int i7 = (context.f184375h + 1) % 4;
                    context.f184375h = i7;
                    int i8 = (context.f184368a << 6) + b3;
                    context.f184368a = i8;
                    if (i7 == 0) {
                        int i9 = context.f184371d;
                        int i10 = i9 + 1;
                        context.f184371d = i10;
                        bArrM161995k[i9] = (byte) ((i8 >> 16) & 255);
                        int i11 = i9 + 2;
                        context.f184371d = i11;
                        bArrM161995k[i10] = (byte) ((i8 >> 8) & 255);
                        context.f184371d = i9 + 3;
                        bArrM161995k[i11] = (byte) (i8 & 255);
                    }
                }
            }
            i5++;
            i3 = i6;
        }
        if (!context.f184373f || context.f184375h == 0) {
            return;
        }
        byte[] bArrM161995k2 = m161995k(this.f184357m, context);
        int i12 = context.f184375h;
        if (i12 == 1) {
            m161987x();
            return;
        }
        if (i12 == 2) {
            m161986w(15, context);
            int i13 = context.f184368a >> 4;
            context.f184368a = i13;
            int i14 = context.f184371d;
            context.f184371d = i14 + 1;
            bArrM161995k2[i14] = (byte) (i13 & 255);
            return;
        }
        if (i12 != 3) {
            throw new IllegalStateException("Impossible modulus " + context.f184375h);
        }
        m161986w(3, context);
        int i15 = context.f184368a;
        int i16 = i15 >> 2;
        context.f184368a = i16;
        int i17 = context.f184371d;
        int i18 = i17 + 1;
        context.f184371d = i18;
        bArrM161995k2[i17] = (byte) ((i15 >> 10) & 255);
        context.f184371d = i17 + 2;
        bArrM161995k2[i18] = (byte) (i16 & 255);
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    /* JADX INFO: renamed from: h */
    void mo161978h(byte[] bArr, int i3, int i4, BaseNCodec.Context context) {
        if (context.f184373f) {
            return;
        }
        if (i4 >= 0) {
            int i5 = 0;
            while (i5 < i4) {
                byte[] bArrM161995k = m161995k(this.f184358n, context);
                int i6 = (context.f184375h + 1) % 3;
                context.f184375h = i6;
                int i7 = i3 + 1;
                int i8 = bArr[i3];
                if (i8 < 0) {
                    i8 += 256;
                }
                int i9 = (context.f184368a << 8) + i8;
                context.f184368a = i9;
                if (i6 == 0) {
                    int i10 = context.f184371d;
                    int i11 = i10 + 1;
                    context.f184371d = i11;
                    byte[] bArr2 = this.f184354j;
                    bArrM161995k[i10] = bArr2[(i9 >> 18) & 63];
                    int i12 = i10 + 2;
                    context.f184371d = i12;
                    bArrM161995k[i11] = bArr2[(i9 >> 12) & 63];
                    int i13 = i10 + 3;
                    context.f184371d = i13;
                    bArrM161995k[i12] = bArr2[(i9 >> 6) & 63];
                    int i14 = i10 + 4;
                    context.f184371d = i14;
                    bArrM161995k[i13] = bArr2[i9 & 63];
                    int i15 = context.f184374g + 4;
                    context.f184374g = i15;
                    int i16 = this.f184365e;
                    if (i16 > 0 && i16 <= i15) {
                        byte[] bArr3 = this.f184356l;
                        System.arraycopy(bArr3, 0, bArrM161995k, i14, bArr3.length);
                        context.f184371d += this.f184356l.length;
                        context.f184374g = 0;
                    }
                }
                i5++;
                i3 = i7;
            }
            return;
        }
        context.f184373f = true;
        if (context.f184375h == 0 && this.f184365e == 0) {
            return;
        }
        byte[] bArrM161995k2 = m161995k(this.f184358n, context);
        int i17 = context.f184371d;
        int i18 = context.f184375h;
        if (i18 != 0) {
            if (i18 == 1) {
                int i19 = i17 + 1;
                context.f184371d = i19;
                byte[] bArr4 = this.f184354j;
                int i20 = context.f184368a;
                bArrM161995k2[i17] = bArr4[(i20 >> 2) & 63];
                int i21 = i17 + 2;
                context.f184371d = i21;
                bArrM161995k2[i19] = bArr4[(i20 << 4) & 63];
                if (bArr4 == f184351o) {
                    int i22 = i17 + 3;
                    context.f184371d = i22;
                    byte b3 = this.f184362b;
                    bArrM161995k2[i21] = b3;
                    context.f184371d = i17 + 4;
                    bArrM161995k2[i22] = b3;
                }
            } else {
                if (i18 != 2) {
                    throw new IllegalStateException("Impossible modulus " + context.f184375h);
                }
                int i23 = i17 + 1;
                context.f184371d = i23;
                byte[] bArr5 = this.f184354j;
                int i24 = context.f184368a;
                bArrM161995k2[i17] = bArr5[(i24 >> 10) & 63];
                int i25 = i17 + 2;
                context.f184371d = i25;
                bArrM161995k2[i23] = bArr5[(i24 >> 4) & 63];
                int i26 = i17 + 3;
                context.f184371d = i26;
                bArrM161995k2[i25] = bArr5[(i24 << 2) & 63];
                if (bArr5 == f184351o) {
                    context.f184371d = i17 + 4;
                    bArrM161995k2[i26] = this.f184362b;
                }
            }
        }
        int i27 = context.f184374g;
        int i28 = context.f184371d;
        int i29 = i27 + (i28 - i17);
        context.f184374g = i29;
        if (this.f184365e <= 0 || i29 <= 0) {
            return;
        }
        byte[] bArr6 = this.f184356l;
        System.arraycopy(bArr6, 0, bArrM161995k2, i28, bArr6.length);
        context.f184371d += this.f184356l.length;
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    /* JADX INFO: renamed from: o */
    protected boolean mo161979o(byte b3) {
        if (b3 >= 0) {
            byte[] bArr = this.f184355k;
            if (b3 < bArr.length && bArr[b3] != -1) {
                return true;
            }
        }
        return false;
    }
}
