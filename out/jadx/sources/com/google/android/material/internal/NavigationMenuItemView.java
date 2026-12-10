package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import com.json.mediationsdk.metadata.C13781a;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo
public class NavigationMenuItemView extends ForegroundLinearLayout implements MenuView.ItemView {

    /* JADX INFO: renamed from: t */
    private static final int[] f83669t = {R.attr.state_checked};

    /* JADX INFO: renamed from: i */
    private int f83670i;

    /* JADX INFO: renamed from: j */
    private boolean f83671j;

    /* JADX INFO: renamed from: k */
    boolean f83672k;

    /* JADX INFO: renamed from: l */
    boolean f83673l;

    /* JADX INFO: renamed from: m */
    private final CheckedTextView f83674m;

    /* JADX INFO: renamed from: n */
    private FrameLayout f83675n;

    /* JADX INFO: renamed from: o */
    private MenuItemImpl f83676o;

    /* JADX INFO: renamed from: p */
    private ColorStateList f83677p;

    /* JADX INFO: renamed from: q */
    private boolean f83678q;

    /* JADX INFO: renamed from: r */
    private Drawable f83679r;

    /* JADX INFO: renamed from: s */
    private final AccessibilityDelegateCompat f83680s;

    public NavigationMenuItemView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f83673l = true;
        AccessibilityDelegateCompat accessibilityDelegateCompat = new AccessibilityDelegateCompat() { // from class: com.google.android.material.internal.NavigationMenuItemView.1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            /* JADX INFO: renamed from: g */
            public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo20895g(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.m28379n0(NavigationMenuItemView.this.f83672k);
            }
        };
        this.f83680s = accessibilityDelegateCompat;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.google.android.material.R.layout.f81487j, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.google.android.material.R.dimen.f81363k));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.google.android.material.R.id.f81435h);
        this.f83674m = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        ViewCompat.m27958w0(checkedTextView, accessibilityDelegateCompat);
    }

    /* JADX INFO: renamed from: i */
    private void m76910i() {
        if (m76912n()) {
            this.f83674m.setVisibility(8);
            FrameLayout frameLayout = this.f83675n;
            if (frameLayout != null) {
                LinearLayoutCompat.LayoutParams layoutParams = (LinearLayoutCompat.LayoutParams) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) layoutParams).width = -1;
                this.f83675n.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        this.f83674m.setVisibility(0);
        FrameLayout frameLayout2 = this.f83675n;
        if (frameLayout2 != null) {
            LinearLayoutCompat.LayoutParams layoutParams2 = (LinearLayoutCompat.LayoutParams) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) layoutParams2).width = -2;
            this.f83675n.setLayoutParams(layoutParams2);
        }
    }

    /* JADX INFO: renamed from: j */
    private StateListDrawable m76911j() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(androidx.appcompat.R.attr.f1697x, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f83669t, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: n */
    private boolean m76912n() {
        return this.f83676o.getTitle() == null && this.f83676o.getIcon() == null && this.f83676o.getActionView() != null;
    }

    private void setActionView(@Nullable View view) {
        if (view != null) {
            if (this.f83675n == null) {
                this.f83675n = (FrameLayout) ((ViewStub) findViewById(com.google.android.material.R.id.f81433g)).inflate();
            }
            if (view.getParent() != null) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            this.f83675n.removeAllViews();
            this.f83675n.addView(view);
        }
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* JADX INFO: renamed from: g */
    public boolean mo1015g() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    public MenuItemImpl getItemData() {
        return this.f83676o;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* JADX INFO: renamed from: k */
    public void mo1016k(MenuItemImpl menuItemImpl, int i3) {
        this.f83676o = menuItemImpl;
        if (menuItemImpl.getItemId() > 0) {
            setId(menuItemImpl.getItemId());
        }
        setVisibility(menuItemImpl.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            ViewCompat.m27861A0(this, m76911j());
        }
        setCheckable(menuItemImpl.isCheckable());
        setChecked(menuItemImpl.isChecked());
        setEnabled(menuItemImpl.isEnabled());
        setTitle(menuItemImpl.getTitle());
        setIcon(menuItemImpl.getIcon());
        setActionView(menuItemImpl.getActionView());
        setContentDescription(menuItemImpl.getContentDescription());
        TooltipCompat.m1915a(this, menuItemImpl.getTooltipText());
        m76910i();
    }

    /* JADX INFO: renamed from: l */
    public void m76913l(MenuItemImpl menuItemImpl, boolean z2) {
        this.f83673l = z2;
        mo1016k(menuItemImpl, 0);
    }

    /* JADX INFO: renamed from: m */
    public void m76914m() {
        FrameLayout frameLayout = this.f83675n;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.f83674m.setCompoundDrawables(null, null, null, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 1);
        MenuItemImpl menuItemImpl = this.f83676o;
        if (menuItemImpl != null && menuItemImpl.isCheckable() && this.f83676o.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f83669t);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z2) {
        refreshDrawableState();
        if (this.f83672k != z2) {
            this.f83672k = z2;
            this.f83680s.mo27695l(this.f83674m, C13781a.f101803n);
        }
    }

    public void setChecked(boolean z2) {
        refreshDrawableState();
        this.f83674m.setChecked(z2);
        CheckedTextView checkedTextView = this.f83674m;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z2 && this.f83673l) ? 1 : 0);
    }

    public void setHorizontalPadding(int i3) {
        setPadding(i3, getPaddingTop(), i3, getPaddingBottom());
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            if (this.f83678q) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = DrawableCompat.m27199r(drawable).mutate();
                DrawableCompat.m27196o(drawable, this.f83677p);
            }
            int i3 = this.f83670i;
            drawable.setBounds(0, 0, i3, i3);
        } else if (this.f83671j) {
            if (this.f83679r == null) {
                Drawable drawableM27013f = ResourcesCompat.m27013f(getResources(), com.google.android.material.R.drawable.navigation_empty_icon, getContext().getTheme());
                this.f83679r = drawableM27013f;
                if (drawableM27013f != null) {
                    int i4 = this.f83670i;
                    drawableM27013f.setBounds(0, 0, i4, i4);
                }
            }
            drawable = this.f83679r;
        }
        TextViewCompat.m28762j(this.f83674m, drawable, null, null, null);
    }

    public void setIconPadding(int i3) {
        this.f83674m.setCompoundDrawablePadding(i3);
    }

    public void setIconSize(@Dimension int i3) {
        this.f83670i = i3;
    }

    void setIconTintList(ColorStateList colorStateList) {
        this.f83677p = colorStateList;
        this.f83678q = colorStateList != null;
        MenuItemImpl menuItemImpl = this.f83676o;
        if (menuItemImpl != null) {
            setIcon(menuItemImpl.getIcon());
        }
    }

    public void setMaxLines(int i3) {
        this.f83674m.setMaxLines(i3);
    }

    public void setNeedsEmptyIcon(boolean z2) {
        this.f83671j = z2;
    }

    public void setTextAppearance(int i3) {
        TextViewCompat.m28767o(this.f83674m, i3);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f83674m.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f83674m.setText(charSequence);
    }
}
