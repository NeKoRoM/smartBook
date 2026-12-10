package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.expandable.ExpandableWidget;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.Behavior<View> {

    /* JADX INFO: renamed from: b */
    private int f85158b;

    public ExpandableBehavior() {
        this.f85158b = 0;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f85158b = 0;
    }

    /* JADX INFO: renamed from: L */
    private boolean m78681L(boolean z2) {
        if (!z2) {
            return this.f85158b == 1;
        }
        int i3 = this.f85158b;
        return i3 == 0 || i3 == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: M */
    protected ExpandableWidget m78682M(CoordinatorLayout coordinatorLayout, View view) {
        List listM26262v = coordinatorLayout.m26262v(view);
        int size = listM26262v.size();
        for (int i3 = 0; i3 < size; i3++) {
            View view2 = (View) listM26262v.get(i3);
            if (mo26280k(coordinatorLayout, view, view2)) {
                return (ExpandableWidget) view2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: N */
    protected abstract boolean mo78683N(View view, View view2, boolean z2, boolean z3);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: k */
    public abstract boolean mo26280k(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: n */
    public boolean mo26283n(CoordinatorLayout coordinatorLayout, View view, View view2) {
        ExpandableWidget expandableWidget = (ExpandableWidget) view2;
        if (!m78681L(expandableWidget.mo76574a())) {
            return false;
        }
        this.f85158b = expandableWidget.mo76574a() ? 1 : 2;
        return mo78683N((View) expandableWidget, view, expandableWidget.mo76574a(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: r */
    public boolean mo26287r(CoordinatorLayout coordinatorLayout, final View view, int i3) {
        final ExpandableWidget expandableWidgetM78682M;
        if (ViewCompat.m27910Z(view) || (expandableWidgetM78682M = m78682M(coordinatorLayout, view)) == null || !m78681L(expandableWidgetM78682M.mo76574a())) {
            return false;
        }
        final int i4 = expandableWidgetM78682M.mo76574a() ? 1 : 2;
        this.f85158b = i4;
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.google.android.material.transformation.ExpandableBehavior.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                view.getViewTreeObserver().removeOnPreDrawListener(this);
                if (ExpandableBehavior.this.f85158b == i4) {
                    ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                    ExpandableWidget expandableWidget = expandableWidgetM78682M;
                    expandableBehavior.mo78683N((View) expandableWidget, view, expandableWidget.mo76574a(), false);
                }
                return false;
            }
        });
        return false;
    }
}
