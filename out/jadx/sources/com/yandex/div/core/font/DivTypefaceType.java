package com.yandex.div.core.font;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes3.dex */
public enum DivTypefaceType {
    REGULAR,
    MEDIUM,
    BOLD,
    LIGHT;

    /* JADX INFO: renamed from: com.yandex.div.core.font.DivTypefaceType$1 */
    /* JADX INFO: loaded from: classes.dex */
    static /* synthetic */ class C188851 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f132181a;

        static {
            int[] iArr = new int[DivTypefaceType.values().length];
            f132181a = iArr;
            try {
                iArr[DivTypefaceType.BOLD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f132181a[DivTypefaceType.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f132181a[DivTypefaceType.LIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public Typeface m120511b(DivTypefaceProvider divTypefaceProvider) {
        int i3 = C188851.f132181a[ordinal()];
        if (i3 == 1) {
            return divTypefaceProvider.getBold();
        }
        if (i3 != 2) {
            return i3 != 3 ? divTypefaceProvider.getRegular() : divTypefaceProvider.getLight();
        }
        return divTypefaceProvider.getMedium();
    }
}
