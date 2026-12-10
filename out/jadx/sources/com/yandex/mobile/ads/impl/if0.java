package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class if0 extends kj1<Bitmap> {

    /* JADX INFO: renamed from: y */
    private static final Object f153753y = new Object();

    /* JADX INFO: renamed from: s */
    private final Object f153754s;

    /* JADX INFO: renamed from: t */
    @Nullable
    @GuardedBy
    private kk1.InterfaceC21939b<Bitmap> f153755t;

    /* JADX INFO: renamed from: u */
    private final Bitmap.Config f153756u;

    /* JADX INFO: renamed from: v */
    private final int f153757v;

    /* JADX INFO: renamed from: w */
    private final int f153758w;

    /* JADX INFO: renamed from: x */
    private final ImageView.ScaleType f153759x;

    public if0(String str, kk1.InterfaceC21939b<Bitmap> interfaceC21939b, int i3, int i4, ImageView.ScaleType scaleType, Bitmap.Config config, @Nullable kk1.InterfaceC21938a interfaceC21938a) {
        super(0, str, interfaceC21938a);
        this.f153754s = new Object();
        m138242a(new C22468sx(2.0f, 1000, 2));
        this.f153755t = interfaceC21939b;
        this.f153756u = config;
        this.f153757v = i3;
        this.f153758w = i4;
        this.f153759x = scaleType;
    }

    /* JADX INFO: renamed from: a */
    private static int m137437a(int i3, int i4, int i5, int i6, ImageView.ScaleType scaleType) {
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

    /* JADX INFO: renamed from: b */
    private kk1<Bitmap> m137438b(d71 d71Var) {
        Bitmap bitmapDecodeByteArray;
        byte[] bArr = d71Var.f151317b;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.f153757v == 0 && this.f153758w == 0) {
            options.inPreferredConfig = this.f153756u;
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i3 = options.outWidth;
            int i4 = options.outHeight;
            int iM137437a = m137437a(this.f153757v, this.f153758w, i3, i4, this.f153759x);
            int iM137437a2 = m137437a(this.f153758w, this.f153757v, i4, i3, this.f153759x);
            options.inJustDecodeBounds = false;
            float f3 = 1.0f;
            while (true) {
                float f4 = 2.0f * f3;
                if (f4 > Math.min(((double) i3) / ((double) iM137437a), ((double) i4) / ((double) iM137437a2))) {
                    break;
                }
                f3 = f4;
            }
            options.inSampleSize = (int) f3;
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (bitmapDecodeByteArray != null && (bitmapDecodeByteArray.getWidth() > iM137437a || bitmapDecodeByteArray.getHeight() > iM137437a2)) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, iM137437a, iM137437a2, true);
                bitmapDecodeByteArray.recycle();
                bitmapDecodeByteArray = bitmapCreateScaledBitmap;
            }
        }
        return bitmapDecodeByteArray == null ? kk1.m138270a(new fa1(d71Var)) : kk1.m138271a(bitmapDecodeByteArray, sd0.m140693a(d71Var));
    }

    @Override // com.yandex.mobile.ads.impl.kj1
    /* JADX INFO: renamed from: a */
    protected final kk1<Bitmap> mo134636a(d71 d71Var) {
        kk1<Bitmap> kk1VarM137438b;
        synchronized (f153753y) {
            try {
                try {
                    kk1VarM137438b = m137438b(d71Var);
                } catch (OutOfMemoryError e3) {
                    Object[] objArr = {Integer.valueOf(d71Var.f151317b.length), mo138256l()};
                    boolean z2 = ta2.f158706a;
                    dl0.m135497b(objArr);
                    return kk1.m138270a(new fa1(e3));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return kk1VarM137438b;
    }

    @Override // com.yandex.mobile.ads.impl.kj1
    /* JADX INFO: renamed from: a */
    public final void mo134637a() {
        super.mo134637a();
        synchronized (this.f153754s) {
            this.f153755t = null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.kj1
    /* JADX INFO: renamed from: a */
    protected final void mo134638a(Bitmap bitmap) {
        kk1.InterfaceC21939b<Bitmap> interfaceC21939b;
        Bitmap bitmap2 = bitmap;
        synchronized (this.f153754s) {
            interfaceC21939b = this.f153755t;
        }
        if (interfaceC21939b != null) {
            interfaceC21939b.mo133680a(bitmap2);
        }
    }

    @Override // com.yandex.mobile.ads.impl.kj1
    /* JADX INFO: renamed from: g */
    public final int mo137439g() {
        return 1;
    }
}
