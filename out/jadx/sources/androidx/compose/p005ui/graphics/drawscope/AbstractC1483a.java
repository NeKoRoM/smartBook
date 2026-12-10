package androidx.compose.p005ui.graphics.drawscope;

import androidx.compose.p005ui.graphics.ClipOp;
import androidx.compose.p005ui.graphics.Path;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.drawscope.a */
/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class AbstractC1483a {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m18487a(DrawTransform drawTransform, Path path, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E");
        }
        if ((i4 & 2) != 0) {
            i3 = ClipOp.INSTANCE.m17814b();
        }
        drawTransform.mo18452d(path, i3);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m18488b(DrawTransform drawTransform, float f3, float f4, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: translate");
        }
        if ((i3 & 1) != 0) {
            f3 = 0.0f;
        }
        if ((i3 & 2) != 0) {
            f4 = 0.0f;
        }
        drawTransform.mo18450b(f3, f4);
    }
}
