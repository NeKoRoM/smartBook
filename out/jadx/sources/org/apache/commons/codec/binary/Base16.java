package org.apache.commons.codec.binary;

import com.applovin.exoplayer2.common.base.Ascii;

/* JADX INFO: loaded from: classes7.dex */
public class Base16 extends BaseNCodec {

    /* JADX INFO: renamed from: l */
    private static final byte[] f184336l = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, Ascii.f52493VT, Ascii.f52482FF, Ascii.f52480CR, Ascii.f52490SO, Ascii.f52489SI};

    /* JADX INFO: renamed from: m */
    private static final byte[] f184337m = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

    /* JADX INFO: renamed from: n */
    private static final byte[] f184338n = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 10, Ascii.f52493VT, Ascii.f52482FF, Ascii.f52480CR, Ascii.f52490SO, Ascii.f52489SI};

    /* JADX INFO: renamed from: o */
    private static final byte[] f184339o = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* JADX INFO: renamed from: j */
    private final byte[] f184340j;

    /* JADX INFO: renamed from: k */
    private final byte[] f184341k;

    /* JADX INFO: renamed from: s */
    private int m161975s(byte b3) {
        int i3 = b3 & 255;
        byte[] bArr = this.f184340j;
        byte b4 = i3 < bArr.length ? bArr[b3] : (byte) -1;
        if (b4 != -1) {
            return b4;
        }
        throw new IllegalArgumentException("Invalid octet in encoded value: " + ((int) b3));
    }

    /* JADX INFO: renamed from: t */
    private void m161976t() {
        if (m161999p()) {
            throw new IllegalArgumentException("Strict decoding: Last encoded character is a valid base 16 alphabetcharacter but not a possible encoding. Decoding requires at least two characters to create one byte.");
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    /* JADX INFO: renamed from: g */
    void mo161977g(byte[] bArr, int i3, int i4, BaseNCodec.Context context) {
        if (context.f184373f || i4 < 0) {
            context.f184373f = true;
            if (context.f184368a != 0) {
                m161976t();
                return;
            }
            return;
        }
        int iMin = Math.min(bArr.length - i3, i4);
        int i5 = 0;
        int i6 = (context.f184368a != 0 ? 1 : 0) + iMin;
        if (i6 == 1 && i6 == iMin) {
            context.f184368a = m161975s(bArr[i3]) + 1;
            return;
        }
        int i7 = i6 % 2 == 0 ? i6 : i6 - 1;
        byte[] bArrM161995k = m161995k(i7 / 2, context);
        if (iMin < i6) {
            int i8 = i3 + 1;
            int iM161975s = m161975s(bArr[i3]) | ((context.f184368a - 1) << 4);
            int i9 = context.f184371d;
            context.f184371d = i9 + 1;
            bArrM161995k[i9] = (byte) iM161975s;
            context.f184368a = 0;
            i3 = i8;
            i5 = 2;
        }
        while (i5 < i7) {
            int i10 = i3 + 1;
            int iM161975s2 = m161975s(bArr[i3]) << 4;
            i3 += 2;
            int iM161975s3 = m161975s(bArr[i10]) | iM161975s2;
            i5 += 2;
            int i11 = context.f184371d;
            context.f184371d = i11 + 1;
            bArrM161995k[i11] = (byte) iM161975s3;
        }
        if (i5 < iMin) {
            context.f184368a = m161975s(bArr[i5]) + 1;
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    /* JADX INFO: renamed from: h */
    void mo161978h(byte[] bArr, int i3, int i4, BaseNCodec.Context context) {
        if (context.f184373f) {
            return;
        }
        if (i4 < 0) {
            context.f184373f = true;
            return;
        }
        int i5 = i4 * 2;
        if (i5 < 0) {
            throw new IllegalArgumentException("Input length exceeds maximum size for encoded data: " + i4);
        }
        byte[] bArrM161995k = m161995k(i5, context);
        int i6 = i4 + i3;
        while (i3 < i6) {
            byte b3 = bArr[i3];
            int i7 = (b3 >> 4) & 15;
            int i8 = b3 & Ascii.f52489SI;
            int i9 = context.f184371d;
            int i10 = i9 + 1;
            context.f184371d = i10;
            byte[] bArr2 = this.f184341k;
            bArrM161995k[i9] = bArr2[i7];
            context.f184371d = i9 + 2;
            bArrM161995k[i10] = bArr2[i8];
            i3++;
        }
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    /* JADX INFO: renamed from: o */
    public boolean mo161979o(byte b3) {
        int i3 = b3 & 255;
        byte[] bArr = this.f184340j;
        return i3 < bArr.length && bArr[b3] != -1;
    }
}
