package androidx.compose.p005ui.layout;

import androidx.compose.p005ui.geometry.Rect;

/* JADX INFO: renamed from: androidx.compose.ui.layout.a */
/* JADX INFO: loaded from: classes11.dex */
public abstract /* synthetic */ class AbstractC1623a {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Rect m19861a(LayoutCoordinates layoutCoordinates, LayoutCoordinates layoutCoordinates2, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: localBoundingBoxOf");
        }
        if ((i3 & 2) != 0) {
            z2 = true;
        }
        return layoutCoordinates.mo19655y(layoutCoordinates2, z2);
    }
}
