package com.bytedance.sdk.component.p138wN.p140tN.p141Sg;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes10.dex */
public class YFl {
    private int AlY;
    private final int DSW;
    private final int NjR = 3840;

    /* JADX INFO: renamed from: nc */
    private final int f64820nc = 104857600;
    private final ImageView.ScaleType qsH;

    /* JADX INFO: renamed from: tN */
    private final Bitmap.Config f64821tN;

    /* JADX INFO: renamed from: vc */
    private final int f64822vc;

    /* JADX INFO: renamed from: wN */
    private int f64823wN;
    public static final ImageView.ScaleType YFl = ImageView.ScaleType.CENTER_INSIDE;

    /* JADX INFO: renamed from: Sg */
    public static final Bitmap.Config f64819Sg = Bitmap.Config.ARGB_4444;

    public YFl(int i3, int i4, ImageView.ScaleType scaleType, Bitmap.Config config, int i5, int i6) {
        this.f64821tN = config;
        this.AlY = i3;
        this.f64823wN = i4;
        this.qsH = scaleType;
        this.f64822vc = i5;
        this.DSW = i6;
        YFl(i3, i4);
    }

    static int YFl(int i3, int i4, int i5, int i6, int i7, int i8) {
        double dMin = Math.min(((double) i3) / ((double) i5), ((double) i4) / ((double) i6));
        if (i7 > 0 && i8 > 0) {
            dMin = Math.max(dMin, Math.min(((double) Math.max(i3, i4)) / ((double) Math.max(i7, i8)), ((double) Math.min(i3, i4)) / ((double) Math.min(i7, i8))));
        }
        float f3 = 1.0f;
        while (true) {
            float f4 = 2.0f * f3;
            if (f4 > dMin) {
                return (int) f3;
            }
            f3 = f4;
        }
    }

    private static int YFl(int i3, int i4, int i5, int i6, ImageView.ScaleType scaleType) {
        if (i3 == 0 && i4 == 0) {
            return i5;
        }
        if (scaleType == ImageView.ScaleType.FIT_XY) {
            return i3 == 0 ? i5 : i3;
        }
        if (i3 == 0) {
            return (int) (((double) i5) * (((double) i4) / ((double) i6)));
        }
        if (i4 == 0) {
            return i3;
        }
        double d3 = ((double) i6) / ((double) i5);
        if (scaleType == ImageView.ScaleType.CENTER_CROP) {
            double d4 = i4;
            return ((double) i3) * d3 < d4 ? (int) (d4 / d3) : i3;
        }
        double d5 = i4;
        return ((double) i3) * d3 > d5 ? (int) (d5 / d3) : i3;
    }

    private void YFl(int i3, int i4) {
        if (i3 > 3840 && i4 > 3840) {
            if (i3 > i4) {
                this.AlY = 3840;
                this.f64823wN = (i4 * 3840) / i3;
                return;
            } else {
                this.AlY = (i3 * 3840) / i4;
                this.f64823wN = 3840;
                return;
            }
        }
        if (i3 > 3840) {
            this.AlY = 3840;
            this.f64823wN = (i4 * 3840) / i3;
        } else if (i4 > 3840) {
            this.AlY = (i3 * 3840) / i4;
            this.f64823wN = 3840;
        }
    }

    public Bitmap YFl(byte[] bArr) {
        Bitmap bitmapDecodeByteArray;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.AlY == 0 && this.f64823wN == 0) {
            options.inPreferredConfig = this.f64821tN;
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i3 = options.outWidth;
            int i4 = options.outHeight;
            int iYFl = YFl(this.AlY, this.f64823wN, i3, i4, this.qsH);
            int iYFl2 = YFl(this.f64823wN, this.AlY, i4, i3, this.qsH);
            options.inJustDecodeBounds = false;
            options.inSampleSize = YFl(i3, i4, iYFl, iYFl2, this.f64822vc, this.DSW);
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (bitmapDecodeByteArray != null && (bitmapDecodeByteArray.getWidth() > iYFl || bitmapDecodeByteArray.getHeight() > iYFl2)) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, iYFl, iYFl2, true);
                if (bitmapCreateScaledBitmap != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                bitmapDecodeByteArray = bitmapCreateScaledBitmap;
            }
        }
        if (bitmapDecodeByteArray != null && bitmapDecodeByteArray.getByteCount() > 104857600) {
            int width = bitmapDecodeByteArray.getWidth() / 2;
            int height = bitmapDecodeByteArray.getHeight() / 2;
            if (width > 0 && height > 0) {
                Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmapDecodeByteArray, width, height, true);
                if (bitmapCreateScaledBitmap2 != bitmapDecodeByteArray) {
                    bitmapDecodeByteArray.recycle();
                }
                return bitmapCreateScaledBitmap2;
            }
        }
        return bitmapDecodeByteArray;
    }
}
