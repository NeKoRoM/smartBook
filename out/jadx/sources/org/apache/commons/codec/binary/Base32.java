package org.apache.commons.codec.binary;

import com.applovin.exoplayer2.common.base.Ascii;

/* JADX INFO: loaded from: classes12.dex */
public class Base32 extends BaseNCodec {

    /* JADX INFO: renamed from: o */
    private static final byte[] f184342o = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, Ascii.SUB, Ascii.ESC, Ascii.f52483FS, Ascii.f52484GS, Ascii.f52488RS, Ascii.f52492US, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.f52493VT, Ascii.f52482FF, Ascii.f52480CR, Ascii.f52490SO, Ascii.f52489SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.f52481EM, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.f52493VT, Ascii.f52482FF, Ascii.f52480CR, Ascii.f52490SO, Ascii.f52489SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.f52481EM};

    /* JADX INFO: renamed from: p */
    private static final byte[] f184343p = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 50, 51, 52, 53, 54, 55};

    /* JADX INFO: renamed from: q */
    private static final byte[] f184344q = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, Ascii.f52493VT, Ascii.f52482FF, Ascii.f52480CR, Ascii.f52490SO, Ascii.f52489SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.f52481EM, Ascii.SUB, Ascii.ESC, Ascii.f52483FS, Ascii.f52484GS, Ascii.f52488RS, Ascii.f52492US, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 10, Ascii.f52493VT, Ascii.f52482FF, Ascii.f52480CR, Ascii.f52490SO, Ascii.f52489SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.f52481EM, Ascii.SUB, Ascii.ESC, Ascii.f52483FS, Ascii.f52484GS, Ascii.f52488RS, Ascii.f52492US};

    /* JADX INFO: renamed from: r */
    private static final byte[] f184345r = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86};

    /* JADX INFO: renamed from: j */
    private final int f184346j;

    /* JADX INFO: renamed from: k */
    private final byte[] f184347k;

    /* JADX INFO: renamed from: l */
    private final int f184348l;

    /* JADX INFO: renamed from: m */
    private final byte[] f184349m;

    /* JADX INFO: renamed from: n */
    private final byte[] f184350n;

    /* JADX INFO: renamed from: s */
    private void m161980s(long j3, BaseNCodec.Context context) {
        if (m161999p() && (j3 & context.f184369b) != 0) {
            throw new IllegalArgumentException("Strict decoding: Last encoded character (before the paddings if any) is a valid base 32 alphabet but not a possible encoding. Expected the discarded bits from the character to be zero.");
        }
    }

    /* JADX INFO: renamed from: t */
    private void m161981t() {
        if (m161999p()) {
            throw new IllegalArgumentException("Strict decoding: Last encoded character(s) (before the paddings if any) are valid base 32 alphabet but not a possible encoding. Decoding requires either 2, 4, 5, or 7 trailing 5-bit characters to create bytes.");
        }
    }

    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v24 */
    @Override // org.apache.commons.codec.binary.BaseNCodec
    /* JADX INFO: renamed from: g */
    void mo161977g(byte[] bArr, int i3, int i4, BaseNCodec.Context context) {
        byte b3;
        if (context.f184373f) {
            return;
        }
        ?? r3 = 1;
        if (i4 < 0) {
            context.f184373f = true;
        }
        int i5 = i3;
        int i6 = 0;
        while (i6 < i4) {
            int i7 = i5 + 1;
            byte b4 = bArr[i5];
            if (b4 == this.f184362b) {
                context.f184373f = r3;
                break;
            }
            byte[] bArrM161995k = m161995k(this.f184346j, context);
            if (b4 >= 0) {
                byte[] bArr2 = this.f184347k;
                if (b4 < bArr2.length && (b3 = bArr2[b4]) >= 0) {
                    int i8 = (context.f184375h + r3) % 8;
                    context.f184375h = i8;
                    long j3 = (context.f184369b << 5) + ((long) b3);
                    context.f184369b = j3;
                    if (i8 == 0) {
                        int i9 = context.f184371d;
                        int i10 = i9 + 1;
                        context.f184371d = i10;
                        bArrM161995k[i9] = (byte) ((j3 >> 32) & 255);
                        int i11 = i9 + 2;
                        context.f184371d = i11;
                        bArrM161995k[i10] = (byte) ((j3 >> 24) & 255);
                        int i12 = i9 + 3;
                        context.f184371d = i12;
                        bArrM161995k[i11] = (byte) ((j3 >> 16) & 255);
                        int i13 = i9 + 4;
                        context.f184371d = i13;
                        bArrM161995k[i12] = (byte) ((j3 >> 8) & 255);
                        context.f184371d = i9 + 5;
                        bArrM161995k[i13] = (byte) (j3 & 255);
                    }
                }
            }
            i6++;
            i5 = i7;
            r3 = 1;
        }
        if (!context.f184373f || context.f184375h <= 0) {
            return;
        }
        byte[] bArrM161995k2 = m161995k(this.f184346j, context);
        switch (context.f184375h) {
            case 1:
                m161981t();
                break;
            case 2:
                break;
            case 3:
                m161981t();
                int i14 = context.f184371d;
                context.f184371d = i14 + 1;
                bArrM161995k2[i14] = (byte) ((context.f184369b >> 7) & 255);
                return;
            case 4:
                m161980s(15L, context);
                long j4 = context.f184369b;
                long j5 = j4 >> 4;
                context.f184369b = j5;
                int i15 = context.f184371d;
                int i16 = i15 + 1;
                context.f184371d = i16;
                bArrM161995k2[i15] = (byte) ((j4 >> 12) & 255);
                context.f184371d = i15 + 2;
                bArrM161995k2[i16] = (byte) (j5 & 255);
                return;
            case 5:
                m161980s(1L, context);
                long j6 = context.f184369b;
                long j7 = j6 >> 1;
                context.f184369b = j7;
                int i17 = context.f184371d;
                int i18 = i17 + 1;
                context.f184371d = i18;
                bArrM161995k2[i17] = (byte) ((j6 >> 17) & 255);
                int i19 = i17 + 2;
                context.f184371d = i19;
                bArrM161995k2[i18] = (byte) ((j6 >> 9) & 255);
                context.f184371d = i17 + 3;
                bArrM161995k2[i19] = (byte) (j7 & 255);
                return;
            case 6:
                m161981t();
                long j8 = context.f184369b;
                long j9 = j8 >> 6;
                context.f184369b = j9;
                int i20 = context.f184371d;
                int i21 = i20 + 1;
                context.f184371d = i21;
                bArrM161995k2[i20] = (byte) ((j8 >> 22) & 255);
                int i22 = i20 + 2;
                context.f184371d = i22;
                bArrM161995k2[i21] = (byte) ((j8 >> 14) & 255);
                context.f184371d = i20 + 3;
                bArrM161995k2[i22] = (byte) (j9 & 255);
                return;
            case 7:
                m161980s(7L, context);
                long j10 = context.f184369b;
                long j11 = j10 >> 3;
                context.f184369b = j11;
                int i23 = context.f184371d;
                int i24 = i23 + 1;
                context.f184371d = i24;
                bArrM161995k2[i23] = (byte) ((j10 >> 27) & 255);
                int i25 = i23 + 2;
                context.f184371d = i25;
                bArrM161995k2[i24] = (byte) ((j10 >> 19) & 255);
                int i26 = i23 + 3;
                context.f184371d = i26;
                bArrM161995k2[i25] = (byte) ((j10 >> 11) & 255);
                context.f184371d = i23 + 4;
                bArrM161995k2[i26] = (byte) (j11 & 255);
                return;
            default:
                throw new IllegalStateException("Impossible modulus " + context.f184375h);
        }
        m161980s(3L, context);
        int i27 = context.f184371d;
        context.f184371d = i27 + 1;
        bArrM161995k2[i27] = (byte) ((context.f184369b >> 2) & 255);
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    /* JADX INFO: renamed from: h */
    void mo161978h(byte[] bArr, int i3, int i4, BaseNCodec.Context context) {
        int i5;
        if (context.f184373f) {
            return;
        }
        int i6 = 1;
        if (i4 >= 0) {
            int i7 = i3;
            int i8 = 0;
            while (i8 < i4) {
                byte[] bArrM161995k = m161995k(this.f184348l, context);
                int i9 = (context.f184375h + i6) % 5;
                context.f184375h = i9;
                int i10 = i7 + 1;
                int i11 = bArr[i7];
                if (i11 < 0) {
                    i11 += 256;
                }
                long j3 = (context.f184369b << 8) + ((long) i11);
                context.f184369b = j3;
                if (i9 == 0) {
                    int i12 = context.f184371d;
                    int i13 = i12 + 1;
                    context.f184371d = i13;
                    byte[] bArr2 = this.f184349m;
                    bArrM161995k[i12] = bArr2[((int) (j3 >> 35)) & 31];
                    int i14 = i12 + 2;
                    context.f184371d = i14;
                    i5 = i10;
                    bArrM161995k[i13] = bArr2[((int) (j3 >> 30)) & 31];
                    int i15 = i12 + 3;
                    context.f184371d = i15;
                    bArrM161995k[i14] = bArr2[((int) (j3 >> 25)) & 31];
                    int i16 = i12 + 4;
                    context.f184371d = i16;
                    bArrM161995k[i15] = bArr2[((int) (j3 >> 20)) & 31];
                    int i17 = i12 + 5;
                    context.f184371d = i17;
                    bArrM161995k[i16] = bArr2[((int) (j3 >> 15)) & 31];
                    int i18 = i12 + 6;
                    context.f184371d = i18;
                    bArrM161995k[i17] = bArr2[((int) (j3 >> 10)) & 31];
                    int i19 = i12 + 7;
                    context.f184371d = i19;
                    bArrM161995k[i18] = bArr2[((int) (j3 >> 5)) & 31];
                    int i20 = i12 + 8;
                    context.f184371d = i20;
                    bArrM161995k[i19] = bArr2[((int) j3) & 31];
                    int i21 = context.f184374g + 8;
                    context.f184374g = i21;
                    int i22 = this.f184365e;
                    if (i22 > 0 && i22 <= i21) {
                        byte[] bArr3 = this.f184350n;
                        System.arraycopy(bArr3, 0, bArrM161995k, i20, bArr3.length);
                        context.f184371d += this.f184350n.length;
                        context.f184374g = 0;
                    }
                    i8++;
                    i7 = i5;
                    i6 = 1;
                } else {
                    i5 = i10;
                }
                i8++;
                i7 = i5;
                i6 = 1;
            }
            return;
        }
        context.f184373f = true;
        if (context.f184375h == 0 && this.f184365e == 0) {
            return;
        }
        byte[] bArrM161995k2 = m161995k(this.f184348l, context);
        int i23 = context.f184371d;
        int i24 = context.f184375h;
        if (i24 != 0) {
            if (i24 == 1) {
                int i25 = i23 + 1;
                context.f184371d = i25;
                byte[] bArr4 = this.f184349m;
                long j4 = context.f184369b;
                bArrM161995k2[i23] = bArr4[((int) (j4 >> 3)) & 31];
                int i26 = i23 + 2;
                context.f184371d = i26;
                bArrM161995k2[i25] = bArr4[((int) (j4 << 2)) & 31];
                int i27 = i23 + 3;
                context.f184371d = i27;
                byte b3 = this.f184362b;
                bArrM161995k2[i26] = b3;
                int i28 = i23 + 4;
                context.f184371d = i28;
                bArrM161995k2[i27] = b3;
                int i29 = i23 + 5;
                context.f184371d = i29;
                bArrM161995k2[i28] = b3;
                int i30 = i23 + 6;
                context.f184371d = i30;
                bArrM161995k2[i29] = b3;
                int i31 = i23 + 7;
                context.f184371d = i31;
                bArrM161995k2[i30] = b3;
                context.f184371d = i23 + 8;
                bArrM161995k2[i31] = b3;
            } else if (i24 == 2) {
                int i32 = i23 + 1;
                context.f184371d = i32;
                byte[] bArr5 = this.f184349m;
                long j5 = context.f184369b;
                bArrM161995k2[i23] = bArr5[((int) (j5 >> 11)) & 31];
                int i33 = i23 + 2;
                context.f184371d = i33;
                bArrM161995k2[i32] = bArr5[((int) (j5 >> 6)) & 31];
                int i34 = i23 + 3;
                context.f184371d = i34;
                bArrM161995k2[i33] = bArr5[((int) (j5 >> 1)) & 31];
                int i35 = i23 + 4;
                context.f184371d = i35;
                bArrM161995k2[i34] = bArr5[((int) (j5 << 4)) & 31];
                int i36 = i23 + 5;
                context.f184371d = i36;
                byte b4 = this.f184362b;
                bArrM161995k2[i35] = b4;
                int i37 = i23 + 6;
                context.f184371d = i37;
                bArrM161995k2[i36] = b4;
                int i38 = i23 + 7;
                context.f184371d = i38;
                bArrM161995k2[i37] = b4;
                context.f184371d = i23 + 8;
                bArrM161995k2[i38] = b4;
            } else if (i24 == 3) {
                int i39 = i23 + 1;
                context.f184371d = i39;
                byte[] bArr6 = this.f184349m;
                long j6 = context.f184369b;
                bArrM161995k2[i23] = bArr6[((int) (j6 >> 19)) & 31];
                int i40 = i23 + 2;
                context.f184371d = i40;
                bArrM161995k2[i39] = bArr6[((int) (j6 >> 14)) & 31];
                int i41 = i23 + 3;
                context.f184371d = i41;
                bArrM161995k2[i40] = bArr6[((int) (j6 >> 9)) & 31];
                int i42 = i23 + 4;
                context.f184371d = i42;
                bArrM161995k2[i41] = bArr6[((int) (j6 >> 4)) & 31];
                int i43 = i23 + 5;
                context.f184371d = i43;
                bArrM161995k2[i42] = bArr6[((int) (j6 << 1)) & 31];
                int i44 = i23 + 6;
                context.f184371d = i44;
                byte b5 = this.f184362b;
                bArrM161995k2[i43] = b5;
                int i45 = i23 + 7;
                context.f184371d = i45;
                bArrM161995k2[i44] = b5;
                context.f184371d = i23 + 8;
                bArrM161995k2[i45] = b5;
            } else {
                if (i24 != 4) {
                    throw new IllegalStateException("Impossible modulus " + context.f184375h);
                }
                int i46 = i23 + 1;
                context.f184371d = i46;
                byte[] bArr7 = this.f184349m;
                long j7 = context.f184369b;
                bArrM161995k2[i23] = bArr7[((int) (j7 >> 27)) & 31];
                int i47 = i23 + 2;
                context.f184371d = i47;
                bArrM161995k2[i46] = bArr7[((int) (j7 >> 22)) & 31];
                int i48 = i23 + 3;
                context.f184371d = i48;
                bArrM161995k2[i47] = bArr7[((int) (j7 >> 17)) & 31];
                int i49 = i23 + 4;
                context.f184371d = i49;
                bArrM161995k2[i48] = bArr7[((int) (j7 >> 12)) & 31];
                int i50 = i23 + 5;
                context.f184371d = i50;
                bArrM161995k2[i49] = bArr7[((int) (j7 >> 7)) & 31];
                int i51 = i23 + 6;
                context.f184371d = i51;
                bArrM161995k2[i50] = bArr7[((int) (j7 >> 2)) & 31];
                int i52 = i23 + 7;
                context.f184371d = i52;
                bArrM161995k2[i51] = bArr7[((int) (j7 << 3)) & 31];
                context.f184371d = i23 + 8;
                bArrM161995k2[i52] = this.f184362b;
            }
        }
        int i53 = context.f184374g;
        int i54 = context.f184371d;
        int i55 = i53 + (i54 - i23);
        context.f184374g = i55;
        if (this.f184365e <= 0 || i55 <= 0) {
            return;
        }
        byte[] bArr8 = this.f184350n;
        System.arraycopy(bArr8, 0, bArrM161995k2, i54, bArr8.length);
        context.f184371d += this.f184350n.length;
    }

    @Override // org.apache.commons.codec.binary.BaseNCodec
    /* JADX INFO: renamed from: o */
    public boolean mo161979o(byte b3) {
        if (b3 >= 0) {
            byte[] bArr = this.f184347k;
            if (b3 < bArr.length && bArr[b3] != -1) {
                return true;
            }
        }
        return false;
    }
}
