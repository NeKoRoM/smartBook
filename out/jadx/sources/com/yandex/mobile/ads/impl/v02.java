package com.yandex.mobile.ads.impl;

import android.content.res.Resources;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes3.dex */
public final class v02 {
    /* JADX INFO: renamed from: a */
    public static final int m141807a(int i3) {
        return i3 >= 0 ? MathKt.m151831d(i3 / Resources.getSystem().getDisplayMetrics().density) : i3;
    }
}
