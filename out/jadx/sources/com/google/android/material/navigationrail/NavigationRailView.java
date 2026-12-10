package com.google.android.material.navigationrail;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.navigation.NavigationBarView;

/* JADX INFO: loaded from: classes2.dex */
public class NavigationRailView extends NavigationBarView {

    /* JADX INFO: renamed from: i */
    private final int f83962i;

    /* JADX INFO: renamed from: j */
    private View f83963j;

    /* JADX INFO: renamed from: k */
    private Boolean f83964k;

    /* JADX INFO: renamed from: l */
    private Boolean f83965l;

    /* JADX INFO: renamed from: m */
    private Boolean f83966m;

    /* JADX INFO: renamed from: com.google.android.material.navigationrail.NavigationRailView$1 */
    /* JADX INFO: loaded from: classes14.dex */
    class C107311 implements ViewUtils.OnApplyWindowInsetsListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ NavigationRailView f83967a;

        @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
        /* JADX INFO: renamed from: a */
        public WindowInsetsCompat mo75140a(View view, WindowInsetsCompat windowInsetsCompat, ViewUtils.RelativePadding relativePadding) {
            Insets insetsM28190f = windowInsetsCompat.m28190f(WindowInsetsCompat.Type.m28256h());
            NavigationRailView navigationRailView = this.f83967a;
            if (navigationRailView.m77210l(navigationRailView.f83964k)) {
                relativePadding.f83789b += insetsM28190f.f35485b;
            }
            NavigationRailView navigationRailView2 = this.f83967a;
            if (navigationRailView2.m77210l(navigationRailView2.f83965l)) {
                relativePadding.f83791d += insetsM28190f.f35487d;
            }
            NavigationRailView navigationRailView3 = this.f83967a;
            if (navigationRailView3.m77210l(navigationRailView3.f83966m)) {
                relativePadding.f83788a += ViewUtils.m77050o(view) ? insetsM28190f.f35486c : insetsM28190f.f35484a;
            }
            relativePadding.m77058a(view);
            return windowInsetsCompat;
        }
    }

    private NavigationRailMenuView getNavigationRailMenuView() {
        return (NavigationRailMenuView) getMenuView();
    }

    /* JADX INFO: renamed from: j */
    private boolean m77208j() {
        View view = this.f83963j;
        return (view == null || view.getVisibility() == 8) ? false : true;
    }

    /* JADX INFO: renamed from: k */
    private int m77209k(int i3) {
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        if (View.MeasureSpec.getMode(i3) == 1073741824 || suggestedMinimumWidth <= 0) {
            return i3;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i3), suggestedMinimumWidth + getPaddingLeft() + getPaddingRight()), 1073741824);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public boolean m77210l(Boolean bool) {
        return bool != null ? bool.booleanValue() : ViewCompat.m27864C(this);
    }

    @Nullable
    public View getHeaderView() {
        return this.f83963j;
    }

    public int getItemMinimumHeight() {
        return ((NavigationRailMenuView) getMenuView()).getItemMinimumHeight();
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return 7;
    }

    public int getMenuGravity() {
        return getNavigationRailMenuView().getMenuGravity();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.material.navigation.NavigationBarView
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public NavigationRailMenuView mo75172c(Context context) {
        return new NavigationRailMenuView(context);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        NavigationRailMenuView navigationRailMenuView = getNavigationRailMenuView();
        int i7 = 0;
        if (m77208j()) {
            int bottom = this.f83963j.getBottom() + this.f83962i;
            int top = navigationRailMenuView.getTop();
            if (top < bottom) {
                i7 = bottom - top;
            }
        } else if (navigationRailMenuView.m77203n()) {
            i7 = this.f83962i;
        }
        if (i7 > 0) {
            navigationRailMenuView.layout(navigationRailMenuView.getLeft(), navigationRailMenuView.getTop() + i7, navigationRailMenuView.getRight(), navigationRailMenuView.getBottom() + i7);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        int iM77209k = m77209k(i3);
        super.onMeasure(iM77209k, i4);
        if (m77208j()) {
            measureChild(getNavigationRailMenuView(), iM77209k, View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - this.f83963j.getMeasuredHeight()) - this.f83962i, Integer.MIN_VALUE));
        }
    }

    public void setItemMinimumHeight(@Px int i3) {
        ((NavigationRailMenuView) getMenuView()).setItemMinimumHeight(i3);
    }

    public void setMenuGravity(int i3) {
        getNavigationRailMenuView().setMenuGravity(i3);
    }
}
