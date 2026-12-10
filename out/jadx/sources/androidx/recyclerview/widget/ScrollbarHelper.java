package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
class ScrollbarHelper {
    /* JADX INFO: renamed from: a */
    static int m40131a(RecyclerView.State state, OrientationHelper orientationHelper, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z2) {
        if (layoutManager.getChildCount() == 0 || state.m40113b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z2) {
            return Math.abs(layoutManager.getPosition(view) - layoutManager.getPosition(view2)) + 1;
        }
        return Math.min(orientationHelper.mo39981o(), orientationHelper.mo39970d(view2) - orientationHelper.mo39973g(view));
    }

    /* JADX INFO: renamed from: b */
    static int m40132b(RecyclerView.State state, OrientationHelper orientationHelper, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z2, boolean z3) {
        if (layoutManager.getChildCount() == 0 || state.m40113b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z3 ? Math.max(0, (state.m40113b() - Math.max(layoutManager.getPosition(view), layoutManager.getPosition(view2))) - 1) : Math.max(0, Math.min(layoutManager.getPosition(view), layoutManager.getPosition(view2)));
        if (z2) {
            return Math.round((iMax * (Math.abs(orientationHelper.mo39970d(view2) - orientationHelper.mo39973g(view)) / (Math.abs(layoutManager.getPosition(view) - layoutManager.getPosition(view2)) + 1))) + (orientationHelper.mo39980n() - orientationHelper.mo39973g(view)));
        }
        return iMax;
    }

    /* JADX INFO: renamed from: c */
    static int m40133c(RecyclerView.State state, OrientationHelper orientationHelper, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z2) {
        if (layoutManager.getChildCount() == 0 || state.m40113b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z2) {
            return state.m40113b();
        }
        return (int) (((orientationHelper.mo39970d(view2) - orientationHelper.mo39973g(view)) / (Math.abs(layoutManager.getPosition(view) - layoutManager.getPosition(view2)) + 1)) * state.m40113b());
    }
}
