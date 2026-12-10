package com.google.android.material.navigationrail;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;
import com.json.InterfaceC13347c3;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public class NavigationRailMenuView extends NavigationBarMenuView {

    /* JADX INFO: renamed from: J */
    private int f83960J;

    /* JADX INFO: renamed from: K */
    private final FrameLayout.LayoutParams f83961K;

    public NavigationRailMenuView(Context context) {
        super(context);
        this.f83960J = -1;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        this.f83961K = layoutParams;
        layoutParams.gravity = 49;
        setLayoutParams(layoutParams);
        setItemActiveIndicatorResizeable(true);
    }

    /* JADX INFO: renamed from: o */
    private int m77199o(int i3, int i4, int i5) {
        int iMax = i4 / Math.max(1, i5);
        int size = this.f83960J;
        if (size == -1) {
            size = View.MeasureSpec.getSize(i3);
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(size, iMax), 0);
    }

    /* JADX INFO: renamed from: p */
    private int m77200p(View view, int i3, int i4) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        view.measure(i3, i4);
        return view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: q */
    private int m77201q(int i3, int i4, int i5, View view) {
        int iM77199o = view == null ? m77199o(i3, i4, i5) : View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 0);
        int childCount = getChildCount();
        int iM77200p = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt != view) {
                iM77200p += m77200p(childAt, i3, iM77199o);
            }
        }
        return iM77200p;
    }

    /* JADX INFO: renamed from: r */
    private int m77202r(int i3, int i4, int i5) {
        int iM77200p;
        View childAt = getChildAt(getSelectedItemPosition());
        if (childAt != null) {
            iM77200p = m77200p(childAt, i3, m77199o(i3, i4, i5));
            i4 -= iM77200p;
            i5--;
        } else {
            iM77200p = 0;
        }
        return iM77200p + m77201q(i3, i4, i5, childAt);
    }

    @Override // com.google.android.material.navigation.NavigationBarMenuView
    /* JADX INFO: renamed from: g */
    protected NavigationBarItemView mo75166g(Context context) {
        return new NavigationRailItemView(context);
    }

    @Px
    public int getItemMinimumHeight() {
        return this.f83960J;
    }

    int getMenuGravity() {
        return this.f83961K.gravity;
    }

    /* JADX INFO: renamed from: n */
    boolean m77203n() {
        return (this.f83961K.gravity & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 48;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int childCount = getChildCount();
        int i7 = i5 - i3;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                int measuredHeight = childAt.getMeasuredHeight() + i8;
                childAt.layout(0, i8, i7, measuredHeight);
                i8 = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        int size = View.MeasureSpec.getSize(i4);
        int size2 = getMenu().m1099G().size();
        setMeasuredDimension(View.MeasureSpec.getSize(i3), View.resolveSizeAndState((size2 <= 1 || !m77165h(getLabelVisibilityMode(), size2)) ? m77201q(i3, size, size2, null) : m77202r(i3, size, size2), i4, 0));
    }

    public void setItemMinimumHeight(@Px int i3) {
        if (this.f83960J != i3) {
            this.f83960J = i3;
            requestLayout();
        }
    }

    void setMenuGravity(int i3) {
        FrameLayout.LayoutParams layoutParams = this.f83961K;
        if (layoutParams.gravity != i3) {
            layoutParams.gravity = i3;
            setLayoutParams(layoutParams);
        }
    }
}
