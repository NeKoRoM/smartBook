package com.github.lzyzsd.circleprogress;

import android.content.res.Resources;

/* JADX INFO: loaded from: classes12.dex */
public final class Utils {
    /* JADX INFO: renamed from: a */
    public static float m66568a(Resources resources, float f3) {
        return (f3 * resources.getDisplayMetrics().density) + 0.5f;
    }

    /* JADX INFO: renamed from: b */
    public static float m66569b(Resources resources, float f3) {
        return f3 * resources.getDisplayMetrics().scaledDensity;
    }
}
