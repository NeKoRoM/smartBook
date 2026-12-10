package androidx.constraintlayout.compose;

import androidx.compose.p005ui.unit.C1840Dp;

/* JADX INFO: renamed from: androidx.constraintlayout.compose.d */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC1893d {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m24361a(HorizontalAnchorable horizontalAnchorable, ConstraintLayoutBaseScope.HorizontalAnchor horizontalAnchor, float f3, float f4, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: linkTo-VpY3zN4");
        }
        if ((i3 & 2) != 0) {
            f3 = C1840Dp.m23553h(0);
        }
        if ((i3 & 4) != 0) {
            f4 = C1840Dp.m23553h(0);
        }
        horizontalAnchorable.mo23950a(horizontalAnchor, f3, f4);
    }
}
