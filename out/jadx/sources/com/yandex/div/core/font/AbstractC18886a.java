package com.yandex.div.core.font;

import android.graphics.Typeface;

/* JADX INFO: renamed from: com.yandex.div.core.font.a */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class AbstractC18886a {
    /* JADX INFO: renamed from: a */
    public static Typeface m120512a(DivTypefaceProvider divTypefaceProvider) {
        return divTypefaceProvider.getRegular();
    }

    /* JADX INFO: renamed from: b */
    public static Typeface m120513b(DivTypefaceProvider divTypefaceProvider, int i3) {
        if (i3 >= 0 && i3 < 350) {
            return divTypefaceProvider.getLight();
        }
        if (i3 < 350 || i3 >= 450) {
            return (i3 < 450 || i3 >= 600) ? divTypefaceProvider.getBold() : divTypefaceProvider.getMedium();
        }
        return divTypefaceProvider.getRegular();
    }
}
