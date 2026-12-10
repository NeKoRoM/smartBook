package com.mbridge.msdk.foundation.tools;

import android.graphics.Bitmap;
import java.lang.reflect.Array;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.p */
/* JADX INFO: loaded from: classes4.dex */
public final class C16518p {

    /* JADX INFO: renamed from: a */
    public static int f123636a = 2048;

    /* JADX INFO: renamed from: a */
    public static Bitmap m113151a(Bitmap bitmap, int i3) {
        int i4 = i3 <= 0 ? 10 : i3;
        int width = bitmap.getWidth() / i4;
        int height = bitmap.getHeight() / i4;
        int i5 = 0;
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, false);
        int width2 = bitmapCreateScaledBitmap.getWidth();
        int height2 = bitmapCreateScaledBitmap.getHeight();
        int i6 = width2 * height2;
        int[] iArr = new int[i6];
        bitmapCreateScaledBitmap.getPixels(iArr, 0, width2, 0, 0, width2, height2);
        int i7 = width2 - 1;
        int i8 = height2 - 1;
        int[] iArr2 = new int[i6];
        int[] iArr3 = new int[i6];
        int[] iArr4 = new int[i6];
        int[] iArr5 = new int[Math.max(width2, height2)];
        int[] iArr6 = new int[20736];
        for (int i9 = 0; i9 < 20736; i9++) {
            iArr6[i9] = i9 / 81;
        }
        int[][] iArr7 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, 17, 3);
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i10 >= height2) {
                break;
            }
            int i13 = -8;
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            int i22 = 0;
            for (int i23 = 8; i13 <= i23; i23 = 8) {
                int i24 = iArr[i11 + Math.min(i7, Math.max(i13, i5))];
                int[] iArr8 = iArr7[i13 + 8];
                iArr8[i5] = (i24 & 16711680) >> 16;
                iArr8[1] = (i24 & 65280) >> 8;
                iArr8[2] = i24 & 255;
                int iAbs = 9 - Math.abs(i13);
                int i25 = iArr8[i5];
                i14 += i25 * iAbs;
                int i26 = iArr8[1];
                i15 += i26 * iAbs;
                int i27 = iArr8[2];
                i16 += iAbs * i27;
                if (i13 > 0) {
                    i20 += i25;
                    i21 += i26;
                    i22 += i27;
                } else {
                    i17 += i25;
                    i18 += i26;
                    i19 += i27;
                }
                i13++;
            }
            int i28 = 8;
            int i29 = 0;
            while (i29 < width2) {
                iArr2[i11] = iArr6[i14];
                iArr3[i11] = iArr6[i15];
                iArr4[i11] = iArr6[i16];
                int i30 = i14 - i17;
                int i31 = i15 - i18;
                int i32 = i16 - i19;
                int[] iArr9 = iArr7[(i28 + 9) % 17];
                int i33 = i17 - iArr9[i5];
                int i34 = i18 - iArr9[1];
                int i35 = i19 - iArr9[2];
                if (i10 == 0) {
                    iArr5[i29] = Math.min(i29 + 9, i7);
                }
                int i36 = iArr[i12 + iArr5[i29]];
                int i37 = (i36 & 16711680) >> 16;
                iArr9[0] = i37;
                int i38 = (i36 & 65280) >> 8;
                iArr9[1] = i38;
                int i39 = i36 & 255;
                iArr9[2] = i39;
                int i40 = i20 + i37;
                int i41 = i21 + i38;
                int i42 = i22 + i39;
                i14 = i30 + i40;
                i15 = i31 + i41;
                i16 = i32 + i42;
                i28 = (i28 + 1) % 17;
                int[] iArr10 = iArr7[i28 % 17];
                int i43 = iArr10[0];
                i17 = i33 + i43;
                int i44 = iArr10[1];
                i18 = i34 + i44;
                int i45 = iArr10[2];
                i19 = i35 + i45;
                i20 = i40 - i43;
                i21 = i41 - i44;
                i22 = i42 - i45;
                i11++;
                i29++;
                i5 = 0;
            }
            i12 += width2;
            i10++;
            i5 = 0;
        }
        int i46 = 0;
        while (i46 < width2) {
            int i47 = (-8) * width2;
            Bitmap bitmap2 = bitmapCreateScaledBitmap;
            int[] iArr11 = iArr5;
            int i48 = -8;
            int i49 = 0;
            int i50 = 0;
            int i51 = 0;
            int i52 = 0;
            int i53 = 0;
            int i54 = 0;
            int i55 = 0;
            int i56 = 0;
            int i57 = 0;
            for (int i58 = 8; i48 <= i58; i58 = 8) {
                int iMax = Math.max(0, i47) + i46;
                int[] iArr12 = iArr7[i48 + 8];
                iArr12[0] = iArr2[iMax];
                iArr12[1] = iArr3[iMax];
                iArr12[2] = iArr4[iMax];
                int iAbs2 = 9 - Math.abs(i48);
                i49 += iArr2[iMax] * iAbs2;
                i50 += iArr3[iMax] * iAbs2;
                i51 += iArr4[iMax] * iAbs2;
                if (i48 > 0) {
                    i55 += iArr12[0];
                    i56 += iArr12[1];
                    i57 += iArr12[2];
                } else {
                    i52 += iArr12[0];
                    i53 += iArr12[1];
                    i54 += iArr12[2];
                }
                if (i48 < i8) {
                    i47 += width2;
                }
                i48++;
            }
            int i59 = i46;
            int i60 = 0;
            int i61 = 8;
            while (i60 < height2) {
                iArr[i59] = (iArr[i59] & (-16777216)) | (iArr6[i49] << 16) | (iArr6[i50] << 8) | iArr6[i51];
                int i62 = i49 - i52;
                int i63 = i50 - i53;
                int i64 = i51 - i54;
                int[] iArr13 = iArr7[(i61 + 9) % 17];
                int i65 = i52 - iArr13[0];
                int i66 = i53 - iArr13[1];
                int i67 = i54 - iArr13[2];
                if (i46 == 0) {
                    iArr11[i60] = Math.min(i60 + 9, i8) * width2;
                }
                int i68 = iArr11[i60] + i46;
                int i69 = iArr2[i68];
                iArr13[0] = i69;
                int i70 = iArr3[i68];
                iArr13[1] = i70;
                int i71 = iArr4[i68];
                iArr13[2] = i71;
                int i72 = i55 + i69;
                int i73 = i56 + i70;
                int i74 = i57 + i71;
                i49 = i62 + i72;
                i50 = i63 + i73;
                i51 = i64 + i74;
                i61 = (i61 + 1) % 17;
                int[] iArr14 = iArr7[i61];
                int i75 = iArr14[0];
                i52 = i65 + i75;
                int i76 = iArr14[1];
                i53 = i66 + i76;
                int i77 = iArr14[2];
                i54 = i67 + i77;
                i55 = i72 - i75;
                i56 = i73 - i76;
                i57 = i74 - i77;
                i59 += width2;
                i60++;
                iArr6 = iArr6;
            }
            i46++;
            bitmapCreateScaledBitmap = bitmap2;
            iArr5 = iArr11;
        }
        Bitmap bitmap3 = bitmapCreateScaledBitmap;
        bitmap3.setPixels(iArr, 0, width2, 0, 0, width2, height2);
        return bitmap3;
    }
}
