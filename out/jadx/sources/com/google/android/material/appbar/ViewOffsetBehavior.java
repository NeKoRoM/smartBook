package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
class ViewOffsetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* JADX INFO: renamed from: b */
    private ViewOffsetHelper f82275b;

    /* JADX INFO: renamed from: c */
    private int f82276c;

    /* JADX INFO: renamed from: d */
    private int f82277d;

    public ViewOffsetBehavior() {
        this.f82276c = 0;
        this.f82277d = 0;
    }

    public ViewOffsetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f82276c = 0;
        this.f82277d = 0;
    }

    /* JADX INFO: renamed from: K */
    public int mo74820K() {
        ViewOffsetHelper viewOffsetHelper = this.f82275b;
        if (viewOffsetHelper != null) {
            return viewOffsetHelper.m74882c();
        }
        return 0;
    }

    /* JADX INFO: renamed from: L */
    protected void mo74868L(CoordinatorLayout coordinatorLayout, View view, int i3) {
        coordinatorLayout.m26250M(view, i3);
    }

    /* JADX INFO: renamed from: M */
    public boolean mo74821M(int i3) {
        ViewOffsetHelper viewOffsetHelper = this.f82275b;
        if (viewOffsetHelper != null) {
            return viewOffsetHelper.m74885f(i3);
        }
        this.f82276c = i3;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: r */
    public boolean mo26287r(CoordinatorLayout coordinatorLayout, View view, int i3) {
        mo74868L(coordinatorLayout, view, i3);
        if (this.f82275b == null) {
            this.f82275b = new ViewOffsetHelper(view);
        }
        this.f82275b.m74883d();
        this.f82275b.m74880a();
        int i4 = this.f82276c;
        if (i4 != 0) {
            this.f82275b.m74885f(i4);
            this.f82276c = 0;
        }
        int i5 = this.f82277d;
        if (i5 == 0) {
            return true;
        }
        this.f82275b.m74884e(i5);
        this.f82277d = 0;
        return true;
    }
}
