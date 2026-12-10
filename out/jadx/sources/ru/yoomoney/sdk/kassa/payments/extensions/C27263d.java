package ru.yoomoney.sdk.kassa.payments.extensions;

import androidx.core.graphics.ColorUtils;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.extensions.d */
/* JADX INFO: loaded from: classes14.dex */
public final class C27263d {
    /* JADX INFO: renamed from: a */
    public static final int m166997a(int i3) {
        float[] fArr = new float[3];
        ColorUtils.m27080g(i3, fArr);
        float f3 = fArr[2];
        if (f3 > 0.8d) {
            fArr[2] = f3 - 0.15f;
        } else {
            fArr[2] = f3 + 0.15f;
        }
        return ColorUtils.m27074a(fArr);
    }
}
