package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.navigation.NavigationBarMenuView;
import com.google.android.material.navigation.NavigationBarView;

/* JADX INFO: loaded from: classes4.dex */
public class BottomNavigationView extends NavigationBarView {

    /* JADX INFO: loaded from: classes2.dex */
    @Deprecated
    public interface OnNavigationItemReselectedListener extends NavigationBarView.OnItemReselectedListener {
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Deprecated
    public interface OnNavigationItemSelectedListener extends NavigationBarView.OnItemSelectedListener {
    }

    public BottomNavigationView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f81206e);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i3) {
        this(context, attributeSet, i3, R.style.f81599o);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i3, int i4) {
        super(context, attributeSet, i3, i4);
        Context context2 = getContext();
        TintTypedArray tintTypedArrayM77019j = ThemeEnforcement.m77019j(context2, attributeSet, R.styleable.f81985j0, i3, i4, new int[0]);
        setItemHorizontalTranslationEnabled(tintTypedArrayM77019j.m1831a(R.styleable.f82018m0, true));
        if (tintTypedArrayM77019j.m1849s(R.styleable.f81996k0)) {
            setMinimumHeight(tintTypedArrayM77019j.m1836f(R.styleable.f81996k0, 0));
        }
        if (tintTypedArrayM77019j.m1831a(R.styleable.f82007l0, true) && m75171h()) {
            m75168e(context2);
        }
        tintTypedArrayM77019j.m1850w();
        m75169f();
    }

    /* JADX INFO: renamed from: e */
    private void m75168e(Context context) {
        View view = new View(context);
        view.setBackgroundColor(ContextCompat.getColor(context, R.color.f81276a));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(R.dimen.f81355g)));
        addView(view);
    }

    /* JADX INFO: renamed from: f */
    private void m75169f() {
        ViewUtils.m77041f(this, new ViewUtils.OnApplyWindowInsetsListener() { // from class: com.google.android.material.bottomnavigation.BottomNavigationView.1
            @Override // com.google.android.material.internal.ViewUtils.OnApplyWindowInsetsListener
            /* JADX INFO: renamed from: a */
            public WindowInsetsCompat mo75140a(View view, WindowInsetsCompat windowInsetsCompat, ViewUtils.RelativePadding relativePadding) {
                relativePadding.f83791d += windowInsetsCompat.m28194j();
                boolean z2 = ViewCompat.m27870F(view) == 1;
                int iM28195k = windowInsetsCompat.m28195k();
                int iM28196l = windowInsetsCompat.m28196l();
                relativePadding.f83788a += z2 ? iM28196l : iM28195k;
                int i3 = relativePadding.f83790c;
                if (!z2) {
                    iM28195k = iM28196l;
                }
                relativePadding.f83790c = i3 + iM28195k;
                relativePadding.m77058a(view);
                return windowInsetsCompat;
            }
        });
    }

    /* JADX INFO: renamed from: g */
    private int m75170g(int i3) {
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (View.MeasureSpec.getMode(i3) == 1073741824 || suggestedMinimumHeight <= 0) {
            return i3;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i3), suggestedMinimumHeight + getPaddingTop() + getPaddingBottom()), 1073741824);
    }

    /* JADX INFO: renamed from: h */
    private boolean m75171h() {
        return false;
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    /* JADX INFO: renamed from: c */
    protected NavigationBarMenuView mo75172c(Context context) {
        return new BottomNavigationMenuView(context);
    }

    @Override // com.google.android.material.navigation.NavigationBarView
    public int getMaxItemCount() {
        return 5;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        super.onMeasure(i3, m75170g(i4));
    }

    public void setItemHorizontalTranslationEnabled(boolean z2) {
        BottomNavigationMenuView bottomNavigationMenuView = (BottomNavigationMenuView) getMenuView();
        if (bottomNavigationMenuView.m75167n() != z2) {
            bottomNavigationMenuView.setItemHorizontalTranslationEnabled(z2);
            getPresenter().mo1023e(false);
        }
    }

    @Deprecated
    public void setOnNavigationItemReselectedListener(@Nullable OnNavigationItemReselectedListener onNavigationItemReselectedListener) {
        setOnItemReselectedListener(onNavigationItemReselectedListener);
    }

    @Deprecated
    public void setOnNavigationItemSelectedListener(@Nullable OnNavigationItemSelectedListener onNavigationItemSelectedListener) {
        setOnItemSelectedListener(onNavigationItemSelectedListener);
    }
}
