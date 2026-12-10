package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class BottomNavigationMenuView extends NavigationBarMenuView {

    /* JADX INFO: renamed from: J */
    private final int f82451J;

    /* JADX INFO: renamed from: K */
    private final int f82452K;

    /* JADX INFO: renamed from: L */
    private final int f82453L;

    /* JADX INFO: renamed from: M */
    private final int f82454M;

    /* JADX INFO: renamed from: N */
    private boolean f82455N;

    /* JADX INFO: renamed from: O */
    private final List f82456O;

    public BottomNavigationMenuView(Context context) {
        super(context);
        this.f82456O = new ArrayList();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
        Resources resources = getResources();
        this.f82451J = resources.getDimensionPixelSize(R.dimen.f81349d);
        this.f82452K = resources.getDimensionPixelSize(R.dimen.f81351e);
        this.f82453L = resources.getDimensionPixelSize(R.dimen.f81345b);
        this.f82454M = resources.getDimensionPixelSize(R.dimen.f81347c);
    }

    @Override // com.google.android.material.navigation.NavigationBarMenuView
    /* JADX INFO: renamed from: g */
    protected NavigationBarItemView mo75166g(Context context) {
        return new BottomNavigationItemView(context);
    }

    /* JADX INFO: renamed from: n */
    public boolean m75167n() {
        return this.f82455N;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int childCount = getChildCount();
        int i7 = i5 - i3;
        int i8 = i6 - i4;
        int measuredWidth = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                if (ViewCompat.m27870F(this) == 1) {
                    int i10 = i7 - measuredWidth;
                    childAt.layout(i10 - childAt.getMeasuredWidth(), 0, i10, i8);
                } else {
                    childAt.layout(measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i8);
                }
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        int i5;
        int i6;
        MenuBuilder menu = getMenu();
        int size = View.MeasureSpec.getSize(i3);
        int size2 = menu.m1099G().size();
        int childCount = getChildCount();
        this.f82456O.clear();
        int size3 = View.MeasureSpec.getSize(i4);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, 1073741824);
        if (m77165h(getLabelVisibilityMode(), size2) && m75167n()) {
            View childAt = getChildAt(getSelectedItemPosition());
            int iMax = this.f82454M;
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.f82453L, Integer.MIN_VALUE), iMakeMeasureSpec);
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
            }
            int i7 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int iMin = Math.min(size - (this.f82452K * i7), Math.min(iMax, this.f82453L));
            int i8 = size - iMin;
            int iMin2 = Math.min(i8 / (i7 != 0 ? i7 : 1), this.f82451J);
            int i9 = i8 - (i7 * iMin2);
            int i10 = 0;
            while (i10 < childCount) {
                if (getChildAt(i10).getVisibility() != 8) {
                    i6 = i10 == getSelectedItemPosition() ? iMin : iMin2;
                    if (i9 > 0) {
                        i6++;
                        i9--;
                    }
                } else {
                    i6 = 0;
                }
                this.f82456O.add(Integer.valueOf(i6));
                i10++;
            }
        } else {
            int iMin3 = Math.min(size / (size2 != 0 ? size2 : 1), this.f82453L);
            int i11 = size - (size2 * iMin3);
            for (int i12 = 0; i12 < childCount; i12++) {
                if (getChildAt(i12).getVisibility() == 8) {
                    i5 = 0;
                } else if (i11 > 0) {
                    i5 = iMin3 + 1;
                    i11--;
                } else {
                    i5 = iMin3;
                }
                this.f82456O.add(Integer.valueOf(i5));
            }
        }
        int measuredWidth = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt2 = getChildAt(i13);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(((Integer) this.f82456O.get(i13)).intValue(), 1073741824), iMakeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                measuredWidth += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(measuredWidth, size3);
    }

    public void setItemHorizontalTranslationEnabled(boolean z2) {
        this.f82455N = z2;
    }
}
