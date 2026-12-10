package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tj */
/* JADX INFO: loaded from: classes.dex */
public final class C22505tj {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static Bitmap m141107a(@NotNull Bitmap originalBitmap) {
        Intrinsics.m151744j(originalBitmap, "originalBitmap");
        try {
            return m141108b(originalBitmap);
        } catch (Throwable unused) {
            return originalBitmap;
        }
    }

    /* JADX INFO: renamed from: b */
    private static Bitmap m141108b(Bitmap bitmap) {
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, MathKt.m151831d(bitmap.getWidth() * 0.1f), MathKt.m151831d(bitmap.getHeight() * 0.1f), false);
        Intrinsics.m151743i(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        int i3 = 1;
        Bitmap bitmapCopy = bitmapCreateScaledBitmap.copy(bitmapCreateScaledBitmap.getConfig(), true);
        int width = bitmapCopy.getWidth();
        int height = bitmapCopy.getHeight();
        int i4 = width * height;
        int[] iArr = new int[i4];
        bitmapCopy.getPixels(iArr, 0, width, 0, 0, width, height);
        int i5 = width - 1;
        int i6 = height - 1;
        int[] iArr2 = new int[i4];
        int[] iArr3 = new int[i4];
        int[] iArr4 = new int[i4];
        int[] iArr5 = new int[RangesKt.m151903d(width, height)];
        int[] iArr6 = new int[1024];
        for (int i7 = 0; i7 < 1024; i7++) {
            iArr6[i7] = i7 / 4;
        }
        int[][] iArr7 = new int[3][];
        for (int i8 = 0; i8 < 3; i8++) {
            iArr7[i8] = new int[3];
        }
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i9 < height) {
            int i12 = -1;
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i12 <= i3) {
                Bitmap bitmap2 = bitmapCopy;
                int i22 = iArr[RangesKt.m151907h(i5, RangesKt.m151903d(i12, 0)) + i10];
                int i23 = i12 + 1;
                int[] iArr8 = iArr7[i23];
                iArr8[0] = (i22 & 16711680) >> 16;
                iArr8[1] = (i22 & 65280) >> 8;
                iArr8[2] = i22 & 255;
                int iAbs = 2 - StrictMath.abs(i12);
                int i24 = iArr8[0];
                i13 = (i24 * iAbs) + i13;
                int i25 = iArr8[1];
                i14 = (i25 * iAbs) + i14;
                int i26 = iArr8[2];
                i15 = (iAbs * i26) + i15;
                if (i12 > 0) {
                    i21 += i24;
                    i20 += i25;
                    i19 += i26;
                } else {
                    i18 += i24;
                    i17 += i25;
                    i16 += i26;
                }
                bitmapCopy = bitmap2;
                i12 = i23;
                i3 = 1;
            }
            Bitmap bitmap3 = bitmapCopy;
            int i27 = 0;
            int i28 = 1;
            while (i27 < width) {
                iArr2[i10] = iArr6[i13];
                iArr3[i10] = iArr6[i14];
                iArr4[i10] = iArr6[i15];
                int i29 = i13 - i18;
                int i30 = i14 - i17;
                int i31 = i15 - i16;
                int[] iArr9 = iArr7[(i28 + 2) % 3];
                int i32 = i18 - iArr9[0];
                int i33 = i17 - iArr9[1];
                int i34 = i16 - iArr9[2];
                if (i9 == 0) {
                    iArr5[i27] = Math.min(i27 + 2, i5);
                }
                int i35 = iArr[i11 + iArr5[i27]];
                int i36 = (i35 & 16711680) >> 16;
                iArr9[0] = i36;
                int i37 = (i35 & 65280) >> 8;
                iArr9[1] = i37;
                int i38 = i35 & 255;
                iArr9[2] = i38;
                int i39 = i21 + i36;
                int i40 = i20 + i37;
                int i41 = i19 + i38;
                i13 = i29 + i39;
                i14 = i30 + i40;
                i15 = i31 + i41;
                i28 = (i28 + 1) % 3;
                int[] iArr10 = iArr7[i28 % 3];
                int i42 = iArr10[0];
                i18 = i32 + i42;
                int i43 = iArr10[1];
                i17 = i33 + i43;
                int i44 = iArr10[2];
                i16 = i34 + i44;
                i21 = i39 - i42;
                i20 = i40 - i43;
                i19 = i41 - i44;
                i10++;
                i27++;
                iArr6 = iArr6;
            }
            i11 += width;
            i9++;
            bitmapCopy = bitmap3;
            i3 = 1;
        }
        Bitmap bitmap4 = bitmapCopy;
        int[] iArr11 = iArr6;
        int i45 = 0;
        while (i45 < width) {
            int i46 = width * (-1);
            int[] iArr12 = iArr5;
            int[] iArr13 = iArr;
            int i47 = 0;
            int i48 = 0;
            int i49 = 0;
            int i50 = 0;
            int i51 = -1;
            int i52 = 0;
            int i53 = 0;
            int i54 = 0;
            int i55 = 0;
            int i56 = 0;
            for (int i57 = 1; i51 <= i57; i57 = 1) {
                int iMax = Math.max(0, i46) + i45;
                int i58 = i51 + 1;
                int[] iArr14 = iArr7[i58];
                iArr14[0] = iArr2[iMax];
                iArr14[1] = iArr3[iMax];
                iArr14[2] = iArr4[iMax];
                int iAbs2 = 2 - StrictMath.abs(i51);
                i47 = (iArr2[iMax] * iAbs2) + i47;
                i48 = (iArr3[iMax] * iAbs2) + i48;
                i49 = (iArr4[iMax] * iAbs2) + i49;
                if (i51 > 0) {
                    i56 += iArr14[0];
                    i55 += iArr14[1];
                    i54 += iArr14[2];
                } else {
                    i53 += iArr14[0];
                    i52 += iArr14[1];
                    i50 += iArr14[2];
                }
                if (i51 < i6) {
                    i46 += width;
                }
                i51 = i58;
            }
            int i59 = i45;
            int i60 = 0;
            int i61 = 1;
            while (i60 < height) {
                iArr13[i59] = (iArr13[i59] & (-16777216)) | (iArr11[i47] << 16) | (iArr11[i48] << 8) | iArr11[i49];
                int i62 = i47 - i53;
                int i63 = i48 - i52;
                int i64 = i49 - i50;
                int[] iArr15 = iArr7[(i61 + 2) % 3];
                int i65 = i53 - iArr15[0];
                int i66 = i52 - iArr15[1];
                int i67 = i50 - iArr15[2];
                if (i45 == 0) {
                    iArr12[i60] = Math.min(i60 + 2, i6) * width;
                }
                int i68 = iArr12[i60] + i45;
                int i69 = iArr2[i68];
                iArr15[0] = i69;
                int i70 = iArr3[i68];
                iArr15[1] = i70;
                int i71 = iArr4[i68];
                iArr15[2] = i71;
                int i72 = i56 + i69;
                int i73 = i55 + i70;
                int i74 = i54 + i71;
                i47 = i62 + i72;
                i48 = i63 + i73;
                i49 = i64 + i74;
                i61 = (i61 + 1) % 3;
                int[] iArr16 = iArr7[i61];
                int i75 = iArr16[0];
                i53 = i65 + i75;
                int i76 = iArr16[1];
                i52 = i66 + i76;
                int i77 = iArr16[2];
                i50 = i67 + i77;
                i56 = i72 - i75;
                i55 = i73 - i76;
                i54 = i74 - i77;
                i59 += width;
                i60++;
                height = height;
            }
            i45++;
            iArr5 = iArr12;
            iArr = iArr13;
            height = height;
        }
        bitmap4.setPixels(iArr, 0, width, 0, 0, width, height);
        Intrinsics.m151741g(bitmap4);
        return bitmap4;
    }
}
