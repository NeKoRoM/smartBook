package com.google.android.material.navigation;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.badge.BadgeUtils;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.ripple.RippleUtils;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo
public abstract class NavigationBarItemView extends FrameLayout implements MenuView.ItemView {

    /* JADX INFO: renamed from: I */
    private static final int[] f83844I = {R.attr.state_checked};

    /* JADX INFO: renamed from: J */
    private static final ActiveIndicatorTransform f83845J;

    /* JADX INFO: renamed from: K */
    private static final ActiveIndicatorTransform f83846K;

    /* JADX INFO: renamed from: A */
    private ActiveIndicatorTransform f83847A;

    /* JADX INFO: renamed from: B */
    private float f83848B;

    /* JADX INFO: renamed from: C */
    private boolean f83849C;

    /* JADX INFO: renamed from: D */
    private int f83850D;

    /* JADX INFO: renamed from: E */
    private int f83851E;

    /* JADX INFO: renamed from: F */
    private boolean f83852F;

    /* JADX INFO: renamed from: G */
    private int f83853G;

    /* JADX INFO: renamed from: H */
    private BadgeDrawable f83854H;

    /* JADX INFO: renamed from: b */
    private boolean f83855b;

    /* JADX INFO: renamed from: c */
    private ColorStateList f83856c;

    /* JADX INFO: renamed from: d */
    Drawable f83857d;

    /* JADX INFO: renamed from: f */
    private int f83858f;

    /* JADX INFO: renamed from: g */
    private int f83859g;

    /* JADX INFO: renamed from: h */
    private int f83860h;

    /* JADX INFO: renamed from: i */
    private float f83861i;

    /* JADX INFO: renamed from: j */
    private float f83862j;

    /* JADX INFO: renamed from: k */
    private float f83863k;

    /* JADX INFO: renamed from: l */
    private int f83864l;

    /* JADX INFO: renamed from: m */
    private boolean f83865m;

    /* JADX INFO: renamed from: n */
    private final FrameLayout f83866n;

    /* JADX INFO: renamed from: o */
    private final View f83867o;

    /* JADX INFO: renamed from: p */
    private final ImageView f83868p;

    /* JADX INFO: renamed from: q */
    private final ViewGroup f83869q;

    /* JADX INFO: renamed from: r */
    private final TextView f83870r;

    /* JADX INFO: renamed from: s */
    private final TextView f83871s;

    /* JADX INFO: renamed from: t */
    private int f83872t;

    /* JADX INFO: renamed from: u */
    private int f83873u;

    /* JADX INFO: renamed from: v */
    private MenuItemImpl f83874v;

    /* JADX INFO: renamed from: w */
    private ColorStateList f83875w;

    /* JADX INFO: renamed from: x */
    private Drawable f83876x;

    /* JADX INFO: renamed from: y */
    private Drawable f83877y;

    /* JADX INFO: renamed from: z */
    private ValueAnimator f83878z;

    /* JADX INFO: loaded from: classes3.dex */
    private static class ActiveIndicatorTransform {
        private ActiveIndicatorTransform() {
        }

        /* JADX INFO: renamed from: a */
        protected float m77154a(float f3, float f4) {
            return AnimationUtils.m74722b(0.0f, 1.0f, f4 == 0.0f ? 0.8f : 0.0f, f4 == 0.0f ? 1.0f : 0.2f, f3);
        }

        /* JADX INFO: renamed from: b */
        protected float m77155b(float f3, float f4) {
            return AnimationUtils.m74721a(0.4f, 1.0f, f3);
        }

        /* JADX INFO: renamed from: c */
        protected float mo77156c(float f3, float f4) {
            return 1.0f;
        }

        /* JADX INFO: renamed from: d */
        public void m77157d(float f3, float f4, View view) {
            view.setScaleX(m77155b(f3, f4));
            view.setScaleY(mo77156c(f3, f4));
            view.setAlpha(m77154a(f3, f4));
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class ActiveIndicatorUnlabeledTransform extends ActiveIndicatorTransform {
        private ActiveIndicatorUnlabeledTransform() {
            super();
        }

        @Override // com.google.android.material.navigation.NavigationBarItemView.ActiveIndicatorTransform
        /* JADX INFO: renamed from: c */
        protected float mo77156c(float f3, float f4) {
            return m77155b(f3, f4);
        }
    }

    static {
        f83845J = new ActiveIndicatorTransform();
        f83846K = new ActiveIndicatorUnlabeledTransform();
    }

    public NavigationBarItemView(Context context) {
        super(context);
        this.f83855b = false;
        this.f83872t = -1;
        this.f83873u = 0;
        this.f83847A = f83845J;
        this.f83848B = 0.0f;
        this.f83849C = false;
        this.f83850D = 0;
        this.f83851E = 0;
        this.f83852F = false;
        this.f83853G = 0;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.f83866n = (FrameLayout) findViewById(com.google.android.material.R.id.f81422a0);
        this.f83867o = findViewById(com.google.android.material.R.id.f81420Z);
        ImageView imageView = (ImageView) findViewById(com.google.android.material.R.id.f81424b0);
        this.f83868p = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(com.google.android.material.R.id.f81426c0);
        this.f83869q = viewGroup;
        TextView textView = (TextView) findViewById(com.google.android.material.R.id.f81430e0);
        this.f83870r = textView;
        TextView textView2 = (TextView) findViewById(com.google.android.material.R.id.f81428d0);
        this.f83871s = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.f83858f = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.f83859g = viewGroup.getPaddingBottom();
        this.f83860h = getResources().getDimensionPixelSize(com.google.android.material.R.dimen.f81313F);
        ViewCompat.m27873G0(textView, 2);
        ViewCompat.m27873G0(textView2, 2);
        setFocusable(true);
        m77134e(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.google.android.material.navigation.NavigationBarItemView.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                    if (NavigationBarItemView.this.f83868p.getVisibility() == 0) {
                        NavigationBarItemView navigationBarItemView = NavigationBarItemView.this;
                        navigationBarItemView.m77148w(navigationBarItemView.f83868p);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    private void m77134e(float f3, float f4) {
        this.f83861i = f3 - f4;
        this.f83862j = (f4 * 1.0f) / f3;
        this.f83863k = (f3 * 1.0f) / f4;
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.f83866n;
        return frameLayout != null ? frameLayout : this.f83868p;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i3 = 0;
        for (int i4 = 0; i4 < iIndexOfChild; i4++) {
            View childAt = viewGroup.getChildAt(i4);
            if ((childAt instanceof NavigationBarItemView) && childAt.getVisibility() == 0) {
                i3++;
            }
        }
        return i3;
    }

    private int getSuggestedIconHeight() {
        return ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin + getIconOrContainer().getMeasuredHeight();
    }

    private int getSuggestedIconWidth() {
        BadgeDrawable badgeDrawable = this.f83854H;
        int minimumWidth = badgeDrawable == null ? 0 : badgeDrawable.getMinimumWidth() - this.f83854H.m74936l();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.leftMargin) + this.f83868p.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.rightMargin);
    }

    /* JADX INFO: renamed from: h */
    private static Drawable m77135h(ColorStateList colorStateList) {
        return new RippleDrawable(RippleUtils.m77373a(colorStateList), null, null);
    }

    /* JADX INFO: renamed from: i */
    private FrameLayout m77136i(View view) {
        ImageView imageView = this.f83868p;
        if (view == imageView && BadgeUtils.f82352a) {
            return (FrameLayout) imageView.getParent();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private boolean m77137j() {
        return this.f83854H != null;
    }

    /* JADX INFO: renamed from: l */
    private boolean m77138l() {
        return this.f83852F && this.f83864l == 2;
    }

    /* JADX INFO: renamed from: m */
    private void m77139m(final float f3) {
        if (!this.f83849C || !this.f83855b || !ViewCompat.m27908Y(this)) {
            m77142q(f3, f3);
            return;
        }
        ValueAnimator valueAnimator = this.f83878z;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f83878z = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f83848B, f3);
        this.f83878z = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.navigation.NavigationBarItemView.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                NavigationBarItemView.this.m77142q(((Float) valueAnimator2.getAnimatedValue()).floatValue(), f3);
            }
        });
        this.f83878z.setInterpolator(MotionUtils.m77124g(getContext(), com.google.android.material.R.attr.f81209f0, AnimationUtils.f82172b));
        this.f83878z.setDuration(MotionUtils.m77123f(getContext(), com.google.android.material.R.attr.f81193V, getResources().getInteger(com.google.android.material.R.integer.f81468b)));
        this.f83878z.start();
    }

    /* JADX INFO: renamed from: n */
    private void m77140n() {
        MenuItemImpl menuItemImpl = this.f83874v;
        if (menuItemImpl != null) {
            setChecked(menuItemImpl.isChecked());
        }
    }

    /* JADX INFO: renamed from: o */
    private void m77141o() {
        Drawable drawableM77135h = this.f83857d;
        RippleDrawable rippleDrawable = null;
        boolean z2 = true;
        if (this.f83856c != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.f83849C && getActiveIndicatorDrawable() != null && this.f83866n != null && activeIndicatorDrawable != null) {
                rippleDrawable = new RippleDrawable(RippleUtils.m77377e(this.f83856c), null, activeIndicatorDrawable);
                z2 = false;
            } else if (drawableM77135h == null) {
                drawableM77135h = m77135h(this.f83856c);
            }
        }
        FrameLayout frameLayout = this.f83866n;
        if (frameLayout != null) {
            frameLayout.setPadding(0, 0, 0, 0);
            this.f83866n.setForeground(rippleDrawable);
        }
        ViewCompat.m27861A0(this, drawableM77135h);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m77142q(float f3, float f4) {
        View view = this.f83867o;
        if (view != null) {
            this.f83847A.m77157d(f3, f4, view);
        }
        this.f83848B = f3;
    }

    /* JADX INFO: renamed from: r */
    private static void m77143r(TextView textView, int i3) {
        TextViewCompat.m28767o(textView, i3);
        int iM77347i = MaterialResources.m77347i(textView.getContext(), i3, 0);
        if (iM77347i != 0) {
            textView.setTextSize(0, iM77347i);
        }
    }

    /* JADX INFO: renamed from: s */
    private static void m77144s(View view, float f3, float f4, int i3) {
        view.setScaleX(f3);
        view.setScaleY(f4);
        view.setVisibility(i3);
    }

    /* JADX INFO: renamed from: t */
    private static void m77145t(View view, int i3, int i4) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i3;
        layoutParams.bottomMargin = i3;
        layoutParams.gravity = i4;
        view.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: u */
    private void m77146u(View view) {
        if (m77137j() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            BadgeUtils.m75043c(this.f83854H, view, m77136i(view));
        }
    }

    /* JADX INFO: renamed from: v */
    private void m77147v(View view) {
        if (m77137j()) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                BadgeUtils.m75046f(this.f83854H, view);
            }
            this.f83854H = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public void m77148w(View view) {
        if (m77137j()) {
            BadgeUtils.m75047g(this.f83854H, view, m77136i(view));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public void m77149x(int i3) {
        if (this.f83867o == null || i3 <= 0) {
            return;
        }
        int iMin = Math.min(this.f83850D, i3 - (this.f83853G * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f83867o.getLayoutParams();
        layoutParams.height = m77138l() ? iMin : this.f83851E;
        layoutParams.width = iMin;
        this.f83867o.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: y */
    private void m77150y() {
        if (m77138l()) {
            this.f83847A = f83846K;
        } else {
            this.f83847A = f83845J;
        }
    }

    /* JADX INFO: renamed from: z */
    private static void m77151z(View view, int i3) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.f83866n;
        if (frameLayout != null && this.f83849C) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: f */
    void m77152f() {
        m77153p();
        this.f83874v = null;
        this.f83848B = 0.0f;
        this.f83855b = false;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* JADX INFO: renamed from: g */
    public boolean mo1015g() {
        return false;
    }

    @Nullable
    public Drawable getActiveIndicatorDrawable() {
        View view = this.f83867o;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    @Nullable
    public BadgeDrawable getBadge() {
        return this.f83854H;
    }

    @DrawableRes
    protected int getItemBackgroundResId() {
        return com.google.android.material.R.drawable.mtrl_navigation_bar_item_background;
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    @Nullable
    public MenuItemImpl getItemData() {
        return this.f83874v;
    }

    @DimenRes
    protected int getItemDefaultMarginResId() {
        return com.google.android.material.R.dimen.f81310D0;
    }

    @LayoutRes
    protected abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.f83872t;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumHeight() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f83869q.getLayoutParams();
        return getSuggestedIconHeight() + (this.f83869q.getVisibility() == 0 ? this.f83860h : 0) + layoutParams.topMargin + this.f83869q.getMeasuredHeight() + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    protected int getSuggestedMinimumWidth() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f83869q.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), layoutParams.leftMargin + this.f83869q.getMeasuredWidth() + layoutParams.rightMargin);
    }

    @Override // androidx.appcompat.view.menu.MenuView.ItemView
    /* JADX INFO: renamed from: k */
    public void mo1016k(MenuItemImpl menuItemImpl, int i3) {
        this.f83874v = menuItemImpl;
        setCheckable(menuItemImpl.isCheckable());
        setChecked(menuItemImpl.isChecked());
        setEnabled(menuItemImpl.isEnabled());
        setIcon(menuItemImpl.getIcon());
        setTitle(menuItemImpl.getTitle());
        setId(menuItemImpl.getItemId());
        if (!TextUtils.isEmpty(menuItemImpl.getContentDescription())) {
            setContentDescription(menuItemImpl.getContentDescription());
        }
        CharSequence tooltipText = !TextUtils.isEmpty(menuItemImpl.getTooltipText()) ? menuItemImpl.getTooltipText() : menuItemImpl.getTitle();
        if (Build.VERSION.SDK_INT > 23) {
            TooltipCompat.m1915a(this, tooltipText);
        }
        setVisibility(menuItemImpl.isVisible() ? 0 : 8);
        this.f83855b = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 1);
        MenuItemImpl menuItemImpl = this.f83874v;
        if (menuItemImpl != null && menuItemImpl.isCheckable() && this.f83874v.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f83844I);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        BadgeDrawable badgeDrawable = this.f83854H;
        if (badgeDrawable != null && badgeDrawable.isVisible()) {
            CharSequence title = this.f83874v.getTitle();
            if (!TextUtils.isEmpty(this.f83874v.getContentDescription())) {
                title = this.f83874v.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.f83854H.m74934i()));
        }
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatM28299g1 = AccessibilityNodeInfoCompat.m28299g1(accessibilityNodeInfo);
        accessibilityNodeInfoCompatM28299g1.m28388s0(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m28434a(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            accessibilityNodeInfoCompatM28299g1.m28385q0(false);
            accessibilityNodeInfoCompatM28299g1.m28368f0(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36134i);
        }
        accessibilityNodeInfoCompatM28299g1.m28335P0(getResources().getString(com.google.android.material.R.string.f81543h));
    }

    @Override // android.view.View
    protected void onSizeChanged(final int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        post(new Runnable() { // from class: com.google.android.material.navigation.NavigationBarItemView.2
            @Override // java.lang.Runnable
            public void run() {
                NavigationBarItemView.this.m77149x(i3);
            }
        });
    }

    /* JADX INFO: renamed from: p */
    void m77153p() {
        m77147v(this.f83868p);
    }

    public void setActiveIndicatorDrawable(@Nullable Drawable drawable) {
        View view = this.f83867o;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        m77141o();
    }

    public void setActiveIndicatorEnabled(boolean z2) {
        this.f83849C = z2;
        m77141o();
        View view = this.f83867o;
        if (view != null) {
            view.setVisibility(z2 ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i3) {
        this.f83851E = i3;
        m77149x(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i3) {
        if (this.f83860h != i3) {
            this.f83860h = i3;
            m77140n();
        }
    }

    public void setActiveIndicatorMarginHorizontal(@Px int i3) {
        this.f83853G = i3;
        m77149x(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z2) {
        this.f83852F = z2;
    }

    public void setActiveIndicatorWidth(int i3) {
        this.f83850D = i3;
        m77149x(getWidth());
    }

    void setBadge(@NonNull BadgeDrawable badgeDrawable) {
        if (this.f83854H == badgeDrawable) {
            return;
        }
        if (m77137j() && this.f83868p != null) {
            Log.w("NavigationBar", "Multiple badges shouldn't be attached to one item.");
            m77147v(this.f83868p);
        }
        this.f83854H = badgeDrawable;
        ImageView imageView = this.f83868p;
        if (imageView != null) {
            m77146u(imageView);
        }
    }

    public void setCheckable(boolean z2) {
        refreshDrawableState();
    }

    public void setChecked(boolean z2) {
        TextView textView = this.f83871s;
        textView.setPivotX(textView.getWidth() / 2);
        TextView textView2 = this.f83871s;
        textView2.setPivotY(textView2.getBaseline());
        TextView textView3 = this.f83870r;
        textView3.setPivotX(textView3.getWidth() / 2);
        TextView textView4 = this.f83870r;
        textView4.setPivotY(textView4.getBaseline());
        m77139m(z2 ? 1.0f : 0.0f);
        int i3 = this.f83864l;
        if (i3 != -1) {
            if (i3 == 0) {
                if (z2) {
                    m77145t(getIconOrContainer(), this.f83858f, 49);
                    m77151z(this.f83869q, this.f83859g);
                    this.f83871s.setVisibility(0);
                } else {
                    m77145t(getIconOrContainer(), this.f83858f, 17);
                    m77151z(this.f83869q, 0);
                    this.f83871s.setVisibility(4);
                }
                this.f83870r.setVisibility(4);
            } else if (i3 == 1) {
                m77151z(this.f83869q, this.f83859g);
                if (z2) {
                    m77145t(getIconOrContainer(), (int) (this.f83858f + this.f83861i), 49);
                    m77144s(this.f83871s, 1.0f, 1.0f, 0);
                    TextView textView5 = this.f83870r;
                    float f3 = this.f83862j;
                    m77144s(textView5, f3, f3, 4);
                } else {
                    m77145t(getIconOrContainer(), this.f83858f, 49);
                    TextView textView6 = this.f83871s;
                    float f4 = this.f83863k;
                    m77144s(textView6, f4, f4, 4);
                    m77144s(this.f83870r, 1.0f, 1.0f, 0);
                }
            } else if (i3 == 2) {
                m77145t(getIconOrContainer(), this.f83858f, 17);
                this.f83871s.setVisibility(8);
                this.f83870r.setVisibility(8);
            }
        } else if (this.f83865m) {
            if (z2) {
                m77145t(getIconOrContainer(), this.f83858f, 49);
                m77151z(this.f83869q, this.f83859g);
                this.f83871s.setVisibility(0);
            } else {
                m77145t(getIconOrContainer(), this.f83858f, 17);
                m77151z(this.f83869q, 0);
                this.f83871s.setVisibility(4);
            }
            this.f83870r.setVisibility(4);
        } else {
            m77151z(this.f83869q, this.f83859g);
            if (z2) {
                m77145t(getIconOrContainer(), (int) (this.f83858f + this.f83861i), 49);
                m77144s(this.f83871s, 1.0f, 1.0f, 0);
                TextView textView7 = this.f83870r;
                float f5 = this.f83862j;
                m77144s(textView7, f5, f5, 4);
            } else {
                m77145t(getIconOrContainer(), this.f83858f, 49);
                TextView textView8 = this.f83871s;
                float f6 = this.f83863k;
                m77144s(textView8, f6, f6, 4);
                m77144s(this.f83870r, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z2);
    }

    @Override // android.view.View
    public void setEnabled(boolean z2) {
        super.setEnabled(z2);
        this.f83870r.setEnabled(z2);
        this.f83871s.setEnabled(z2);
        this.f83868p.setEnabled(z2);
        if (z2) {
            ViewCompat.m27891P0(this, PointerIconCompat.m27832b(getContext(), 1002));
        } else {
            ViewCompat.m27891P0(this, null);
        }
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (drawable == this.f83876x) {
            return;
        }
        this.f83876x = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = DrawableCompat.m27199r(drawable).mutate();
            this.f83877y = drawable;
            ColorStateList colorStateList = this.f83875w;
            if (colorStateList != null) {
                DrawableCompat.m27196o(drawable, colorStateList);
            }
        }
        this.f83868p.setImageDrawable(drawable);
    }

    public void setIconSize(int i3) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f83868p.getLayoutParams();
        layoutParams.width = i3;
        layoutParams.height = i3;
        this.f83868p.setLayoutParams(layoutParams);
    }

    public void setIconTintList(@Nullable ColorStateList colorStateList) {
        Drawable drawable;
        this.f83875w = colorStateList;
        if (this.f83874v == null || (drawable = this.f83877y) == null) {
            return;
        }
        DrawableCompat.m27196o(drawable, colorStateList);
        this.f83877y.invalidateSelf();
    }

    public void setItemBackground(int i3) {
        setItemBackground(i3 == 0 ? null : ContextCompat.getDrawable(getContext(), i3));
    }

    public void setItemBackground(@Nullable Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.f83857d = drawable;
        m77141o();
    }

    public void setItemPaddingBottom(int i3) {
        if (this.f83859g != i3) {
            this.f83859g = i3;
            m77140n();
        }
    }

    public void setItemPaddingTop(int i3) {
        if (this.f83858f != i3) {
            this.f83858f = i3;
            m77140n();
        }
    }

    public void setItemPosition(int i3) {
        this.f83872t = i3;
    }

    public void setItemRippleColor(@Nullable ColorStateList colorStateList) {
        this.f83856c = colorStateList;
        m77141o();
    }

    public void setLabelVisibilityMode(int i3) {
        if (this.f83864l != i3) {
            this.f83864l = i3;
            m77150y();
            m77149x(getWidth());
            m77140n();
        }
    }

    public void setShifting(boolean z2) {
        if (this.f83865m != z2) {
            this.f83865m = z2;
            m77140n();
        }
    }

    public void setTextAppearanceActive(@StyleRes int i3) {
        this.f83873u = i3;
        m77143r(this.f83871s, i3);
        m77134e(this.f83870r.getTextSize(), this.f83871s.getTextSize());
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z2) {
        setTextAppearanceActive(this.f83873u);
        TextView textView = this.f83871s;
        textView.setTypeface(textView.getTypeface(), z2 ? 1 : 0);
    }

    public void setTextAppearanceInactive(@StyleRes int i3) {
        m77143r(this.f83870r, i3);
        m77134e(this.f83870r.getTextSize(), this.f83871s.getTextSize());
    }

    public void setTextColor(@Nullable ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f83870r.setTextColor(colorStateList);
            this.f83871s.setTextColor(colorStateList);
        }
    }

    public void setTitle(@Nullable CharSequence charSequence) {
        this.f83870r.setText(charSequence);
        this.f83871s.setText(charSequence);
        MenuItemImpl menuItemImpl = this.f83874v;
        if (menuItemImpl == null || TextUtils.isEmpty(menuItemImpl.getContentDescription())) {
            setContentDescription(charSequence);
        }
        MenuItemImpl menuItemImpl2 = this.f83874v;
        if (menuItemImpl2 != null && !TextUtils.isEmpty(menuItemImpl2.getTooltipText())) {
            charSequence = this.f83874v.getTooltipText();
        }
        if (Build.VERSION.SDK_INT > 23) {
            TooltipCompat.m1915a(this, charSequence);
        }
    }
}
