package androidx.compose.foundation.gestures;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.a */
/* JADX INFO: loaded from: classes10.dex */
public abstract /* synthetic */ class AbstractC0648a {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m4874a(AnchoredDragScope anchoredDragScope, float f3, float f4, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dragTo");
        }
        if ((i3 & 2) != 0) {
            f4 = 0.0f;
        }
        anchoredDragScope.mo4412a(f3, f4);
    }
}
