package com.google.android.material.internal;

/* JADX INFO: loaded from: classes13.dex */
final class FadeThroughUtils {
    /* JADX INFO: renamed from: a */
    static void m76889a(float f3, float[] fArr) {
        if (f3 <= 0.5f) {
            fArr[0] = 1.0f - (f3 * 2.0f);
            fArr[1] = 0.0f;
        } else {
            fArr[0] = 0.0f;
            fArr[1] = (f3 * 2.0f) - 1.0f;
        }
    }
}
