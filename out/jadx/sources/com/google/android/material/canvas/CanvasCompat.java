package com.google.android.material.canvas;

import android.graphics.Canvas;
import android.os.Build;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes8.dex */
@RestrictTo
public class CanvasCompat {

    /* JADX INFO: loaded from: classes4.dex */
    public interface CanvasOperation {
        /* JADX INFO: renamed from: a */
        void mo75372a(Canvas canvas);
    }

    /* JADX INFO: renamed from: a */
    public static int m75371a(Canvas canvas, float f3, float f4, float f5, float f6, int i3) {
        return Build.VERSION.SDK_INT > 21 ? canvas.saveLayerAlpha(f3, f4, f5, f6, i3) : canvas.saveLayerAlpha(f3, f4, f5, f6, i3, 31);
    }
}
