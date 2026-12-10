package com.airbnb.lottie.animation;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import com.airbnb.lottie.utils.MiscUtils;

/* JADX INFO: loaded from: classes14.dex */
public class LPaint extends Paint {
    public LPaint() {
    }

    public LPaint(int i3) {
        super(i3);
    }

    public LPaint(int i3, PorterDuff.Mode mode) {
        super(i3);
        setXfermode(new PorterDuffXfermode(mode));
    }

    public LPaint(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i3) {
        if (Build.VERSION.SDK_INT >= 30) {
            super.setAlpha(MiscUtils.m44337c(i3, 0, 255));
        } else {
            setColor((MiscUtils.m44337c(i3, 0, 255) << 24) | (getColor() & 16777215));
        }
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
    }
}
