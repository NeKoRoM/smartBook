package androidx.compose.p005ui.node;

import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.compose.ui.node.d */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC1643d {
    static {
        Owner.Companion companion = Owner.INSTANCE;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ OwnedLayer m20757a(Owner owner, Function2 function2, Function0 function0, GraphicsLayer graphicsLayer, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLayer");
        }
        if ((i3 & 4) != 0) {
            graphicsLayer = null;
        }
        return owner.mo20686f(function2, function0, graphicsLayer);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m20758b(Owner owner, LayoutNode layoutNode, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forceMeasureTheSubtree");
        }
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        owner.mo20694v(layoutNode, z2);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m20759c(Owner owner, boolean z2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: measureAndLayout");
        }
        if ((i3 & 1) != 0) {
            z2 = true;
        }
        owner.mo20682a(z2);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m20760d(Owner owner, LayoutNode layoutNode, boolean z2, boolean z3, boolean z4, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestMeasure");
        }
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        if ((i3 & 4) != 0) {
            z3 = false;
        }
        if ((i3 & 8) != 0) {
            z4 = true;
        }
        owner.mo20689l(layoutNode, z2, z3, z4);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m20761e(Owner owner, LayoutNode layoutNode, boolean z2, boolean z3, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestRelayout");
        }
        if ((i3 & 2) != 0) {
            z2 = false;
        }
        if ((i3 & 4) != 0) {
            z3 = false;
        }
        owner.mo20691s(layoutNode, z2, z3);
    }
}
