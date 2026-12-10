package androidx.compose.p005ui.graphics;

import androidx.compose.p005ui.geometry.Rect;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.p0 */
/* JADX INFO: loaded from: classes14.dex */
public abstract /* synthetic */ class AbstractC1562p0 {
    /* JADX INFO: renamed from: a */
    public static void m18737a(Canvas canvas, Rect rect, int i3) {
        canvas.mo17553a(rect.m17496o(), rect.m17499r(), rect.m17497p(), rect.m17490i(), i3);
    }

    /* JADX INFO: renamed from: b */
    public static void m18738b(Canvas canvas, Rect rect, Paint paint) {
        canvas.mo17565n(rect.m17496o(), rect.m17499r(), rect.m17497p(), rect.m17490i(), paint);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m18739c(Canvas canvas, Path path, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E");
        }
        if ((i4 & 2) != 0) {
            i3 = ClipOp.INSTANCE.m17814b();
        }
        canvas.mo17555d(path, i3);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m18740d(Canvas canvas, float f3, float f4, float f5, float f6, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-N_I0leg");
        }
        if ((i4 & 16) != 0) {
            i3 = ClipOp.INSTANCE.m17814b();
        }
        canvas.mo17553a(f3, f4, f5, f6, i3);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m18741e(Canvas canvas, Rect rect, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-mtrdD-E");
        }
        if ((i4 & 2) != 0) {
            i3 = ClipOp.INSTANCE.m17814b();
        }
        canvas.mo17562k(rect, i3);
    }
}
