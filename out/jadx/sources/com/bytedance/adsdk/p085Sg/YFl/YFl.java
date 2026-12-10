package com.bytedance.adsdk.p085Sg.YFl;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import com.bytedance.adsdk.p085Sg.p091vc.C5771wN;

/* JADX INFO: loaded from: classes11.dex */
public class YFl extends Paint {
    public YFl() {
    }

    public YFl(int i3) {
        super(i3);
    }

    public YFl(int i3, PorterDuff.Mode mode) {
        super(i3);
        setXfermode(new PorterDuffXfermode(mode));
    }

    public YFl(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i3) {
        if (Build.VERSION.SDK_INT >= 29) {
            super.setAlpha(C5771wN.YFl(i3, 0, 255));
        } else {
            setColor((C5771wN.YFl(i3, 0, 255) << 24) | (getColor() & 16777215));
        }
    }

    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
    }
}
