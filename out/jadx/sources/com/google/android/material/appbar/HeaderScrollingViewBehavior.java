package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
abstract class HeaderScrollingViewBehavior extends ViewOffsetBehavior<View> {

    /* JADX INFO: renamed from: f */
    final Rect f82264f;

    /* JADX INFO: renamed from: g */
    final Rect f82265g;

    /* JADX INFO: renamed from: h */
    private int f82266h;

    /* JADX INFO: renamed from: i */
    private int f82267i;

    public HeaderScrollingViewBehavior() {
        this.f82264f = new Rect();
        this.f82265g = new Rect();
        this.f82266h = 0;
    }

    public HeaderScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f82264f = new Rect();
        this.f82265g = new Rect();
        this.f82266h = 0;
    }

    /* JADX INFO: renamed from: T */
    private static int m74867T(int i3) {
        if (i3 == 0) {
            return 8388659;
        }
        return i3;
    }

    @Override // com.google.android.material.appbar.ViewOffsetBehavior
    /* JADX INFO: renamed from: L */
    protected void mo74868L(CoordinatorLayout coordinatorLayout, View view, int i3) {
        View viewMo74835N = mo74835N(coordinatorLayout.m26262v(view));
        if (viewMo74835N == null) {
            super.mo74868L(coordinatorLayout, view, i3);
            this.f82266h = 0;
            return;
        }
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) view.getLayoutParams();
        Rect rect = this.f82264f;
        rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, viewMo74835N.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((coordinatorLayout.getHeight() + viewMo74835N.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        WindowInsetsCompat lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && ViewCompat.m27864C(coordinatorLayout) && !ViewCompat.m27864C(view)) {
            rect.left += lastWindowInsets.m28195k();
            rect.right -= lastWindowInsets.m28196l();
        }
        Rect rect2 = this.f82265g;
        GravityCompat.m27751a(m74867T(layoutParams.f34926c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i3);
        int iM74869O = m74869O(viewMo74835N);
        view.layout(rect2.left, rect2.top - iM74869O, rect2.right, rect2.bottom - iM74869O);
        this.f82266h = rect2.top - viewMo74835N.getBottom();
    }

    /* JADX INFO: renamed from: N */
    abstract View mo74835N(List list);

    /* JADX INFO: renamed from: O */
    final int m74869O(View view) {
        if (this.f82267i == 0) {
            return 0;
        }
        float fMo74836P = mo74836P(view);
        int i3 = this.f82267i;
        return MathUtils.m27402b((int) (fMo74836P * i3), 0, i3);
    }

    /* JADX INFO: renamed from: P */
    float mo74836P(View view) {
        return 1.0f;
    }

    /* JADX INFO: renamed from: Q */
    public final int m74870Q() {
        return this.f82267i;
    }

    /* JADX INFO: renamed from: R */
    int mo74837R(View view) {
        return view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: S */
    final int m74871S() {
        return this.f82266h;
    }

    /* JADX INFO: renamed from: U */
    public final void m74872U(int i3) {
        this.f82267i = i3;
    }

    /* JADX INFO: renamed from: V */
    protected boolean mo74873V() {
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: s */
    public boolean mo26288s(CoordinatorLayout coordinatorLayout, View view, int i3, int i4, int i5, int i6) {
        View viewMo74835N;
        WindowInsetsCompat lastWindowInsets;
        int i7 = view.getLayoutParams().height;
        if ((i7 != -1 && i7 != -2) || (viewMo74835N = mo74835N(coordinatorLayout.m26262v(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i5);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (ViewCompat.m27864C(viewMo74835N) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.m28197m() + lastWindowInsets.m28194j();
        }
        int iMo74837R = size + mo74837R(viewMo74835N);
        int measuredHeight = viewMo74835N.getMeasuredHeight();
        if (mo74873V()) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            iMo74837R -= measuredHeight;
        }
        coordinatorLayout.m26251N(view, i3, i4, View.MeasureSpec.makeMeasureSpec(iMo74837R, i7 == -1 ? 1073741824 : Integer.MIN_VALUE), i6);
        return true;
    }
}
