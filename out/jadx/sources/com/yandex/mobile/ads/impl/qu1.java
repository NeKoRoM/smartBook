package com.yandex.mobile.ads.impl;

import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class qu1 {

    /* JADX INFO: renamed from: a */
    private final int f157436a;

    /* JADX INFO: renamed from: b */
    private final int f157437b;

    /* JADX INFO: renamed from: c */
    private final float f157438c;

    /* JADX INFO: renamed from: d */
    private final float f157439d;

    /* JADX INFO: renamed from: e */
    private final float f157440e;

    /* JADX INFO: renamed from: f */
    private final int f157441f;

    /* JADX INFO: renamed from: g */
    private final int f157442g;

    /* JADX INFO: renamed from: h */
    private final int f157443h;

    /* JADX INFO: renamed from: i */
    private final short[] f157444i;

    /* JADX INFO: renamed from: j */
    private short[] f157445j;

    /* JADX INFO: renamed from: k */
    private int f157446k;

    /* JADX INFO: renamed from: l */
    private short[] f157447l;

    /* JADX INFO: renamed from: m */
    private int f157448m;

    /* JADX INFO: renamed from: n */
    private short[] f157449n;

    /* JADX INFO: renamed from: o */
    private int f157450o;

    /* JADX INFO: renamed from: p */
    private int f157451p;

    /* JADX INFO: renamed from: q */
    private int f157452q;

    /* JADX INFO: renamed from: r */
    private int f157453r;

    /* JADX INFO: renamed from: s */
    private int f157454s;

    /* JADX INFO: renamed from: t */
    private int f157455t;

    /* JADX INFO: renamed from: u */
    private int f157456u;

    /* JADX INFO: renamed from: v */
    private int f157457v;

    public qu1(int i3, int i4, float f3, float f4, int i5) {
        this.f157436a = i3;
        this.f157437b = i4;
        this.f157438c = f3;
        this.f157439d = f4;
        this.f157440e = i3 / i5;
        this.f157441f = i3 / CommonGatewayClient.CODE_400;
        int i6 = i3 / 65;
        this.f157442g = i6;
        int i7 = i6 * 2;
        this.f157443h = i7;
        this.f157444i = new short[i7];
        int i8 = i7 * i4;
        this.f157445j = new short[i8];
        this.f157447l = new short[i8];
        this.f157449n = new short[i8];
    }

    /* JADX INFO: renamed from: a */
    private int m140143a(short[] sArr, int i3, int i4, int i5) {
        int i6 = i3 * this.f157437b;
        int i7 = 255;
        int i8 = 1;
        int i9 = 0;
        int i10 = 0;
        while (i4 <= i5) {
            int iAbs = 0;
            for (int i11 = 0; i11 < i4; i11++) {
                iAbs += Math.abs(sArr[i6 + i11] - sArr[(i6 + i4) + i11]);
            }
            if (iAbs * i9 < i8 * i4) {
                i9 = i4;
                i8 = iAbs;
            }
            if (iAbs * i7 > i10 * i4) {
                i7 = i4;
                i10 = iAbs;
            }
            i4++;
        }
        this.f157456u = i8 / i9;
        this.f157457v = i10 / i7;
        return i9;
    }

    /* JADX INFO: renamed from: a */
    private static void m140144a(int i3, int i4, short[] sArr, int i5, short[] sArr2, int i6, short[] sArr3, int i7) {
        for (int i8 = 0; i8 < i4; i8++) {
            int i9 = (i5 * i4) + i8;
            int i10 = (i7 * i4) + i8;
            int i11 = (i6 * i4) + i8;
            for (int i12 = 0; i12 < i3; i12++) {
                sArr[i9] = (short) (((sArr3[i10] * i12) + ((i3 - i12) * sArr2[i11])) / i3);
                i9 += i4;
                i11 += i4;
                i10 += i4;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m140145a(short[] sArr, int i3, int i4) {
        int i5 = this.f157443h / i4;
        int i6 = this.f157437b;
        int i7 = i4 * i6;
        int i8 = i3 * i6;
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = 0;
            for (int i11 = 0; i11 < i7; i11++) {
                i10 += sArr[(i9 * i7) + i8 + i11];
            }
            this.f157444i[i9] = (short) (i10 / i7);
        }
    }

    /* JADX INFO: renamed from: b */
    private short[] m140146b(short[] sArr, int i3, int i4) {
        int length = sArr.length;
        int i5 = this.f157437b;
        int i6 = length / i5;
        return i3 + i4 <= i6 ? sArr : Arrays.copyOf(sArr, (((i6 * 3) / 2) + i4) * i5);
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0193 A[EDGE_INSN: B:107:0x0193->B:65:0x0193 BREAK  A[LOOP:4: B:13:0x004d->B:99:0x0271], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0271 A[LOOP:4: B:13:0x004d->B:99:0x0271, LOOP_END] */
    /* JADX INFO: renamed from: d */
    private void m140147d() {
        int iM140143a;
        int i3;
        int iMin;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = this.f157448m;
        float f3 = this.f157438c;
        float f4 = this.f157439d;
        float f5 = f3 / f4;
        float f6 = this.f157440e * f4;
        double d3 = f5;
        int i9 = 0;
        int i10 = 1;
        if (d3 > 1.00001d || d3 < 0.99999d) {
            int i11 = this.f157446k;
            if (i11 >= this.f157443h) {
                int i12 = 0;
                while (true) {
                    int i13 = this.f157453r;
                    if (i13 > 0) {
                        iMin = Math.min(this.f157443h, i13);
                        short[] sArr = this.f157445j;
                        short[] sArrM140146b = m140146b(this.f157447l, this.f157448m, iMin);
                        this.f157447l = sArrM140146b;
                        int i14 = this.f157437b;
                        System.arraycopy(sArr, i12 * i14, sArrM140146b, this.f157448m * i14, i14 * iMin);
                        this.f157448m += iMin;
                        this.f157453r -= iMin;
                    } else {
                        short[] sArr2 = this.f157445j;
                        int i15 = this.f157436a;
                        int i16 = i15 > 4000 ? i15 / 4000 : 1;
                        if (this.f157437b == i10 && i16 == i10) {
                            iM140143a = m140143a(sArr2, i12, this.f157441f, this.f157442g);
                        } else {
                            m140145a(sArr2, i12, i16);
                            int iM140143a2 = m140143a(this.f157444i, i9, this.f157441f / i16, this.f157442g / i16);
                            if (i16 != i10) {
                                int i17 = iM140143a2 * i16;
                                int i18 = i16 * 4;
                                int i19 = i17 - i18;
                                int i20 = i17 + i18;
                                int i21 = this.f157441f;
                                if (i19 < i21) {
                                    i19 = i21;
                                }
                                int i22 = this.f157442g;
                                if (i20 > i22) {
                                    i20 = i22;
                                }
                                if (this.f157437b == i10) {
                                    iM140143a = m140143a(sArr2, i12, i19, i20);
                                } else {
                                    m140145a(sArr2, i12, i10);
                                    iM140143a = m140143a(this.f157444i, i9, i19, i20);
                                }
                            } else {
                                iM140143a = iM140143a2;
                            }
                        }
                        int i23 = this.f157456u;
                        int i24 = (i23 == 0 || (i5 = this.f157454s) == 0 || this.f157457v > i23 * 3 || i23 * 2 <= this.f157455t * 3) ? iM140143a : i5;
                        this.f157455t = i23;
                        this.f157454s = iM140143a;
                        if (d3 > 1.0d) {
                            short[] sArr3 = this.f157445j;
                            if (f5 >= 2.0f) {
                                i4 = (int) (i24 / (f5 - 1.0f));
                            } else {
                                this.f157453r = (int) (((2.0f - f5) * i24) / (f5 - 1.0f));
                                i4 = i24;
                            }
                            short[] sArrM140146b2 = m140146b(this.f157447l, this.f157448m, i4);
                            this.f157447l = sArrM140146b2;
                            m140144a(i4, this.f157437b, sArrM140146b2, this.f157448m, sArr3, i12, sArr3, i12 + i24);
                            this.f157448m += i4;
                            i12 = i24 + i4 + i12;
                        } else {
                            int i25 = i24;
                            short[] sArr4 = this.f157445j;
                            if (f5 < 0.5f) {
                                i3 = (int) ((i25 * f5) / (1.0f - f5));
                            } else {
                                this.f157453r = (int) ((((2.0f * f5) - 1.0f) * i25) / (1.0f - f5));
                                i3 = i25;
                            }
                            int i26 = i25 + i3;
                            short[] sArrM140146b3 = m140146b(this.f157447l, this.f157448m, i26);
                            this.f157447l = sArrM140146b3;
                            int i27 = this.f157437b;
                            System.arraycopy(sArr4, i12 * i27, sArrM140146b3, this.f157448m * i27, i27 * i25);
                            iMin = i3;
                            m140144a(iMin, this.f157437b, this.f157447l, this.f157448m + i25, sArr4, i12 + i25, sArr4, i12);
                            this.f157448m += i26;
                        }
                        if (this.f157443h + i12 > i11) {
                            break;
                        }
                        i9 = 0;
                        i10 = 1;
                    }
                    i12 += iMin;
                    if (this.f157443h + i12 > i11) {
                        break;
                        break;
                    } else {
                        i9 = 0;
                        i10 = 1;
                    }
                }
                int i28 = this.f157446k - i12;
                short[] sArr5 = this.f157445j;
                int i29 = this.f157437b;
                System.arraycopy(sArr5, i12 * i29, sArr5, 0, i29 * i28);
                this.f157446k = i28;
            }
        } else {
            short[] sArr6 = this.f157445j;
            int i30 = this.f157446k;
            short[] sArrM140146b4 = m140146b(this.f157447l, i8, i30);
            this.f157447l = sArrM140146b4;
            int i31 = this.f157437b;
            System.arraycopy(sArr6, 0, sArrM140146b4, this.f157448m * i31, i31 * i30);
            this.f157448m += i30;
            this.f157446k = 0;
        }
        if (f6 == 1.0f || this.f157448m == i8) {
            return;
        }
        int i32 = this.f157436a;
        int i33 = (int) (i32 / f6);
        while (true) {
            if (i33 <= 16384 && i32 <= 16384) {
                break;
            }
            i33 /= 2;
            i32 /= 2;
        }
        int i34 = this.f157448m - i8;
        short[] sArrM140146b5 = m140146b(this.f157449n, this.f157450o, i34);
        this.f157449n = sArrM140146b5;
        short[] sArr7 = this.f157447l;
        int i35 = this.f157437b;
        System.arraycopy(sArr7, i8 * i35, sArrM140146b5, this.f157450o * i35, i35 * i34);
        this.f157448m = i8;
        this.f157450o += i34;
        int i36 = 0;
        while (true) {
            int i37 = this.f157450o;
            int i38 = i37 - 1;
            if (i36 >= i38) {
                if (i38 == 0) {
                    return;
                }
                short[] sArr8 = this.f157449n;
                int i39 = this.f157437b;
                System.arraycopy(sArr8, i38 * i39, sArr8, 0, (i37 - i38) * i39);
                this.f157450o -= i38;
                return;
            }
            while (true) {
                i6 = this.f157451p + 1;
                int i40 = i6 * i33;
                i7 = this.f157452q;
                if (i40 <= i7 * i32) {
                    break;
                }
                this.f157447l = m140146b(this.f157447l, this.f157448m, 1);
                int i41 = 0;
                while (true) {
                    int i42 = this.f157437b;
                    if (i41 < i42) {
                        short[] sArr9 = this.f157447l;
                        int i43 = (this.f157448m * i42) + i41;
                        short[] sArr10 = this.f157449n;
                        int i44 = (i36 * i42) + i41;
                        short s2 = sArr10[i44];
                        short s3 = sArr10[i44 + i42];
                        int i45 = this.f157452q * i32;
                        int i46 = this.f157451p;
                        int i47 = i46 * i33;
                        int i48 = (i46 + 1) * i33;
                        int i49 = i48 - i45;
                        int i50 = i48 - i47;
                        sArr9[i43] = (short) ((((i50 - i49) * s3) + (s2 * i49)) / i50);
                        i41++;
                    }
                }
                this.f157452q++;
                this.f157448m++;
            }
            this.f157451p = i6;
            if (i6 == i32) {
                this.f157451p = 0;
                if (i7 != i33) {
                    throw new IllegalStateException();
                }
                this.f157452q = 0;
            }
            i36++;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m140148a() {
        this.f157446k = 0;
        this.f157448m = 0;
        this.f157450o = 0;
        this.f157451p = 0;
        this.f157452q = 0;
        this.f157453r = 0;
        this.f157454s = 0;
        this.f157455t = 0;
        this.f157456u = 0;
        this.f157457v = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m140149a(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.f157437b, this.f157448m);
        shortBuffer.put(this.f157447l, 0, this.f157437b * iMin);
        int i3 = this.f157448m - iMin;
        this.f157448m = i3;
        short[] sArr = this.f157447l;
        int i4 = this.f157437b;
        System.arraycopy(sArr, iMin * i4, sArr, 0, i3 * i4);
    }

    /* JADX INFO: renamed from: b */
    public final int m140150b() {
        return this.f157448m * this.f157437b * 2;
    }

    /* JADX INFO: renamed from: b */
    public final void m140151b(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i3 = this.f157437b;
        int i4 = iRemaining / i3;
        short[] sArrM140146b = m140146b(this.f157445j, this.f157446k, i4);
        this.f157445j = sArrM140146b;
        shortBuffer.get(sArrM140146b, this.f157446k * this.f157437b, ((i3 * i4) * 2) / 2);
        this.f157446k += i4;
        m140147d();
    }

    /* JADX INFO: renamed from: c */
    public final int m140152c() {
        return this.f157446k * this.f157437b * 2;
    }

    /* JADX INFO: renamed from: e */
    public final void m140153e() {
        int i3;
        int i4 = this.f157446k;
        float f3 = this.f157438c;
        float f4 = this.f157439d;
        int i5 = this.f157448m + ((int) ((((i4 / (f3 / f4)) + this.f157450o) / (this.f157440e * f4)) + 0.5f));
        this.f157445j = m140146b(this.f157445j, i4, (this.f157443h * 2) + i4);
        int i6 = 0;
        while (true) {
            i3 = this.f157443h * 2;
            int i7 = this.f157437b;
            if (i6 >= i3 * i7) {
                break;
            }
            this.f157445j[(i7 * i4) + i6] = 0;
            i6++;
        }
        this.f157446k = i3 + this.f157446k;
        m140147d();
        if (this.f157448m > i5) {
            this.f157448m = i5;
        }
        this.f157446k = 0;
        this.f157453r = 0;
        this.f157450o = 0;
    }
}
