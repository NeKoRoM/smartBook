package com.facebook.ads.redexgen.core;

import android.graphics.Bitmap;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.util.image.thirdparty.JavaBlurProcess;
import java.util.ArrayList;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vf */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8979Vf {
    public static String[] A00 = {"GWFI2aEH9IwS9jlAmW7GhK1fzlhYxOYr", "8RR4W", "CWkLBEDZ3ckMIO6tTC6BOoN3cIPuPWQc", "H5jmeoVh4LyksNQ25zvZiIvxmGmhytkO", "GsHsqvgNRqvbvAJVDBzizJhfh8WArm0A", "4fKWUv5SQTvzMYF7waz6SD9Pf2i1NBM9", "aULd2mQrGZaata6Wu7225", "sYPqpaaM0HqFzSjGFkcoBixd8ZNH3dn1"};
    public static final short[] A02 = {512, 512, 456, 512, 328, 456, 335, 512, 405, 328, 271, 456, 388, 335, 292, 512, 454, 405, 364, 328, 298, 271, 496, 456, 420, 388, 360, 335, 312, 292, 273, 512, 482, 454, 428, 405, 383, 364, 345, 328, 312, 298, 284, 271, 259, 496, 475, 456, 437, 420, 404, 388, 374, 360, 347, 335, 323, 312, 302, 292, 282, 273, 265, 512, 497, 482, 468, 454, 441, 428, 417, 405, 394, 383, 373, 364, 354, 345, 337, 328, 320, 312, 305, 298, 291, 284, 278, 271, 265, 259, 507, 496, 485, 475, 465, 456, 446, 437, 428, 420, 412, 404, 396, 388, 381, 374, 367, 360, 354, 347, 341, 335, 329, 323, 318, 312, 307, 302, 297, 292, 287, 282, 278, 273, 269, 265, 261, 512, 505, 497, 489, 482, 475, 468, 461, 454, 447, 441, 435, 428, 422, 417, 411, 405, 399, 394, 389, 383, 378, 373, 368, 364, 359, 354, 350, 345, 341, 337, 332, 328, 324, 320, 316, 312, 309, 305, 301, 298, 294, 291, 287, 284, 281, 278, 274, 271, 268, 265, 262, 259, 257, 507, 501, 496, 491, 485, 480, 475, 470, 465, 460, 456, 451, 446, 442, 437, 433, 428, 424, 420, 416, 412, 408, 404, 400, 396, 392, 388, 385, 381, 377, 374, 370, 367, 363, 360, 357, 354, 350, 347, 344, 341, 338, 335, 332, 329, 326, 323, 320, 318, 315, 312, 310, 307, 304, 302, 299, 297, 294, 292, 289, 287, 285, 282, 280, 278, 275, 273, 271, 269, 267, 265, 263, 261, 259};
    public static final byte[] A01 = {9, Ascii.f52493VT, Ascii.f52482FF, Ascii.f52480CR, Ascii.f52480CR, Ascii.f52490SO, Ascii.f52490SO, Ascii.f52489SI, Ascii.f52489SI, Ascii.f52489SI, Ascii.f52489SI, Ascii.DLE, Ascii.DLE, Ascii.DLE, Ascii.DLE, 17, 17, 17, 17, 17, 17, 17, Ascii.DC2, Ascii.DC2, Ascii.DC2, Ascii.DC2, Ascii.DC2, Ascii.DC2, Ascii.DC2, Ascii.DC2, Ascii.DC2, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, 19, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.DC4, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.NAK, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.ETB, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN, Ascii.CAN};

    public static void A00(int[] iArr, int i3, int minY, int minX, int i4, int i5, int i6) {
        int stack_start = i3 - 1;
        int i7 = minY - 1;
        int stack_start2 = (minX * 2) + 1;
        short s2 = A02[minX];
        byte b3 = A01[minX];
        int[] iArr2 = new int[stack_start2];
        long j3 = 0;
        if (i6 == 1) {
            int maxY = (i5 * minY) / i4;
            int i8 = ((i5 + 1) * minY) / i4;
            while (maxY < i8) {
                long j4 = j3;
                String[] strArr = A00;
                if (strArr[0].charAt(0) == strArr[4].charAt(0)) {
                    A00[7] = "PfdY9h9ksw7pIrLHvaMDkidEUsYS2xix";
                    long j5 = j3;
                    long j6 = j3;
                    long j7 = j3;
                    long j8 = j3;
                    long j9 = j3;
                    long j10 = j3;
                    long j11 = j3;
                    int hm = i3 * maxY;
                    for (int i9 = 0; i9 <= minX; i9++) {
                        iArr2[i9] = iArr[hm];
                        j11 += (long) (((iArr[hm] >>> 16) & 255) * (i9 + 1));
                        j10 += (long) (((iArr[hm] >>> 8) & 255) * (i9 + 1));
                        j9 += (long) ((iArr[hm] & 255) * (i9 + 1));
                        j5 += (long) ((iArr[hm] >>> 16) & 255);
                        j4 += (long) ((iArr[hm] >>> 8) & 255);
                        j3 += (long) (iArr[hm] & 255);
                    }
                    for (int i10 = 1; i10 <= minX; i10++) {
                        if (i10 <= stack_start) {
                            hm++;
                        }
                        iArr2[i10 + minX] = iArr[hm];
                        j11 += (long) (((iArr[hm] >>> 16) & 255) * ((minX + 1) - i10));
                        j10 += (long) (((iArr[hm] >>> 8) & 255) * ((minX + 1) - i10));
                        j9 += (long) ((iArr[hm] & 255) * ((minX + 1) - i10));
                        j8 += (long) ((iArr[hm] >>> 16) & 255);
                        j7 += (long) ((iArr[hm] >>> 8) & 255);
                        j6 += (long) (iArr[hm] & 255);
                    }
                    int i11 = minX;
                    int i12 = minX;
                    if (i12 > stack_start) {
                        i12 = stack_start;
                    }
                    int i13 = (maxY * i3) + i12;
                    int i14 = maxY * i3;
                    for (int i15 = 0; i15 < i3; i15++) {
                        iArr[i14] = (int) (((long) (iArr[i14] & (-16777216))) | ((((((long) s2) * j11) >>> b3) & 255) << 16) | ((((((long) s2) * j10) >>> b3) & 255) << 8) | (((((long) s2) * j9) >>> b3) & 255));
                        i14++;
                        long j12 = j11 - j5;
                        long j13 = j10 - j4;
                        long j14 = j9 - j3;
                        int i16 = (i11 + stack_start2) - minX;
                        if (i16 >= stack_start2) {
                            i16 -= stack_start2;
                        }
                        long j15 = j5 - ((long) ((iArr2[i16] >>> 16) & 255));
                        long j16 = j4 - ((long) ((iArr2[i16] >>> 8) & 255));
                        long j17 = j3 - ((long) (iArr2[i16] & 255));
                        int stack_i = i12;
                        if (stack_i < stack_start) {
                            i13++;
                            i12++;
                        }
                        iArr2[i16] = iArr[i13];
                        long j18 = j8 + ((long) ((iArr[i13] >>> 16) & 255));
                        long j19 = j7 + ((long) ((iArr[i13] >>> 8) & 255));
                        long j20 = j6 + ((long) (iArr[i13] & 255));
                        j11 = j12 + j18;
                        j10 = j13 + j19;
                        j9 = j14 + j20;
                        int i17 = i11 + 1;
                        if (i17 >= stack_start2) {
                            i17 = 0;
                        }
                        int stack_i2 = iArr2[i17];
                        i11 = i17;
                        j5 = j15 + ((long) ((stack_i2 >>> 16) & 255));
                        int stack_i3 = iArr2[i17];
                        long j21 = (stack_i3 >>> 8) & 255;
                        if (A00[1].length() == 5) {
                            String[] strArr2 = A00;
                            strArr2[0] = "Gs6cp7XtkyimKPtddkds3pD39xD98rye";
                            strArr2[4] = "GzHB2OA1jqluXk2iMzoyOJbysCDiG3Ta";
                            j4 = j16 + j21;
                            int stack_i4 = iArr2[i17];
                            j3 = j17 + ((long) (stack_i4 & 255));
                            int stack_i5 = iArr2[i17];
                            j8 = j18 - ((long) ((stack_i5 >>> 16) & 255));
                            int stack_i6 = iArr2[i17];
                            j7 = j19 - ((long) ((stack_i6 >>> 8) & 255));
                            int stack_i7 = iArr2[i17];
                            j6 = j20 - ((long) (stack_i7 & 255));
                        }
                    }
                    maxY++;
                    j3 = 0;
                }
            }
            return;
        }
        if (i6 == 2) {
            int i18 = (i5 * i3) / i4;
            int i19 = ((i5 + 1) * i3) / i4;
            while (maxX < i19) {
                long j22 = 0;
                long j23 = 0;
                long j24 = 0;
                long j25 = 0;
                long j26 = 0;
                long j27 = 0;
                long j28 = 0;
                long j29 = 0;
                long j30 = 0;
                int i20 = i18;
                for (int i21 = 0; i21 <= minX; i21++) {
                    iArr2[i21] = iArr[i20];
                    int maxX = i21 + 1;
                    j30 += (long) (((iArr[i20] >>> 16) & 255) * maxX);
                    j29 += (long) (((iArr[i20] >>> 8) & 255) * (i21 + 1));
                    j28 += (long) ((iArr[i20] & 255) * (i21 + 1));
                    j24 += (long) ((iArr[i20] >>> 16) & 255);
                    j23 += (long) ((iArr[i20] >>> 8) & 255);
                    j22 += (long) (iArr[i20] & 255);
                }
                int i22 = 1;
                while (i22 <= minX) {
                    if (i22 <= i7) {
                        i20 += i3;
                    }
                    int stack_i8 = i22 + minX;
                    iArr2[stack_i8] = iArr[i20];
                    int stack_i9 = minX + 1;
                    j30 += (long) (((iArr[i20] >>> 16) & 255) * (stack_i9 - i22));
                    int stack_i10 = minX + 1;
                    j29 += (long) (((iArr[i20] >>> 8) & 255) * (stack_i10 - i22));
                    int stack_i11 = minX + 1;
                    j28 += (long) ((iArr[i20] & 255) * (stack_i11 - i22));
                    j27 += (long) ((iArr[i20] >>> 16) & 255);
                    long j31 = (iArr[i20] >>> 8) & 255;
                    int hm2 = A00[7].charAt(21);
                    if (hm2 != 105) {
                        j26 += j31;
                        j25 += (long) (iArr[i20] & 255);
                        i22++;
                    } else {
                        String[] strArr3 = A00;
                        strArr3[0] = "GE7urBSjjLMQkFl7rA6N87J3ehhA8Hz6";
                        strArr3[4] = "GOWeQyuTSoYbh2z5UHQkrSxrHOD9hfFJ";
                        j26 += j31;
                        j25 += (long) (iArr[i20] & 255);
                        i22++;
                    }
                }
                int hm3 = minX;
                int i23 = minX;
                if (i23 > i7) {
                    i23 = i7;
                }
                int i24 = (i23 * i3) + i18;
                int i25 = i18;
                int i26 = 0;
                while (true) {
                    String[] strArr4 = A00;
                    String str = strArr4[0];
                    String str2 = strArr4[4];
                    int sp = str.charAt(0);
                    int y2 = str2.charAt(0);
                    if (sp == y2) {
                        A00[6] = "1bwVAFoQI5Ok5WJFtwrUe";
                        int sp2 = i26;
                        if (sp2 < minY) {
                            int i27 = iArr[i25];
                            int sp3 = A00[7].charAt(21);
                            if (sp3 != 105) {
                                throw new RuntimeException();
                            }
                            String[] strArr5 = A00;
                            strArr5[0] = "GGduL95yG2tM0AFXVNzOOayl6jJ8thFl";
                            strArr5[4] = "GuBrpivSQbykanIV4Dv04bmlZ4tKSmwR";
                            int y3 = (int) (((long) (i27 & (-16777216))) | ((((((long) s2) * j30) >>> b3) & 255) << 16) | ((((((long) s2) * j29) >>> b3) & 255) << 8) | (((((long) s2) * j28) >>> b3) & 255));
                            iArr[i25] = y3;
                            i25 += i3;
                            long j32 = j30 - j24;
                            long j33 = j29 - j23;
                            long j34 = j28 - j22;
                            int stack_start3 = (hm3 + stack_start2) - minX;
                            if (stack_start3 >= stack_start2) {
                                stack_start3 -= stack_start2;
                            }
                            int y4 = iArr2[stack_start3];
                            long j35 = j24 - ((long) ((y4 >>> 16) & 255));
                            int y5 = iArr2[stack_start3];
                            long j36 = j23 - ((long) ((y5 >>> 8) & 255));
                            int y6 = iArr2[stack_start3];
                            long j37 = j22 - ((long) (y6 & 255));
                            int sp4 = i23;
                            if (sp4 < i7) {
                                i24 += i3;
                                i23++;
                            }
                            int y7 = iArr[i24];
                            iArr2[stack_start3] = y7;
                            int y8 = iArr[i24];
                            long j38 = j27 + ((long) ((y8 >>> 16) & 255));
                            int y9 = iArr[i24];
                            long j39 = j26 + ((long) ((y9 >>> 8) & 255));
                            int y10 = iArr[i24];
                            long j40 = j25 + ((long) (y10 & 255));
                            j30 = j32 + j38;
                            j29 = j33 + j39;
                            j28 = j34 + j40;
                            hm3++;
                            if (hm3 >= stack_start2) {
                                hm3 = 0;
                            }
                            int y11 = iArr2[hm3];
                            j24 = j35 + ((long) ((y11 >>> 16) & 255));
                            int y12 = iArr2[hm3];
                            j23 = j36 + ((long) ((y12 >>> 8) & 255));
                            int y13 = iArr2[hm3];
                            j22 = j37 + ((long) (y13 & 255));
                            int y14 = iArr2[hm3];
                            j27 = j38 - ((long) ((y14 >>> 16) & 255));
                            int y15 = iArr2[hm3];
                            j26 = j39 - ((long) ((y15 >>> 8) & 255));
                            int y16 = iArr2[hm3];
                            j25 = j40 - ((long) (y16 & 255));
                            i26++;
                        }
                    }
                }
                i18++;
            }
            return;
        }
        return;
        throw new RuntimeException();
    }

    @Nullable
    public final Bitmap A02(Bitmap bitmap, float f3) {
        int w2 = bitmap.getWidth();
        int h3 = bitmap.getHeight();
        try {
            int[] iArr = new int[w2 * h3];
            bitmap.getPixels(iArr, 0, w2, 0, 0, w2, h3);
            int i3 = AbstractC8396ME.A00;
            ArrayList arrayList = new ArrayList(i3);
            ArrayList<JavaBlurProcess.BlurTask> vertical = new ArrayList<>(i3);
            for (int i4 = 0; i4 < i3; i4++) {
                int h4 = h3;
                int cores = i4;
                arrayList.add(new CallableC8395MD(iArr, w2, h4, (int) f3, i3, cores, 1));
                h3 = h4;
                int cores2 = i4;
                vertical.add(new CallableC8395MD(iArr, w2, h3, (int) f3, i3, cores2, 2));
            }
            try {
                AbstractC8396ME.A01.invokeAll(arrayList);
                try {
                    AbstractC8396ME.A01.invokeAll(vertical);
                    try {
                        return Bitmap.createBitmap(iArr, w2, h3, Bitmap.Config.ARGB_8888);
                    } catch (OutOfMemoryError unused) {
                        return null;
                    }
                } catch (InterruptedException unused2) {
                    String[] strArr = A00;
                    if (strArr[0].charAt(0) != strArr[4].charAt(0)) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A00;
                    strArr2[0] = "GYxXddv1X7Qsu4uKyRk7X4E4VL4ApWq6";
                    strArr2[4] = "GxDga6TmLrnNDJa4WhYbU4AfHiRAiIT6";
                    return null;
                }
            } catch (InterruptedException unused3) {
                return null;
            }
        } catch (OutOfMemoryError unused4) {
            return null;
        }
    }
}
