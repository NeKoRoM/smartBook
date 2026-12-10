package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.MenuView;

/* JADX INFO: loaded from: classes4.dex */
public class ActionMenuView extends LinearLayoutCompat implements MenuBuilder.ItemInvoker, MenuView {

    /* JADX INFO: renamed from: b */
    private MenuBuilder f2989b;

    /* JADX INFO: renamed from: c */
    private Context f2990c;

    /* JADX INFO: renamed from: d */
    private int f2991d;

    /* JADX INFO: renamed from: f */
    private boolean f2992f;

    /* JADX INFO: renamed from: g */
    private ActionMenuPresenter f2993g;

    /* JADX INFO: renamed from: h */
    private MenuPresenter.Callback f2994h;

    /* JADX INFO: renamed from: i */
    MenuBuilder.Callback f2995i;

    /* JADX INFO: renamed from: j */
    private boolean f2996j;

    /* JADX INFO: renamed from: k */
    private int f2997k;

    /* JADX INFO: renamed from: l */
    private int f2998l;

    /* JADX INFO: renamed from: m */
    private int f2999m;

    /* JADX INFO: renamed from: n */
    OnMenuItemClickListener f3000n;

    /* JADX INFO: loaded from: classes5.dex */
    @RestrictTo
    public interface ActionMenuChildView {
        /* JADX INFO: renamed from: a */
        boolean mo1013a();

        /* JADX INFO: renamed from: d */
        boolean mo1014d();
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class ActionMenuPresenterCallback implements MenuPresenter.Callback {
        ActionMenuPresenterCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* JADX INFO: renamed from: b */
        public void mo727b(MenuBuilder menuBuilder, boolean z2) {
        }

        @Override // androidx.appcompat.view.menu.MenuPresenter.Callback
        /* JADX INFO: renamed from: c */
        public boolean mo728c(MenuBuilder menuBuilder) {
            return false;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class LayoutParams extends LinearLayoutCompat.LayoutParams {

        /* JADX INFO: renamed from: a */
        public boolean f3001a;

        /* JADX INFO: renamed from: b */
        public int f3002b;

        /* JADX INFO: renamed from: c */
        public int f3003c;

        /* JADX INFO: renamed from: d */
        public boolean f3004d;

        /* JADX INFO: renamed from: e */
        public boolean f3005e;

        /* JADX INFO: renamed from: f */
        boolean f3006f;

        public LayoutParams(int i3, int i4) {
            super(i3, i4);
            this.f3001a = false;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public LayoutParams(LayoutParams layoutParams) {
            super(layoutParams);
            this.f3001a = layoutParams.f3001a;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private class MenuBuilderCallback implements MenuBuilder.Callback {
        MenuBuilderCallback() {
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* JADX INFO: renamed from: a */
        public boolean mo699a(MenuBuilder menuBuilder, MenuItem menuItem) {
            OnMenuItemClickListener onMenuItemClickListener = ActionMenuView.this.f3000n;
            return onMenuItemClickListener != null && onMenuItemClickListener.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
        /* JADX INFO: renamed from: b */
        public void mo700b(MenuBuilder menuBuilder) {
            MenuBuilder.Callback callback = ActionMenuView.this.f2995i;
            if (callback != null) {
                callback.mo700b(menuBuilder);
            }
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public interface OnMenuItemClickListener {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    public ActionMenuView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f3 = context.getResources().getDisplayMetrics().density;
        this.f2998l = (int) (56.0f * f3);
        this.f2999m = (int) (f3 * 4.0f);
        this.f2990c = context;
        this.f2991d = 0;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX INFO: renamed from: t */
    static int m1274t(View view, int i3, int i4, int i5, int i6) {
        int i7;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i5) - i6, View.MeasureSpec.getMode(i5));
        ActionMenuItemView actionMenuItemView = view instanceof ActionMenuItemView ? (ActionMenuItemView) view : null;
        boolean z2 = false;
        boolean z3 = actionMenuItemView != null && actionMenuItemView.m1017y();
        if (i4 > 0) {
            i7 = 2;
            if (!z3 || i4 >= 2) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i4 * i3, Integer.MIN_VALUE), iMakeMeasureSpec);
                int measuredWidth = view.getMeasuredWidth();
                int i8 = measuredWidth / i3;
                if (measuredWidth % i3 != 0) {
                    i8++;
                }
                if (!z3 || i8 >= 2) {
                    i7 = i8;
                }
            } else {
                i7 = 0;
            }
        } else {
            i7 = 0;
        }
        if (!layoutParams.f3001a && z3) {
            z2 = true;
        }
        layoutParams.f3004d = z2;
        layoutParams.f3002b = i7;
        view.measure(View.MeasureSpec.makeMeasureSpec(i3 * i7, 1073741824), iMakeMeasureSpec);
        return i7;
    }

    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [boolean, int] */
    /* JADX INFO: renamed from: u */
    private void m1275u(int i3, int i4) {
        boolean z2;
        int i5;
        boolean z3;
        ?? r14;
        int mode = View.MeasureSpec.getMode(i4);
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i4, paddingTop, -2);
        int i6 = size - paddingLeft;
        int i7 = this.f2998l;
        int i8 = i6 / i7;
        int i9 = i6 % i7;
        if (i8 == 0) {
            setMeasuredDimension(i6, 0);
            return;
        }
        int i10 = i7 + (i9 / i8);
        int childCount = getChildCount();
        int iMax = 0;
        int i11 = 0;
        boolean z4 = false;
        int i12 = 0;
        int iMax2 = 0;
        int i13 = 0;
        long j3 = 0;
        while (i11 < childCount) {
            View childAt = getChildAt(i11);
            int i14 = size2;
            if (childAt.getVisibility() != 8) {
                boolean z5 = childAt instanceof ActionMenuItemView;
                int i15 = i12 + 1;
                if (z5) {
                    int i16 = this.f2999m;
                    r14 = 0;
                    childAt.setPadding(i16, 0, i16, 0);
                } else {
                    r14 = 0;
                }
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                layoutParams.f3006f = r14;
                layoutParams.f3003c = r14;
                layoutParams.f3002b = r14;
                layoutParams.f3004d = r14;
                ((LinearLayout.LayoutParams) layoutParams).leftMargin = r14;
                ((LinearLayout.LayoutParams) layoutParams).rightMargin = r14;
                layoutParams.f3005e = z5 && ((ActionMenuItemView) childAt).m1017y();
                int iM1274t = m1274t(childAt, i10, layoutParams.f3001a ? 1 : i8, childMeasureSpec, paddingTop);
                iMax2 = Math.max(iMax2, iM1274t);
                if (layoutParams.f3004d) {
                    i13++;
                }
                if (layoutParams.f3001a) {
                    z4 = true;
                }
                i8 -= iM1274t;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iM1274t == 1) {
                    j3 |= (long) (1 << i11);
                    iMax = iMax;
                }
                i12 = i15;
            }
            i11++;
            size2 = i14;
        }
        int i17 = size2;
        boolean z6 = z4 && i12 == 2;
        boolean z7 = false;
        while (true) {
            if (i13 <= 0 || i8 <= 0) {
                z2 = z7;
                i5 = iMax;
                break;
            }
            int i18 = 0;
            int i19 = 0;
            int i20 = Integer.MAX_VALUE;
            long j4 = 0;
            while (i19 < childCount) {
                boolean z8 = z7;
                LayoutParams layoutParams2 = (LayoutParams) getChildAt(i19).getLayoutParams();
                int i21 = iMax;
                if (layoutParams2.f3004d) {
                    int i22 = layoutParams2.f3002b;
                    if (i22 < i20) {
                        j4 = 1 << i19;
                        i20 = i22;
                        i18 = 1;
                    } else if (i22 == i20) {
                        i18++;
                        j4 |= 1 << i19;
                    }
                }
                i19++;
                iMax = i21;
                z7 = z8;
            }
            z2 = z7;
            i5 = iMax;
            j3 |= j4;
            if (i18 > i8) {
                break;
            }
            int i23 = i20 + 1;
            int i24 = 0;
            while (i24 < childCount) {
                View childAt2 = getChildAt(i24);
                LayoutParams layoutParams3 = (LayoutParams) childAt2.getLayoutParams();
                int i25 = i6;
                int i26 = mode;
                long j5 = 1 << i24;
                if ((j4 & j5) == 0) {
                    if (layoutParams3.f3002b == i23) {
                        j3 |= j5;
                    }
                    z6 = z6;
                } else {
                    if (z6 && layoutParams3.f3005e && i8 == 1) {
                        int i27 = this.f2999m;
                        childAt2.setPadding(i27 + i10, 0, i27, 0);
                    }
                    layoutParams3.f3002b++;
                    layoutParams3.f3006f = true;
                    i8--;
                }
                i24++;
                mode = i26;
                i6 = i25;
                z6 = z6;
            }
            iMax = i5;
            z7 = true;
        }
        boolean z9 = !z4 && i12 == 1;
        if (i8 <= 0 || j3 == 0 || (i8 >= i12 - 1 && !z9 && iMax2 <= 1)) {
            z3 = z2;
        } else {
            float fBitCount = Long.bitCount(j3);
            if (!z9) {
                if ((j3 & 1) != 0 && !((LayoutParams) getChildAt(0).getLayoutParams()).f3005e) {
                    fBitCount -= 0.5f;
                }
                int i28 = childCount - 1;
                if ((j3 & ((long) (1 << i28))) != 0 && !((LayoutParams) getChildAt(i28).getLayoutParams()).f3005e) {
                    fBitCount -= 0.5f;
                }
            }
            int i29 = fBitCount > 0.0f ? (int) ((i8 * i10) / fBitCount) : 0;
            z3 = z2;
            for (int i30 = 0; i30 < childCount; i30++) {
                if ((j3 & ((long) (1 << i30))) != 0) {
                    View childAt3 = getChildAt(i30);
                    LayoutParams layoutParams4 = (LayoutParams) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        layoutParams4.f3003c = i29;
                        layoutParams4.f3006f = true;
                        if (i30 == 0 && !layoutParams4.f3005e) {
                            ((LinearLayout.LayoutParams) layoutParams4).leftMargin = (-i29) / 2;
                        }
                    } else if (layoutParams4.f3001a) {
                        layoutParams4.f3003c = i29;
                        layoutParams4.f3006f = true;
                        ((LinearLayout.LayoutParams) layoutParams4).rightMargin = (-i29) / 2;
                    } else {
                        if (i30 != 0) {
                            ((LinearLayout.LayoutParams) layoutParams4).leftMargin = i29 / 2;
                        }
                        if (i30 != childCount - 1) {
                            ((LinearLayout.LayoutParams) layoutParams4).rightMargin = i29 / 2;
                        }
                    }
                    z3 = true;
                }
            }
        }
        if (z3) {
            for (int i31 = 0; i31 < childCount; i31++) {
                View childAt4 = getChildAt(i31);
                LayoutParams layoutParams5 = (LayoutParams) childAt4.getLayoutParams();
                if (layoutParams5.f3006f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((layoutParams5.f3002b * i10) + layoutParams5.f3003c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i6, mode != 1073741824 ? i5 : i17);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.appcompat.view.menu.MenuView
    /* JADX INFO: renamed from: d */
    public void mo1066d(MenuBuilder menuBuilder) {
        this.f2989b = menuBuilder;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.ItemInvoker
    /* JADX INFO: renamed from: e */
    public boolean mo1067e(MenuItemImpl menuItemImpl) {
        return this.f2989b.m1106N(menuItemImpl, 0);
    }

    public Menu getMenu() {
        if (this.f2989b == null) {
            Context context = getContext();
            MenuBuilder menuBuilder = new MenuBuilder(context);
            this.f2989b = menuBuilder;
            menuBuilder.mo1113V(new MenuBuilderCallback());
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(context);
            this.f2993g = actionMenuPresenter;
            actionMenuPresenter.m1268M(true);
            ActionMenuPresenter actionMenuPresenter2 = this.f2993g;
            MenuPresenter.Callback actionMenuPresenterCallback = this.f2994h;
            if (actionMenuPresenterCallback == null) {
                actionMenuPresenterCallback = new ActionMenuPresenterCallback();
            }
            actionMenuPresenter2.mo1027i(actionMenuPresenterCallback);
            this.f2989b.m1121c(this.f2993g, this.f2990c);
            this.f2993g.m1266K(this);
        }
        return this.f2989b;
    }

    @Nullable
    public Drawable getOverflowIcon() {
        getMenu();
        return this.f2993g.m1259D();
    }

    public int getPopupTheme() {
        return this.f2991d;
    }

    @RestrictTo
    public int getWindowAnimations() {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public void m1276i() {
        ActionMenuPresenter actionMenuPresenter = this.f2993g;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m1258B();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        LayoutParams layoutParams = new LayoutParams(-2, -2);
        ((LinearLayout.LayoutParams) layoutParams).gravity = 16;
        return layoutParams;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        LayoutParams layoutParams2 = layoutParams instanceof LayoutParams ? new LayoutParams((LayoutParams) layoutParams) : new LayoutParams(layoutParams);
        if (((LinearLayout.LayoutParams) layoutParams2).gravity <= 0) {
            ((LinearLayout.LayoutParams) layoutParams2).gravity = 16;
        }
        return layoutParams2;
    }

    /* JADX INFO: renamed from: n */
    public LayoutParams m1280n() {
        LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.f3001a = true;
        return layoutParamsGenerateDefaultLayoutParams;
    }

    /* JADX INFO: renamed from: o */
    protected boolean m1281o(int i3) {
        boolean zMo1013a = false;
        if (i3 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i3 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i3);
        if (i3 < getChildCount() && (childAt instanceof ActionMenuChildView)) {
            zMo1013a = ((ActionMenuChildView) childAt).mo1013a();
        }
        return (i3 <= 0 || !(childAt2 instanceof ActionMenuChildView)) ? zMo1013a : zMo1013a | ((ActionMenuChildView) childAt2).mo1014d();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionMenuPresenter actionMenuPresenter = this.f2993g;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.mo1023e(false);
            if (this.f2993g.m1263H()) {
                this.f2993g.m1260E();
                this.f2993g.m1269N();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m1276i();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int width;
        int paddingLeft;
        if (!this.f2996j) {
            super.onLayout(z2, i3, i4, i5, i6);
            return;
        }
        int childCount = getChildCount();
        int i7 = (i6 - i4) / 2;
        int dividerWidth = getDividerWidth();
        int i8 = i5 - i3;
        int paddingRight = (i8 - getPaddingRight()) - getPaddingLeft();
        boolean zM1938b = ViewUtils.m1938b(this);
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f3001a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m1281o(i11)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zM1938b) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) layoutParams).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i12 = i7 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i12, width, measuredHeight + i12);
                    paddingRight -= measuredWidth;
                    i9 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) layoutParams).leftMargin) + ((LinearLayout.LayoutParams) layoutParams).rightMargin;
                    m1281o(i11);
                    i10++;
                }
            }
        }
        if (childCount == 1 && i9 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i13 = (i8 / 2) - (measuredWidth2 / 2);
            int i14 = i7 - (measuredHeight2 / 2);
            childAt2.layout(i13, i14, measuredWidth2 + i13, measuredHeight2 + i14);
            return;
        }
        int i15 = i10 - (i9 ^ 1);
        int iMax = Math.max(0, i15 > 0 ? paddingRight / i15 : 0);
        if (zM1938b) {
            int width2 = getWidth() - getPaddingRight();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt3 = getChildAt(i16);
                LayoutParams layoutParams2 = (LayoutParams) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !layoutParams2.f3001a) {
                    int i17 = width2 - ((LinearLayout.LayoutParams) layoutParams2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i18 = i7 - (measuredHeight3 / 2);
                    childAt3.layout(i17 - measuredWidth3, i18, i17, measuredHeight3 + i18);
                    width2 = i17 - ((measuredWidth3 + ((LinearLayout.LayoutParams) layoutParams2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt4 = getChildAt(i19);
            LayoutParams layoutParams3 = (LayoutParams) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !layoutParams3.f3001a) {
                int i20 = paddingLeft2 + ((LinearLayout.LayoutParams) layoutParams3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i21 = i7 - (measuredHeight4 / 2);
                childAt4.layout(i20, i21, i20 + measuredWidth4, measuredHeight4 + i21);
                paddingLeft2 = i20 + measuredWidth4 + ((LinearLayout.LayoutParams) layoutParams3).rightMargin + iMax;
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int i3, int i4) {
        MenuBuilder menuBuilder;
        boolean z2 = this.f2996j;
        boolean z3 = View.MeasureSpec.getMode(i3) == 1073741824;
        this.f2996j = z3;
        if (z2 != z3) {
            this.f2997k = 0;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (this.f2996j && (menuBuilder = this.f2989b) != null && size != this.f2997k) {
            this.f2997k = size;
            menuBuilder.mo1105M(true);
        }
        int childCount = getChildCount();
        if (this.f2996j && childCount > 0) {
            m1275u(i3, i4);
            return;
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            LayoutParams layoutParams = (LayoutParams) getChildAt(i5).getLayoutParams();
            ((LinearLayout.LayoutParams) layoutParams).rightMargin = 0;
            ((LinearLayout.LayoutParams) layoutParams).leftMargin = 0;
        }
        super.onMeasure(i3, i4);
    }

    /* JADX INFO: renamed from: p */
    public boolean m1282p() {
        ActionMenuPresenter actionMenuPresenter = this.f2993g;
        return actionMenuPresenter != null && actionMenuPresenter.m1260E();
    }

    /* JADX INFO: renamed from: q */
    public boolean m1283q() {
        ActionMenuPresenter actionMenuPresenter = this.f2993g;
        return actionMenuPresenter != null && actionMenuPresenter.m1262G();
    }

    /* JADX INFO: renamed from: r */
    public boolean m1284r() {
        ActionMenuPresenter actionMenuPresenter = this.f2993g;
        return actionMenuPresenter != null && actionMenuPresenter.m1263H();
    }

    /* JADX INFO: renamed from: s */
    public boolean m1285s() {
        return this.f2992f;
    }

    @RestrictTo
    public void setExpandedActionViewsExclusive(boolean z2) {
        this.f2993g.m1265J(z2);
    }

    public void setOnMenuItemClickListener(OnMenuItemClickListener onMenuItemClickListener) {
        this.f3000n = onMenuItemClickListener;
    }

    public void setOverflowIcon(@Nullable Drawable drawable) {
        getMenu();
        this.f2993g.m1267L(drawable);
    }

    @RestrictTo
    public void setOverflowReserved(boolean z2) {
        this.f2992f = z2;
    }

    public void setPopupTheme(@StyleRes int i3) {
        if (this.f2991d != i3) {
            this.f2991d = i3;
            if (i3 == 0) {
                this.f2990c = getContext();
            } else {
                this.f2990c = new ContextThemeWrapper(getContext(), i3);
            }
        }
    }

    @RestrictTo
    public void setPresenter(ActionMenuPresenter actionMenuPresenter) {
        this.f2993g = actionMenuPresenter;
        actionMenuPresenter.m1266K(this);
    }

    /* JADX INFO: renamed from: v */
    public MenuBuilder m1286v() {
        return this.f2989b;
    }

    /* JADX INFO: renamed from: w */
    public void m1287w(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.f2994h = callback;
        this.f2995i = callback2;
    }

    /* JADX INFO: renamed from: x */
    public boolean m1288x() {
        ActionMenuPresenter actionMenuPresenter = this.f2993g;
        return actionMenuPresenter != null && actionMenuPresenter.m1269N();
    }
}
