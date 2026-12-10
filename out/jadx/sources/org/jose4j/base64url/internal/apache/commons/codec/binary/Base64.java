package org.jose4j.base64url.internal.apache.commons.codec.binary;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C14170v8;
import okio.Utf8;
import org.jose4j.lang.StringUtil;

/* JADX INFO: loaded from: classes3.dex */
public class Base64 extends BaseNCodec {

    /* JADX INFO: renamed from: k */
    static final byte[] f186259k = {Ascii.f52480CR, 10};

    /* JADX INFO: renamed from: l */
    private static final byte[] f186260l = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* JADX INFO: renamed from: m */
    private static final byte[] f186261m = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    /* JADX INFO: renamed from: n */
    private static final byte[] f186262n = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.f52493VT, Ascii.f52482FF, Ascii.f52480CR, Ascii.f52490SO, Ascii.f52489SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.f52481EM, -1, -1, -1, -1, Utf8.REPLACEMENT_BYTE, -1, Ascii.SUB, Ascii.ESC, Ascii.f52483FS, Ascii.f52484GS, Ascii.f52488RS, Ascii.f52492US, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};

    /* JADX INFO: renamed from: f */
    private final byte[] f186263f;

    /* JADX INFO: renamed from: g */
    private final byte[] f186264g;

    /* JADX INFO: renamed from: h */
    private final byte[] f186265h;

    /* JADX INFO: renamed from: i */
    private final int f186266i;

    /* JADX INFO: renamed from: j */
    private final int f186267j;

    public Base64() {
        this(0);
    }

    public Base64(int i3) {
        this(i3, f186259k);
    }

    public Base64(int i3, byte[] bArr) {
        this(i3, bArr, false);
    }

    public Base64(int i3, byte[] bArr, boolean z2) {
        super(3, 4, i3, bArr == null ? 0 : bArr.length);
        this.f186264g = f186262n;
        if (bArr == null) {
            this.f186267j = 4;
            this.f186265h = null;
        } else {
            if (m163825b(bArr)) {
                throw new IllegalArgumentException("lineSeparator must not contain base64 characters: [" + StringUtil.m164084f(bArr) + C14170v8.i.f104248e);
            }
            if (i3 > 0) {
                this.f186267j = bArr.length + 4;
                byte[] bArr2 = new byte[bArr.length];
                this.f186265h = bArr2;
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            } else {
                this.f186267j = 4;
                this.f186265h = null;
            }
        }
        this.f186266i = this.f186267j - 1;
        this.f186263f = z2 ? f186261m : f186260l;
    }

    @Override // org.jose4j.base64url.internal.apache.commons.codec.binary.BaseNCodec
    /* JADX INFO: renamed from: c */
    void mo163820c(byte[] bArr, int i3, int i4, BaseNCodec.Context context) {
        byte b3;
        if (context.f186278f) {
            return;
        }
        if (i4 < 0) {
            context.f186278f = true;
        }
        int i5 = 0;
        while (i5 < i4) {
            byte[] bArrM163830i = m163830i(this.f186266i, context);
            int i6 = i3 + 1;
            byte b4 = bArr[i3];
            if (b4 == 61) {
                context.f186278f = true;
                break;
            }
            if (b4 >= 0) {
                byte[] bArr2 = f186262n;
                if (b4 < bArr2.length && (b3 = bArr2[b4]) >= 0) {
                    int i7 = (context.f186280h + 1) % 4;
                    context.f186280h = i7;
                    int i8 = (context.f186273a << 6) + b3;
                    context.f186273a = i8;
                    if (i7 == 0) {
                        int i9 = context.f186276d;
                        int i10 = i9 + 1;
                        context.f186276d = i10;
                        bArrM163830i[i9] = (byte) ((i8 >> 16) & 255);
                        int i11 = i9 + 2;
                        context.f186276d = i11;
                        bArrM163830i[i10] = (byte) ((i8 >> 8) & 255);
                        context.f186276d = i9 + 3;
                        bArrM163830i[i11] = (byte) (i8 & 255);
                    }
                }
            }
            i5++;
            i3 = i6;
        }
        if (!context.f186278f || context.f186280h == 0) {
            return;
        }
        byte[] bArrM163830i2 = m163830i(this.f186266i, context);
        int i12 = context.f186280h;
        if (i12 != 1) {
            if (i12 == 2) {
                int i13 = context.f186273a >> 4;
                context.f186273a = i13;
                int i14 = context.f186276d;
                context.f186276d = i14 + 1;
                bArrM163830i2[i14] = (byte) (i13 & 255);
                return;
            }
            if (i12 != 3) {
                throw new IllegalStateException("Impossible modulus " + context.f186280h);
            }
            int i15 = context.f186273a;
            int i16 = i15 >> 2;
            context.f186273a = i16;
            int i17 = context.f186276d;
            int i18 = i17 + 1;
            context.f186276d = i18;
            bArrM163830i2[i17] = (byte) ((i15 >> 10) & 255);
            context.f186276d = i17 + 2;
            bArrM163830i2[i18] = (byte) (i16 & 255);
        }
    }

    @Override // org.jose4j.base64url.internal.apache.commons.codec.binary.BaseNCodec
    /* JADX INFO: renamed from: f */
    void mo163821f(byte[] bArr, int i3, int i4, BaseNCodec.Context context) {
        if (context.f186278f) {
            return;
        }
        if (i4 >= 0) {
            int i5 = 0;
            while (i5 < i4) {
                byte[] bArrM163830i = m163830i(this.f186267j, context);
                int i6 = (context.f186280h + 1) % 3;
                context.f186280h = i6;
                int i7 = i3 + 1;
                int i8 = bArr[i3];
                if (i8 < 0) {
                    i8 += 256;
                }
                int i9 = (context.f186273a << 8) + i8;
                context.f186273a = i9;
                if (i6 == 0) {
                    int i10 = context.f186276d;
                    int i11 = i10 + 1;
                    context.f186276d = i11;
                    byte[] bArr2 = this.f186263f;
                    bArrM163830i[i10] = bArr2[(i9 >> 18) & 63];
                    int i12 = i10 + 2;
                    context.f186276d = i12;
                    bArrM163830i[i11] = bArr2[(i9 >> 12) & 63];
                    int i13 = i10 + 3;
                    context.f186276d = i13;
                    bArrM163830i[i12] = bArr2[(i9 >> 6) & 63];
                    int i14 = i10 + 4;
                    context.f186276d = i14;
                    bArrM163830i[i13] = bArr2[i9 & 63];
                    int i15 = context.f186279g + 4;
                    context.f186279g = i15;
                    int i16 = this.f186271d;
                    if (i16 > 0 && i16 <= i15) {
                        byte[] bArr3 = this.f186265h;
                        System.arraycopy(bArr3, 0, bArrM163830i, i14, bArr3.length);
                        context.f186276d += this.f186265h.length;
                        context.f186279g = 0;
                    }
                }
                i5++;
                i3 = i7;
            }
            return;
        }
        context.f186278f = true;
        if (context.f186280h == 0 && this.f186271d == 0) {
            return;
        }
        byte[] bArrM163830i2 = m163830i(this.f186267j, context);
        int i17 = context.f186276d;
        int i18 = context.f186280h;
        if (i18 != 0) {
            if (i18 == 1) {
                int i19 = i17 + 1;
                context.f186276d = i19;
                byte[] bArr4 = this.f186263f;
                int i20 = context.f186273a;
                bArrM163830i2[i17] = bArr4[(i20 >> 2) & 63];
                int i21 = i17 + 2;
                context.f186276d = i21;
                bArrM163830i2[i19] = bArr4[(i20 << 4) & 63];
                if (bArr4 == f186260l) {
                    int i22 = i17 + 3;
                    context.f186276d = i22;
                    bArrM163830i2[i21] = 61;
                    context.f186276d = i17 + 4;
                    bArrM163830i2[i22] = 61;
                }
            } else {
                if (i18 != 2) {
                    throw new IllegalStateException("Impossible modulus " + context.f186280h);
                }
                int i23 = i17 + 1;
                context.f186276d = i23;
                byte[] bArr5 = this.f186263f;
                int i24 = context.f186273a;
                bArrM163830i2[i17] = bArr5[(i24 >> 10) & 63];
                int i25 = i17 + 2;
                context.f186276d = i25;
                bArrM163830i2[i23] = bArr5[(i24 >> 4) & 63];
                int i26 = i17 + 3;
                context.f186276d = i26;
                bArrM163830i2[i25] = bArr5[(i24 << 2) & 63];
                if (bArr5 == f186260l) {
                    context.f186276d = i17 + 4;
                    bArrM163830i2[i26] = 61;
                }
            }
        }
        int i27 = context.f186279g;
        int i28 = context.f186276d;
        int i29 = i27 + (i28 - i17);
        context.f186279g = i29;
        if (this.f186271d <= 0 || i29 <= 0) {
            return;
        }
        byte[] bArr6 = this.f186265h;
        System.arraycopy(bArr6, 0, bArrM163830i2, i28, bArr6.length);
        context.f186276d += this.f186265h.length;
    }

    @Override // org.jose4j.base64url.internal.apache.commons.codec.binary.BaseNCodec
    /* JADX INFO: renamed from: k */
    protected boolean mo163822k(byte b3) {
        if (b3 >= 0) {
            byte[] bArr = this.f186264g;
            if (b3 < bArr.length && bArr[b3] != -1) {
                return true;
            }
        }
        return false;
    }
}
