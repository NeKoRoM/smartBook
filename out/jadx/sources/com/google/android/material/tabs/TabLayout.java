package com.google.android.material.tabs;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.TooltipCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.util.Pools;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.core.view.PointerIconCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.TextViewCompat;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.R;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.badge.BadgeUtils;
import com.google.android.material.drawable.DrawableUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
@ViewPager.DecorView
public class TabLayout extends HorizontalScrollView {

    /* JADX INFO: renamed from: c0 */
    private static final int f84673c0 = R.style.f81604t;

    /* JADX INFO: renamed from: d0 */
    private static final Pools.Pool f84674d0 = new Pools.SynchronizedPool(16);

    /* JADX INFO: renamed from: A */
    private final int f84675A;

    /* JADX INFO: renamed from: B */
    private int f84676B;

    /* JADX INFO: renamed from: C */
    int f84677C;

    /* JADX INFO: renamed from: D */
    int f84678D;

    /* JADX INFO: renamed from: E */
    int f84679E;

    /* JADX INFO: renamed from: F */
    int f84680F;

    /* JADX INFO: renamed from: G */
    boolean f84681G;

    /* JADX INFO: renamed from: H */
    boolean f84682H;

    /* JADX INFO: renamed from: I */
    int f84683I;

    /* JADX INFO: renamed from: J */
    int f84684J;

    /* JADX INFO: renamed from: K */
    boolean f84685K;

    /* JADX INFO: renamed from: L */
    private TabIndicatorInterpolator f84686L;

    /* JADX INFO: renamed from: M */
    private final TimeInterpolator f84687M;

    /* JADX INFO: renamed from: N */
    private BaseOnTabSelectedListener f84688N;

    /* JADX INFO: renamed from: O */
    private final ArrayList f84689O;

    /* JADX INFO: renamed from: P */
    private BaseOnTabSelectedListener f84690P;

    /* JADX INFO: renamed from: Q */
    private ValueAnimator f84691Q;

    /* JADX INFO: renamed from: R */
    ViewPager f84692R;

    /* JADX INFO: renamed from: S */
    private PagerAdapter f84693S;

    /* JADX INFO: renamed from: T */
    private DataSetObserver f84694T;

    /* JADX INFO: renamed from: U */
    private TabLayoutOnPageChangeListener f84695U;

    /* JADX INFO: renamed from: V */
    private AdapterChangeListener f84696V;

    /* JADX INFO: renamed from: W */
    private boolean f84697W;

    /* JADX INFO: renamed from: a0 */
    private int f84698a0;

    /* JADX INFO: renamed from: b */
    int f84699b;

    /* JADX INFO: renamed from: b0 */
    private final Pools.Pool f84700b0;

    /* JADX INFO: renamed from: c */
    private final ArrayList f84701c;

    /* JADX INFO: renamed from: d */
    private Tab f84702d;

    /* JADX INFO: renamed from: f */
    final SlidingTabIndicator f84703f;

    /* JADX INFO: renamed from: g */
    int f84704g;

    /* JADX INFO: renamed from: h */
    int f84705h;

    /* JADX INFO: renamed from: i */
    int f84706i;

    /* JADX INFO: renamed from: j */
    int f84707j;

    /* JADX INFO: renamed from: k */
    private final int f84708k;

    /* JADX INFO: renamed from: l */
    private final int f84709l;

    /* JADX INFO: renamed from: m */
    private int f84710m;

    /* JADX INFO: renamed from: n */
    ColorStateList f84711n;

    /* JADX INFO: renamed from: o */
    ColorStateList f84712o;

    /* JADX INFO: renamed from: p */
    ColorStateList f84713p;

    /* JADX INFO: renamed from: q */
    Drawable f84714q;

    /* JADX INFO: renamed from: r */
    private int f84715r;

    /* JADX INFO: renamed from: s */
    PorterDuff.Mode f84716s;

    /* JADX INFO: renamed from: t */
    float f84717t;

    /* JADX INFO: renamed from: u */
    float f84718u;

    /* JADX INFO: renamed from: v */
    float f84719v;

    /* JADX INFO: renamed from: w */
    final int f84720w;

    /* JADX INFO: renamed from: x */
    int f84721x;

    /* JADX INFO: renamed from: y */
    private final int f84722y;

    /* JADX INFO: renamed from: z */
    private final int f84723z;

    /* JADX INFO: loaded from: classes5.dex */
    private class AdapterChangeListener implements ViewPager.OnAdapterChangeListener {

        /* JADX INFO: renamed from: a */
        private boolean f84725a;

        AdapterChangeListener() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
        /* JADX INFO: renamed from: a */
        public void mo41263a(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f84692R == viewPager) {
                tabLayout.m78097M(pagerAdapter2, this.f84725a);
            }
        }

        /* JADX INFO: renamed from: b */
        void m78110b(boolean z2) {
            this.f84725a = z2;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Deprecated
    public interface BaseOnTabSelectedListener<T extends Tab> {
        /* JADX INFO: renamed from: a */
        void mo78111a(Tab tab);

        /* JADX INFO: renamed from: b */
        void mo78112b(Tab tab);

        /* JADX INFO: renamed from: c */
        void mo78113c(Tab tab);
    }

    /* JADX INFO: loaded from: classes8.dex */
    public @interface LabelVisibility {
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Mode {
    }

    /* JADX INFO: loaded from: classes8.dex */
    public interface OnTabSelectedListener extends BaseOnTabSelectedListener<Tab> {
    }

    /* JADX INFO: loaded from: classes8.dex */
    private class PagerAdapterObserver extends DataSetObserver {
        PagerAdapterObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.m78091F();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.m78091F();
        }
    }

    class SlidingTabIndicator extends LinearLayout {

        /* JADX INFO: renamed from: b */
        ValueAnimator f84728b;

        /* JADX INFO: renamed from: c */
        private int f84729c;

        SlidingTabIndicator(Context context) {
            super(context);
            this.f84729c = -1;
            setWillNotDraw(false);
        }

        /* JADX INFO: renamed from: e */
        private void m78116e() {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f84699b == -1) {
                tabLayout.f84699b = tabLayout.getSelectedTabPosition();
            }
            m78117f(TabLayout.this.f84699b);
        }

        /* JADX INFO: renamed from: f */
        private void m78117f(int i3) {
            if (TabLayout.this.f84698a0 == 0 || (TabLayout.this.getTabSelectedIndicator().getBounds().left == -1 && TabLayout.this.getTabSelectedIndicator().getBounds().right == -1)) {
                View childAt = getChildAt(i3);
                TabIndicatorInterpolator tabIndicatorInterpolator = TabLayout.this.f84686L;
                TabLayout tabLayout = TabLayout.this;
                tabIndicatorInterpolator.m78061c(tabLayout, childAt, tabLayout.f84714q);
                TabLayout.this.f84699b = i3;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public void m78118g() {
            m78117f(TabLayout.this.getSelectedTabPosition());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public void m78119j(View view, View view2, float f3) {
            if (view == null || view.getWidth() <= 0) {
                Drawable drawable = TabLayout.this.f84714q;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.f84714q.getBounds().bottom);
            } else {
                TabIndicatorInterpolator tabIndicatorInterpolator = TabLayout.this.f84686L;
                TabLayout tabLayout = TabLayout.this;
                tabIndicatorInterpolator.mo78058d(tabLayout, view, view2, f3, tabLayout.f84714q);
            }
            ViewCompat.m27938m0(this);
        }

        /* JADX INFO: renamed from: k */
        private void m78120k(boolean z2, int i3, int i4) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f84699b == i3) {
                return;
            }
            final View childAt = getChildAt(tabLayout.getSelectedTabPosition());
            final View childAt2 = getChildAt(i3);
            if (childAt2 == null) {
                m78118g();
                return;
            }
            TabLayout.this.f84699b = i3;
            ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.tabs.TabLayout.SlidingTabIndicator.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    SlidingTabIndicator.this.m78119j(childAt, childAt2, valueAnimator.getAnimatedFraction());
                }
            };
            if (!z2) {
                this.f84728b.removeAllUpdateListeners();
                this.f84728b.addUpdateListener(animatorUpdateListener);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f84728b = valueAnimator;
            valueAnimator.setInterpolator(TabLayout.this.f84687M);
            valueAnimator.setDuration(i4);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(animatorUpdateListener);
            valueAnimator.start();
        }

        /* JADX INFO: renamed from: c */
        void m78121c(int i3, int i4) {
            ValueAnimator valueAnimator = this.f84728b;
            if (valueAnimator != null && valueAnimator.isRunning() && TabLayout.this.f84699b != i3) {
                this.f84728b.cancel();
            }
            m78120k(true, i3, i4);
        }

        /* JADX INFO: renamed from: d */
        boolean m78122d() {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (getChildAt(i3).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            int height;
            int iHeight = TabLayout.this.f84714q.getBounds().height();
            if (iHeight < 0) {
                iHeight = TabLayout.this.f84714q.getIntrinsicHeight();
            }
            int i3 = TabLayout.this.f84679E;
            if (i3 == 0) {
                height = getHeight() - iHeight;
                iHeight = getHeight();
            } else if (i3 != 1) {
                height = 0;
                if (i3 != 2) {
                    iHeight = i3 != 3 ? 0 : getHeight();
                }
            } else {
                height = (getHeight() - iHeight) / 2;
                iHeight = (getHeight() + iHeight) / 2;
            }
            if (TabLayout.this.f84714q.getBounds().width() > 0) {
                Rect bounds = TabLayout.this.f84714q.getBounds();
                TabLayout.this.f84714q.setBounds(bounds.left, height, bounds.right, iHeight);
                TabLayout.this.f84714q.draw(canvas);
            }
            super.draw(canvas);
        }

        /* JADX INFO: renamed from: h */
        void m78123h(int i3, float f3) {
            TabLayout.this.f84699b = Math.round(i3 + f3);
            ValueAnimator valueAnimator = this.f84728b;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f84728b.cancel();
            }
            m78119j(getChildAt(i3), getChildAt(i3 + 1), f3);
        }

        /* JADX INFO: renamed from: i */
        void m78124i(int i3) {
            Rect bounds = TabLayout.this.f84714q.getBounds();
            TabLayout.this.f84714q.setBounds(bounds.left, 0, bounds.right, i3);
            requestLayout();
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
            super.onLayout(z2, i3, i4, i5, i6);
            ValueAnimator valueAnimator = this.f84728b;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                m78116e();
            } else {
                m78120k(false, TabLayout.this.getSelectedTabPosition(), -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i3, int i4) {
            super.onMeasure(i3, i4);
            if (View.MeasureSpec.getMode(i3) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            boolean z2 = true;
            if (tabLayout.f84677C == 1 || tabLayout.f84680F == 2) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i5 = 0; i5 < childCount; i5++) {
                    View childAt = getChildAt(i5);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (((int) ViewUtils.m77042g(getContext(), 16)) * 2)) {
                    boolean z3 = false;
                    for (int i6 = 0; i6 < childCount; i6++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i6).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                            layoutParams.width = iMax;
                            layoutParams.weight = 0.0f;
                            z3 = true;
                        }
                    }
                    z2 = z3;
                } else {
                    TabLayout tabLayout2 = TabLayout.this;
                    tabLayout2.f84677C = 0;
                    tabLayout2.m78102U(false);
                }
                if (z2) {
                    super.onMeasure(i3, i4);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i3) {
            super.onRtlPropertiesChanged(i3);
            if (Build.VERSION.SDK_INT >= 23 || this.f84729c == i3) {
                return;
            }
            requestLayout();
            this.f84729c = i3;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static class Tab {

        /* JADX INFO: renamed from: a */
        private Object f84734a;

        /* JADX INFO: renamed from: b */
        private Drawable f84735b;

        /* JADX INFO: renamed from: c */
        private CharSequence f84736c;

        /* JADX INFO: renamed from: d */
        private CharSequence f84737d;

        /* JADX INFO: renamed from: f */
        private View f84739f;

        /* JADX INFO: renamed from: h */
        public TabLayout f84741h;

        /* JADX INFO: renamed from: i */
        public TabView f84742i;

        /* JADX INFO: renamed from: e */
        private int f84738e = -1;

        /* JADX INFO: renamed from: g */
        private int f84740g = 1;

        /* JADX INFO: renamed from: j */
        private int f84743j = -1;

        /* JADX INFO: renamed from: e */
        public View m78129e() {
            return this.f84739f;
        }

        /* JADX INFO: renamed from: f */
        public Drawable m78130f() {
            return this.f84735b;
        }

        /* JADX INFO: renamed from: g */
        public int m78131g() {
            return this.f84738e;
        }

        /* JADX INFO: renamed from: h */
        public int m78132h() {
            return this.f84740g;
        }

        /* JADX INFO: renamed from: i */
        public CharSequence m78133i() {
            return this.f84736c;
        }

        /* JADX INFO: renamed from: j */
        public boolean m78134j() {
            TabLayout tabLayout = this.f84741h;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            int selectedTabPosition = tabLayout.getSelectedTabPosition();
            return selectedTabPosition != -1 && selectedTabPosition == this.f84738e;
        }

        /* JADX INFO: renamed from: k */
        void m78135k() {
            this.f84741h = null;
            this.f84742i = null;
            this.f84734a = null;
            this.f84735b = null;
            this.f84743j = -1;
            this.f84736c = null;
            this.f84737d = null;
            this.f84738e = -1;
            this.f84739f = null;
        }

        /* JADX INFO: renamed from: l */
        public void m78136l() {
            TabLayout tabLayout = this.f84741h;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.m78095K(this);
        }

        /* JADX INFO: renamed from: m */
        public Tab m78137m(CharSequence charSequence) {
            this.f84737d = charSequence;
            m78143s();
            return this;
        }

        /* JADX INFO: renamed from: n */
        public Tab m78138n(int i3) {
            return m78139o(LayoutInflater.from(this.f84742i.getContext()).inflate(i3, (ViewGroup) this.f84742i, false));
        }

        /* JADX INFO: renamed from: o */
        public Tab m78139o(View view) {
            this.f84739f = view;
            m78143s();
            return this;
        }

        /* JADX INFO: renamed from: p */
        public Tab m78140p(Drawable drawable) {
            this.f84735b = drawable;
            TabLayout tabLayout = this.f84741h;
            if (tabLayout.f84677C == 1 || tabLayout.f84680F == 2) {
                tabLayout.m78102U(true);
            }
            m78143s();
            if (BadgeUtils.f82352a && this.f84742i.m78156l() && this.f84742i.f84751g.isVisible()) {
                this.f84742i.invalidate();
            }
            return this;
        }

        /* JADX INFO: renamed from: q */
        void m78141q(int i3) {
            this.f84738e = i3;
        }

        /* JADX INFO: renamed from: r */
        public Tab m78142r(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f84737d) && !TextUtils.isEmpty(charSequence)) {
                this.f84742i.setContentDescription(charSequence);
            }
            this.f84736c = charSequence;
            m78143s();
            return this;
        }

        /* JADX INFO: renamed from: s */
        void m78143s() {
            TabView tabView = this.f84742i;
            if (tabView != null) {
                tabView.m78166t();
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface TabGravity {
    }

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface TabIndicatorAnimationMode {
    }

    /* JADX INFO: loaded from: classes.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface TabIndicatorGravity {
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class TabLayoutOnPageChangeListener implements ViewPager.OnPageChangeListener {

        /* JADX INFO: renamed from: a */
        private final WeakReference f84744a;

        /* JADX INFO: renamed from: b */
        private int f84745b;

        /* JADX INFO: renamed from: c */
        private int f84746c;

        public TabLayoutOnPageChangeListener(TabLayout tabLayout) {
            this.f84744a = new WeakReference(tabLayout);
        }

        /* JADX INFO: renamed from: a */
        void m78144a() {
            this.f84746c = 0;
            this.f84745b = 0;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: b */
        public void mo41264b(int i3) {
            TabLayout tabLayout = (TabLayout) this.f84744a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i3 || i3 >= tabLayout.getTabCount()) {
                return;
            }
            int i4 = this.f84746c;
            tabLayout.m78096L(tabLayout.m78088B(i3), i4 == 0 || (i4 == 2 && this.f84745b == 0));
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: c */
        public void mo41265c(int i3, float f3, int i4) {
            TabLayout tabLayout = (TabLayout) this.f84744a.get();
            if (tabLayout != null) {
                int i5 = this.f84746c;
                tabLayout.m78100P(i3, f3, i5 != 2 || this.f84745b == 1, (i5 == 2 && this.f84745b == 0) ? false : true, false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: d */
        public void mo41266d(int i3) {
            this.f84745b = this.f84746c;
            this.f84746c = i3;
            TabLayout tabLayout = (TabLayout) this.f84744a.get();
            if (tabLayout != null) {
                tabLayout.m78103V(this.f84746c);
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public final class TabView extends LinearLayout {

        /* JADX INFO: renamed from: b */
        private Tab f84747b;

        /* JADX INFO: renamed from: c */
        private TextView f84748c;

        /* JADX INFO: renamed from: d */
        private ImageView f84749d;

        /* JADX INFO: renamed from: f */
        private View f84750f;

        /* JADX INFO: renamed from: g */
        private BadgeDrawable f84751g;

        /* JADX INFO: renamed from: h */
        private View f84752h;

        /* JADX INFO: renamed from: i */
        private TextView f84753i;

        /* JADX INFO: renamed from: j */
        private ImageView f84754j;

        /* JADX INFO: renamed from: k */
        private Drawable f84755k;

        /* JADX INFO: renamed from: l */
        private int f84756l;

        public TabView(Context context) {
            super(context);
            this.f84756l = 2;
            m78163u(context);
            ViewCompat.m27889O0(this, TabLayout.this.f84704g, TabLayout.this.f84705h, TabLayout.this.f84706i, TabLayout.this.f84707j);
            setGravity(17);
            setOrientation(!TabLayout.this.f84681G ? 1 : 0);
            setClickable(true);
            ViewCompat.m27891P0(this, PointerIconCompat.m27832b(getContext(), 1002));
        }

        /* JADX INFO: renamed from: f */
        private void m78150f(final View view) {
            if (view == null) {
                return;
            }
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.google.android.material.tabs.TabLayout.TabView.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                    if (view.getVisibility() == 0) {
                        TabView.this.m78162s(view);
                    }
                }
            });
        }

        /* JADX INFO: renamed from: g */
        private float m78151g(Layout layout, int i3, float f3) {
            return layout.getLineWidth(i3) * (f3 / layout.getPaint().getTextSize());
        }

        @Nullable
        private BadgeDrawable getBadge() {
            return this.f84751g;
        }

        @NonNull
        private BadgeDrawable getOrCreateBadge() {
            if (this.f84751g == null) {
                this.f84751g = BadgeDrawable.m74913d(getContext());
            }
            m78161r();
            BadgeDrawable badgeDrawable = this.f84751g;
            if (badgeDrawable != null) {
                return badgeDrawable;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        /* JADX INFO: renamed from: h */
        private void m78152h(boolean z2) {
            setClipChildren(z2);
            setClipToPadding(z2);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z2);
                viewGroup.setClipToPadding(z2);
            }
        }

        /* JADX INFO: renamed from: i */
        private FrameLayout m78153i() {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return frameLayout;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public void m78154j(Canvas canvas) {
            Drawable drawable = this.f84755k;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.f84755k.draw(canvas);
            }
        }

        /* JADX INFO: renamed from: k */
        private FrameLayout m78155k(View view) {
            if ((view == this.f84749d || view == this.f84748c) && BadgeUtils.f82352a) {
                return (FrameLayout) view.getParent();
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l */
        public boolean m78156l() {
            return this.f84751g != null;
        }

        /* JADX INFO: renamed from: m */
        private void m78157m() {
            ViewGroup viewGroup;
            if (BadgeUtils.f82352a) {
                FrameLayout frameLayoutM78153i = m78153i();
                addView(frameLayoutM78153i, 0);
                viewGroup = frameLayoutM78153i;
            } else {
                viewGroup = this;
            }
            ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(R.layout.f81482e, viewGroup, false);
            this.f84749d = imageView;
            viewGroup.addView(imageView, 0);
        }

        /* JADX INFO: renamed from: n */
        private void m78158n() {
            ViewGroup viewGroup;
            if (BadgeUtils.f82352a) {
                FrameLayout frameLayoutM78153i = m78153i();
                addView(frameLayoutM78153i);
                viewGroup = frameLayoutM78153i;
            } else {
                viewGroup = this;
            }
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(R.layout.f81483f, viewGroup, false);
            this.f84748c = textView;
            viewGroup.addView(textView);
        }

        /* JADX INFO: renamed from: p */
        private void m78159p(View view) {
            if (m78156l() && view != null) {
                m78152h(false);
                BadgeUtils.m75043c(this.f84751g, view, m78155k(view));
                this.f84750f = view;
            }
        }

        /* JADX INFO: renamed from: q */
        private void m78160q() {
            if (m78156l()) {
                m78152h(true);
                View view = this.f84750f;
                if (view != null) {
                    BadgeUtils.m75046f(this.f84751g, view);
                    this.f84750f = null;
                }
            }
        }

        /* JADX INFO: renamed from: r */
        private void m78161r() {
            Tab tab;
            Tab tab2;
            if (m78156l()) {
                if (this.f84752h != null) {
                    m78160q();
                    return;
                }
                if (this.f84749d != null && (tab2 = this.f84747b) != null && tab2.m78130f() != null) {
                    View view = this.f84750f;
                    ImageView imageView = this.f84749d;
                    if (view == imageView) {
                        m78162s(imageView);
                        return;
                    } else {
                        m78160q();
                        m78159p(this.f84749d);
                        return;
                    }
                }
                if (this.f84748c == null || (tab = this.f84747b) == null || tab.m78132h() != 1) {
                    m78160q();
                    return;
                }
                View view2 = this.f84750f;
                TextView textView = this.f84748c;
                if (view2 == textView) {
                    m78162s(textView);
                } else {
                    m78160q();
                    m78159p(this.f84748c);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s */
        public void m78162s(View view) {
            if (m78156l() && view == this.f84750f) {
                BadgeUtils.m75047g(this.f84751g, view, m78155k(view));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public void m78163u(Context context) {
            int i3 = TabLayout.this.f84720w;
            if (i3 != 0) {
                Drawable drawableM875b = AppCompatResources.m875b(context, i3);
                this.f84755k = drawableM875b;
                if (drawableM875b != null && drawableM875b.isStateful()) {
                    this.f84755k.setState(getDrawableState());
                }
            } else {
                this.f84755k = null;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            Drawable rippleDrawable = gradientDrawable;
            if (TabLayout.this.f84713p != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList colorStateListM77373a = RippleUtils.m77373a(TabLayout.this.f84713p);
                boolean z2 = TabLayout.this.f84685K;
                GradientDrawable gradientDrawable3 = gradientDrawable;
                if (z2) {
                    gradientDrawable3 = null;
                }
                rippleDrawable = new RippleDrawable(colorStateListM77373a, gradientDrawable3, z2 ? null : gradientDrawable2);
            }
            ViewCompat.m27861A0(this, rippleDrawable);
            TabLayout.this.invalidate();
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0060  */
        /* JADX INFO: renamed from: x */
        private void m78164x(TextView textView, ImageView imageView, boolean z2) {
            boolean z3;
            Tab tab = this.f84747b;
            Drawable drawableMutate = (tab == null || tab.m78130f() == null) ? null : DrawableCompat.m27199r(this.f84747b.m78130f()).mutate();
            if (drawableMutate != null) {
                DrawableCompat.m27196o(drawableMutate, TabLayout.this.f84712o);
                PorterDuff.Mode mode = TabLayout.this.f84716s;
                if (mode != null) {
                    DrawableCompat.m27197p(drawableMutate, mode);
                }
            }
            Tab tab2 = this.f84747b;
            CharSequence charSequenceM78133i = tab2 != null ? tab2.m78133i() : null;
            if (imageView != null) {
                if (drawableMutate != null) {
                    imageView.setImageDrawable(drawableMutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceM78133i);
            if (textView != null) {
                if (!zIsEmpty) {
                    z3 = this.f84747b.f84740g == 1;
                }
                textView.setText(!zIsEmpty ? charSequenceM78133i : null);
                textView.setVisibility(z3 ? 0 : 8);
                if (!zIsEmpty) {
                    setVisibility(0);
                }
            } else {
                z3 = false;
            }
            if (z2 && imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iM77042g = (z3 && imageView.getVisibility() == 0) ? (int) ViewUtils.m77042g(getContext(), 8) : 0;
                if (TabLayout.this.f84681G) {
                    if (iM77042g != MarginLayoutParamsCompat.m27760a(marginLayoutParams)) {
                        MarginLayoutParamsCompat.m27762c(marginLayoutParams, iM77042g);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iM77042g != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iM77042g;
                    MarginLayoutParamsCompat.m27762c(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            Tab tab3 = this.f84747b;
            CharSequence charSequence = tab3 != null ? tab3.f84737d : null;
            if (Build.VERSION.SDK_INT > 23) {
                if (zIsEmpty) {
                    charSequenceM78133i = charSequence;
                }
                TooltipCompat.m1915a(this, charSequenceM78133i);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f84755k;
            if ((drawable == null || !drawable.isStateful()) ? false : this.f84755k.setState(drawableState)) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        int getContentHeight() {
            View[] viewArr = {this.f84748c, this.f84749d, this.f84752h};
            int iMax = 0;
            int iMin = 0;
            boolean z2 = false;
            for (int i3 = 0; i3 < 3; i3++) {
                View view = viewArr[i3];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z2 ? Math.min(iMin, view.getTop()) : view.getTop();
                    iMax = z2 ? Math.max(iMax, view.getBottom()) : view.getBottom();
                    z2 = true;
                }
            }
            return iMax - iMin;
        }

        int getContentWidth() {
            View[] viewArr = {this.f84748c, this.f84749d, this.f84752h};
            int iMax = 0;
            int iMin = 0;
            boolean z2 = false;
            for (int i3 = 0; i3 < 3; i3++) {
                View view = viewArr[i3];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z2 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z2 ? Math.max(iMax, view.getRight()) : view.getRight();
                    z2 = true;
                }
            }
            return iMax - iMin;
        }

        @Nullable
        public Tab getTab() {
            return this.f84747b;
        }

        /* JADX INFO: renamed from: o */
        void m78165o() {
            setTab(null);
            setSelected(false);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatM28299g1 = AccessibilityNodeInfoCompat.m28299g1(accessibilityNodeInfo);
            BadgeDrawable badgeDrawable = this.f84751g;
            if (badgeDrawable != null && badgeDrawable.isVisible()) {
                accessibilityNodeInfoCompatM28299g1.m28390t0(this.f84751g.m74934i());
            }
            accessibilityNodeInfoCompatM28299g1.m28388s0(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.m28434a(0, 1, this.f84747b.m78131g(), 1, false, isSelected()));
            if (isSelected()) {
                accessibilityNodeInfoCompatM28299g1.m28385q0(false);
                accessibilityNodeInfoCompatM28299g1.m28368f0(AccessibilityNodeInfoCompat.AccessibilityActionCompat.f36134i);
            }
            accessibilityNodeInfoCompatM28299g1.m28335P0(getResources().getString(R.string.f81543h));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i3, int i4) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i3);
            int mode = View.MeasureSpec.getMode(i3);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i3 = View.MeasureSpec.makeMeasureSpec(TabLayout.this.f84721x, Integer.MIN_VALUE);
            }
            super.onMeasure(i3, i4);
            if (this.f84748c != null) {
                float f3 = TabLayout.this.f84717t;
                int i5 = this.f84756l;
                ImageView imageView = this.f84749d;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.f84748c;
                    if (textView != null && textView.getLineCount() > 1) {
                        f3 = TabLayout.this.f84719v;
                    }
                } else {
                    i5 = 1;
                }
                float textSize = this.f84748c.getTextSize();
                int lineCount = this.f84748c.getLineCount();
                int iM28756d = TextViewCompat.m28756d(this.f84748c);
                if (f3 != textSize || (iM28756d >= 0 && i5 != iM28756d)) {
                    if (TabLayout.this.f84680F != 1 || f3 <= textSize || lineCount != 1 || ((layout = this.f84748c.getLayout()) != null && m78151g(layout, 0, f3) <= (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        this.f84748c.setTextSize(0, f3);
                        this.f84748c.setMaxLines(i5);
                        super.onMeasure(i3, i4);
                    }
                }
            }
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.f84747b == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            this.f84747b.m78136l();
            return true;
        }

        @Override // android.view.View
        public void setSelected(boolean z2) {
            isSelected();
            super.setSelected(z2);
            TextView textView = this.f84748c;
            if (textView != null) {
                textView.setSelected(z2);
            }
            ImageView imageView = this.f84749d;
            if (imageView != null) {
                imageView.setSelected(z2);
            }
            View view = this.f84752h;
            if (view != null) {
                view.setSelected(z2);
            }
        }

        void setTab(@Nullable Tab tab) {
            if (tab != this.f84747b) {
                this.f84747b = tab;
                m78166t();
            }
        }

        /* JADX INFO: renamed from: t */
        final void m78166t() {
            m78168w();
            Tab tab = this.f84747b;
            setSelected(tab != null && tab.m78134j());
        }

        /* JADX INFO: renamed from: v */
        final void m78167v() {
            setOrientation(!TabLayout.this.f84681G ? 1 : 0);
            TextView textView = this.f84753i;
            if (textView == null && this.f84754j == null) {
                m78164x(this.f84748c, this.f84749d, true);
            } else {
                m78164x(textView, this.f84754j, false);
            }
        }

        /* JADX INFO: renamed from: w */
        final void m78168w() {
            ViewParent parent;
            Tab tab = this.f84747b;
            View viewM78129e = tab != null ? tab.m78129e() : null;
            if (viewM78129e != null) {
                ViewParent parent2 = viewM78129e.getParent();
                if (parent2 != this) {
                    if (parent2 != null) {
                        ((ViewGroup) parent2).removeView(viewM78129e);
                    }
                    View view = this.f84752h;
                    if (view != null && (parent = view.getParent()) != null) {
                        ((ViewGroup) parent).removeView(this.f84752h);
                    }
                    addView(viewM78129e);
                }
                this.f84752h = viewM78129e;
                TextView textView = this.f84748c;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f84749d;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f84749d.setImageDrawable(null);
                }
                TextView textView2 = (TextView) viewM78129e.findViewById(android.R.id.text1);
                this.f84753i = textView2;
                if (textView2 != null) {
                    this.f84756l = TextViewCompat.m28756d(textView2);
                }
                this.f84754j = (ImageView) viewM78129e.findViewById(android.R.id.icon);
            } else {
                View view2 = this.f84752h;
                if (view2 != null) {
                    removeView(view2);
                    this.f84752h = null;
                }
                this.f84753i = null;
                this.f84754j = null;
            }
            if (this.f84752h == null) {
                if (this.f84749d == null) {
                    m78157m();
                }
                if (this.f84748c == null) {
                    m78158n();
                    this.f84756l = TextViewCompat.m28756d(this.f84748c);
                }
                TextViewCompat.m28767o(this.f84748c, TabLayout.this.f84708k);
                if (!isSelected() || TabLayout.this.f84710m == -1) {
                    TextViewCompat.m28767o(this.f84748c, TabLayout.this.f84709l);
                } else {
                    TextViewCompat.m28767o(this.f84748c, TabLayout.this.f84710m);
                }
                ColorStateList colorStateList = TabLayout.this.f84711n;
                if (colorStateList != null) {
                    this.f84748c.setTextColor(colorStateList);
                }
                m78164x(this.f84748c, this.f84749d, true);
                m78161r();
                m78150f(this.f84749d);
                m78150f(this.f84748c);
            } else {
                TextView textView3 = this.f84753i;
                if (textView3 != null || this.f84754j != null) {
                    m78164x(textView3, this.f84754j, false);
                }
            }
            if (tab == null || TextUtils.isEmpty(tab.f84737d)) {
                return;
            }
            setContentDescription(tab.f84737d);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class ViewPagerOnTabSelectedListener implements OnTabSelectedListener {

        /* JADX INFO: renamed from: a */
        private final ViewPager f84760a;

        public ViewPagerOnTabSelectedListener(ViewPager viewPager) {
            this.f84760a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        /* JADX INFO: renamed from: a */
        public void mo78111a(Tab tab) {
            this.f84760a.setCurrentItem(tab.m78131g());
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        /* JADX INFO: renamed from: b */
        public void mo78112b(Tab tab) {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        /* JADX INFO: renamed from: c */
        public void mo78113c(Tab tab) {
        }
    }

    public TabLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f81249z0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TabLayout(Context context, AttributeSet attributeSet, int i3) {
        int i4 = f84673c0;
        super(MaterialThemeOverlay.m78534c(context, attributeSet, i3, i4), attributeSet, i3);
        this.f84699b = -1;
        this.f84701c = new ArrayList();
        this.f84710m = -1;
        this.f84715r = 0;
        this.f84721x = Integer.MAX_VALUE;
        this.f84683I = -1;
        this.f84689O = new ArrayList();
        this.f84700b0 = new Pools.SimplePool(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        SlidingTabIndicator slidingTabIndicator = new SlidingTabIndicator(context2);
        this.f84703f = slidingTabIndicator;
        super.addView(slidingTabIndicator, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray typedArrayM77018i = ThemeEnforcement.m77018i(context2, attributeSet, R.styleable.f81948f7, i3, i4, R.styleable.f81663E7);
        ColorStateList colorStateListM76552g = DrawableUtils.m76552g(getBackground());
        if (colorStateListM76552g != null) {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            materialShapeDrawable.m77560a0(colorStateListM76552g);
            materialShapeDrawable.m77553P(context2);
            materialShapeDrawable.m77559Z(ViewCompat.m27963z(this));
            ViewCompat.m27861A0(this, materialShapeDrawable);
        }
        setSelectedTabIndicator(MaterialResources.m77343e(context2, typedArrayM77018i, R.styleable.f82014l7));
        setSelectedTabIndicatorColor(typedArrayM77018i.getColor(R.styleable.f82047o7, 0));
        slidingTabIndicator.m78124i(typedArrayM77018i.getDimensionPixelSize(R.styleable.f82080r7, -1));
        setSelectedTabIndicatorGravity(typedArrayM77018i.getInt(R.styleable.f82069q7, 0));
        setTabIndicatorAnimationMode(typedArrayM77018i.getInt(R.styleable.f82036n7, 0));
        setTabIndicatorFullWidth(typedArrayM77018i.getBoolean(R.styleable.f82058p7, true));
        int dimensionPixelSize = typedArrayM77018i.getDimensionPixelSize(R.styleable.f82135w7, 0);
        this.f84707j = dimensionPixelSize;
        this.f84706i = dimensionPixelSize;
        this.f84705h = dimensionPixelSize;
        this.f84704g = dimensionPixelSize;
        this.f84704g = typedArrayM77018i.getDimensionPixelSize(R.styleable.f82168z7, dimensionPixelSize);
        this.f84705h = typedArrayM77018i.getDimensionPixelSize(R.styleable.f81619A7, this.f84705h);
        this.f84706i = typedArrayM77018i.getDimensionPixelSize(R.styleable.f82157y7, this.f84706i);
        this.f84707j = typedArrayM77018i.getDimensionPixelSize(R.styleable.f82146x7, this.f84707j);
        if (ThemeEnforcement.m77016g(context2)) {
            this.f84708k = R.attr.f81169C0;
        } else {
            this.f84708k = R.attr.f81165A0;
        }
        int resourceId = typedArrayM77018i.getResourceId(R.styleable.f81663E7, R.style.f81592h);
        this.f84709l = resourceId;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, androidx.appcompat.R.styleable.f2008c3);
        try {
            this.f84717t = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.appcompat.R.styleable.f2014d3, 0);
            this.f84711n = MaterialResources.m77339a(context2, typedArrayObtainStyledAttributes, androidx.appcompat.R.styleable.f2030g3);
            typedArrayObtainStyledAttributes.recycle();
            if (typedArrayM77018i.hasValue(R.styleable.f81641C7)) {
                this.f84710m = typedArrayM77018i.getResourceId(R.styleable.f81641C7, resourceId);
            }
            int i5 = this.f84710m;
            if (i5 != -1) {
                TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(i5, androidx.appcompat.R.styleable.f2008c3);
                try {
                    this.f84718u = typedArrayObtainStyledAttributes2.getDimensionPixelSize(androidx.appcompat.R.styleable.f2014d3, (int) this.f84717t);
                    ColorStateList colorStateListM77339a = MaterialResources.m77339a(context2, typedArrayObtainStyledAttributes2, androidx.appcompat.R.styleable.f2030g3);
                    if (colorStateListM77339a != null) {
                        this.f84711n = m78082t(this.f84711n.getDefaultColor(), colorStateListM77339a.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListM77339a.getDefaultColor()));
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes2.recycle();
                    throw th;
                }
            }
            if (typedArrayM77018i.hasValue(R.styleable.f81674F7)) {
                this.f84711n = MaterialResources.m77339a(context2, typedArrayM77018i, R.styleable.f81674F7);
            }
            if (typedArrayM77018i.hasValue(R.styleable.f81652D7)) {
                this.f84711n = m78082t(this.f84711n.getDefaultColor(), typedArrayM77018i.getColor(R.styleable.f81652D7, 0));
            }
            this.f84712o = MaterialResources.m77339a(context2, typedArrayM77018i, R.styleable.f81992j7);
            this.f84716s = ViewUtils.m77052q(typedArrayM77018i.getInt(R.styleable.f82003k7, -1), null);
            this.f84713p = MaterialResources.m77339a(context2, typedArrayM77018i, R.styleable.f81630B7);
            this.f84678D = typedArrayM77018i.getInt(R.styleable.f82025m7, 300);
            this.f84687M = MotionUtils.m77124g(context2, R.attr.f81209f0, AnimationUtils.f82172b);
            this.f84722y = typedArrayM77018i.getDimensionPixelSize(R.styleable.f82113u7, -1);
            this.f84723z = typedArrayM77018i.getDimensionPixelSize(R.styleable.f82102t7, -1);
            this.f84720w = typedArrayM77018i.getResourceId(R.styleable.f81959g7, 0);
            this.f84676B = typedArrayM77018i.getDimensionPixelSize(R.styleable.f81970h7, 0);
            this.f84680F = typedArrayM77018i.getInt(R.styleable.f82124v7, 1);
            this.f84677C = typedArrayM77018i.getInt(R.styleable.f81981i7, 0);
            this.f84681G = typedArrayM77018i.getBoolean(R.styleable.f82091s7, false);
            this.f84685K = typedArrayM77018i.getBoolean(R.styleable.f81685G7, false);
            typedArrayM77018i.recycle();
            Resources resources = getResources();
            this.f84719v = resources.getDimensionPixelSize(R.dimen.f81373p);
            this.f84675A = resources.getDimensionPixelSize(R.dimen.f81371o);
            m78079q();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: A */
    private void m78062A() {
        if (this.f84691Q == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f84691Q = valueAnimator;
            valueAnimator.setInterpolator(this.f84687M);
            this.f84691Q.setDuration(this.f84678D);
            this.f84691Q.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.tabs.TabLayout.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    TabLayout.this.scrollTo(((Integer) valueAnimator2.getAnimatedValue()).intValue(), 0);
                }
            });
        }
    }

    /* JADX INFO: renamed from: C */
    private boolean m78063C() {
        return getTabMode() == 0 || getTabMode() == 2;
    }

    /* JADX INFO: renamed from: J */
    private void m78064J(int i3) {
        TabView tabView = (TabView) this.f84703f.getChildAt(i3);
        this.f84703f.removeViewAt(i3);
        if (tabView != null) {
            tabView.m78165o();
            this.f84700b0.mo27661b(tabView);
        }
        requestLayout();
    }

    /* JADX INFO: renamed from: R */
    private void m78065R(ViewPager viewPager, boolean z2, boolean z3) {
        ViewPager viewPager2 = this.f84692R;
        if (viewPager2 != null) {
            TabLayoutOnPageChangeListener tabLayoutOnPageChangeListener = this.f84695U;
            if (tabLayoutOnPageChangeListener != null) {
                viewPager2.mo41293K(tabLayoutOnPageChangeListener);
            }
            AdapterChangeListener adapterChangeListener = this.f84696V;
            if (adapterChangeListener != null) {
                this.f84692R.m41292J(adapterChangeListener);
            }
        }
        BaseOnTabSelectedListener baseOnTabSelectedListener = this.f84690P;
        if (baseOnTabSelectedListener != null) {
            m78094I(baseOnTabSelectedListener);
            this.f84690P = null;
        }
        if (viewPager != null) {
            this.f84692R = viewPager;
            if (this.f84695U == null) {
                this.f84695U = new TabLayoutOnPageChangeListener(this);
            }
            this.f84695U.m78144a();
            viewPager.mo41303c(this.f84695U);
            ViewPagerOnTabSelectedListener viewPagerOnTabSelectedListener = new ViewPagerOnTabSelectedListener(viewPager);
            this.f84690P = viewPagerOnTabSelectedListener;
            m78104g(viewPagerOnTabSelectedListener);
            PagerAdapter adapter = viewPager.getAdapter();
            if (adapter != null) {
                m78097M(adapter, z2);
            }
            if (this.f84696V == null) {
                this.f84696V = new AdapterChangeListener();
            }
            this.f84696V.m78110b(z2);
            viewPager.m41302b(this.f84696V);
            m78098N(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.f84692R = null;
            m78097M(null, false);
        }
        this.f84697W = z3;
    }

    /* JADX INFO: renamed from: S */
    private void m78066S() {
        int size = this.f84701c.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((Tab) this.f84701c.get(i3)).m78143s();
        }
    }

    /* JADX INFO: renamed from: T */
    private void m78067T(LinearLayout.LayoutParams layoutParams) {
        if (this.f84680F == 1 && this.f84677C == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
    }

    @Dimension
    private int getDefaultHeight() {
        int size = this.f84701c.size();
        for (int i3 = 0; i3 < size; i3++) {
            Tab tab = (Tab) this.f84701c.get(i3);
            if (tab != null && tab.m78130f() != null && !TextUtils.isEmpty(tab.m78133i())) {
                if (!this.f84681G) {
                    return 72;
                }
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i3 = this.f84722y;
        if (i3 != -1) {
            return i3;
        }
        int i4 = this.f84680F;
        if (i4 == 0 || i4 == 2) {
            return this.f84675A;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f84703f.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    /* JADX INFO: renamed from: l */
    private void m78074l(TabItem tabItem) {
        Tab tabM78090E = m78090E();
        CharSequence charSequence = tabItem.f84670b;
        if (charSequence != null) {
            tabM78090E.m78142r(charSequence);
        }
        Drawable drawable = tabItem.f84671c;
        if (drawable != null) {
            tabM78090E.m78140p(drawable);
        }
        int i3 = tabItem.f84672d;
        if (i3 != 0) {
            tabM78090E.m78138n(i3);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            tabM78090E.m78137m(tabItem.getContentDescription());
        }
        m78106i(tabM78090E);
    }

    /* JADX INFO: renamed from: m */
    private void m78075m(Tab tab) {
        TabView tabView = tab.f84742i;
        tabView.setSelected(false);
        tabView.setActivated(false);
        this.f84703f.addView(tabView, tab.m78131g(), m78083u());
    }

    /* JADX INFO: renamed from: n */
    private void m78076n(View view) {
        if (!(view instanceof TabItem)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        m78074l((TabItem) view);
    }

    /* JADX INFO: renamed from: o */
    private void m78077o(int i3) {
        if (i3 == -1) {
            return;
        }
        if (getWindowToken() == null || !ViewCompat.m27910Z(this) || this.f84703f.m78122d()) {
            m78098N(i3, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int iM78080r = m78080r(i3, 0.0f);
        if (scrollX != iM78080r) {
            m78062A();
            this.f84691Q.setIntValues(scrollX, iM78080r);
            this.f84691Q.start();
        }
        this.f84703f.m78121c(i3, this.f84678D);
    }

    /* JADX INFO: renamed from: p */
    private void m78078p(int i3) {
        if (i3 == 0) {
            Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
        } else if (i3 == 1) {
            this.f84703f.setGravity(1);
            return;
        } else if (i3 != 2) {
            return;
        }
        this.f84703f.setGravity(8388611);
    }

    /* JADX INFO: renamed from: q */
    private void m78079q() {
        int i3 = this.f84680F;
        ViewCompat.m27889O0(this.f84703f, (i3 == 0 || i3 == 2) ? Math.max(0, this.f84676B - this.f84704g) : 0, 0, 0, 0);
        int i4 = this.f84680F;
        if (i4 == 0) {
            m78078p(this.f84677C);
        } else if (i4 == 1 || i4 == 2) {
            if (this.f84677C == 2) {
                Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
            }
            this.f84703f.setGravity(1);
        }
        m78102U(true);
    }

    /* JADX INFO: renamed from: r */
    private int m78080r(int i3, float f3) {
        View childAt;
        int i4 = this.f84680F;
        if ((i4 != 0 && i4 != 2) || (childAt = this.f84703f.getChildAt(i3)) == null) {
            return 0;
        }
        int i5 = i3 + 1;
        View childAt2 = i5 < this.f84703f.getChildCount() ? this.f84703f.getChildAt(i5) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i6 = (int) ((width + width2) * 0.5f * f3);
        return ViewCompat.m27870F(this) == 0 ? left + i6 : left - i6;
    }

    /* JADX INFO: renamed from: s */
    private void m78081s(Tab tab, int i3) {
        tab.m78141q(i3);
        this.f84701c.add(i3, tab);
        int size = this.f84701c.size();
        int i4 = -1;
        for (int i5 = i3 + 1; i5 < size; i5++) {
            if (((Tab) this.f84701c.get(i5)).m78131g() == this.f84699b) {
                i4 = i5;
            }
            ((Tab) this.f84701c.get(i5)).m78141q(i5);
        }
        this.f84699b = i4;
    }

    private void setSelectedTabView(int i3) {
        int childCount = this.f84703f.getChildCount();
        if (i3 < childCount) {
            int i4 = 0;
            while (i4 < childCount) {
                View childAt = this.f84703f.getChildAt(i4);
                if ((i4 != i3 || childAt.isSelected()) && (i4 == i3 || !childAt.isSelected())) {
                    childAt.setSelected(i4 == i3);
                    childAt.setActivated(i4 == i3);
                } else {
                    childAt.setSelected(i4 == i3);
                    childAt.setActivated(i4 == i3);
                    if (childAt instanceof TabView) {
                        ((TabView) childAt).m78168w();
                    }
                }
                i4++;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private static ColorStateList m78082t(int i3, int i4) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i4, i3});
    }

    /* JADX INFO: renamed from: u */
    private LinearLayout.LayoutParams m78083u() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        m78067T(layoutParams);
        return layoutParams;
    }

    /* JADX INFO: renamed from: w */
    private TabView m78084w(Tab tab) {
        Pools.Pool pool = this.f84700b0;
        TabView tabView = pool != null ? (TabView) pool.mo27660a() : null;
        if (tabView == null) {
            tabView = new TabView(getContext());
        }
        tabView.setTab(tab);
        tabView.setFocusable(true);
        tabView.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(tab.f84737d)) {
            tabView.setContentDescription(tab.f84736c);
        } else {
            tabView.setContentDescription(tab.f84737d);
        }
        return tabView;
    }

    /* JADX INFO: renamed from: x */
    private void m78085x(Tab tab) {
        for (int size = this.f84689O.size() - 1; size >= 0; size--) {
            ((BaseOnTabSelectedListener) this.f84689O.get(size)).mo78113c(tab);
        }
    }

    /* JADX INFO: renamed from: y */
    private void m78086y(Tab tab) {
        for (int size = this.f84689O.size() - 1; size >= 0; size--) {
            ((BaseOnTabSelectedListener) this.f84689O.get(size)).mo78111a(tab);
        }
    }

    /* JADX INFO: renamed from: z */
    private void m78087z(Tab tab) {
        for (int size = this.f84689O.size() - 1; size >= 0; size--) {
            ((BaseOnTabSelectedListener) this.f84689O.get(size)).mo78112b(tab);
        }
    }

    /* JADX INFO: renamed from: B */
    public Tab m78088B(int i3) {
        if (i3 < 0 || i3 >= getTabCount()) {
            return null;
        }
        return (Tab) this.f84701c.get(i3);
    }

    /* JADX INFO: renamed from: D */
    public boolean m78089D() {
        return this.f84682H;
    }

    /* JADX INFO: renamed from: E */
    public Tab m78090E() {
        Tab tabM78109v = m78109v();
        tabM78109v.f84741h = this;
        tabM78109v.f84742i = m78084w(tabM78109v);
        if (tabM78109v.f84743j != -1) {
            tabM78109v.f84742i.setId(tabM78109v.f84743j);
        }
        return tabM78109v;
    }

    /* JADX INFO: renamed from: F */
    void m78091F() {
        int currentItem;
        m78093H();
        PagerAdapter pagerAdapter = this.f84693S;
        if (pagerAdapter != null) {
            int count = pagerAdapter.getCount();
            for (int i3 = 0; i3 < count; i3++) {
                m78108k(m78090E().m78142r(this.f84693S.getPageTitle(i3)), false);
            }
            ViewPager viewPager = this.f84692R;
            if (viewPager == null || count <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            m78095K(m78088B(currentItem));
        }
    }

    /* JADX INFO: renamed from: G */
    protected boolean m78092G(Tab tab) {
        return f84674d0.mo27661b(tab);
    }

    /* JADX INFO: renamed from: H */
    public void m78093H() {
        for (int childCount = this.f84703f.getChildCount() - 1; childCount >= 0; childCount--) {
            m78064J(childCount);
        }
        Iterator it = this.f84701c.iterator();
        while (it.hasNext()) {
            Tab tab = (Tab) it.next();
            it.remove();
            tab.m78135k();
            m78092G(tab);
        }
        this.f84702d = null;
    }

    /* JADX INFO: renamed from: I */
    public void m78094I(BaseOnTabSelectedListener baseOnTabSelectedListener) {
        this.f84689O.remove(baseOnTabSelectedListener);
    }

    /* JADX INFO: renamed from: K */
    public void m78095K(Tab tab) {
        m78096L(tab, true);
    }

    /* JADX INFO: renamed from: L */
    public void m78096L(Tab tab, boolean z2) {
        Tab tab2 = this.f84702d;
        if (tab2 == tab) {
            if (tab2 != null) {
                m78085x(tab);
                m78077o(tab.m78131g());
                return;
            }
            return;
        }
        int iM78131g = tab != null ? tab.m78131g() : -1;
        if (z2) {
            if ((tab2 == null || tab2.m78131g() == -1) && iM78131g != -1) {
                m78098N(iM78131g, 0.0f, true);
            } else {
                m78077o(iM78131g);
            }
            if (iM78131g != -1) {
                setSelectedTabView(iM78131g);
            }
        }
        this.f84702d = tab;
        if (tab2 != null && tab2.f84741h != null) {
            m78087z(tab2);
        }
        if (tab != null) {
            m78086y(tab);
        }
    }

    /* JADX INFO: renamed from: M */
    void m78097M(PagerAdapter pagerAdapter, boolean z2) {
        DataSetObserver dataSetObserver;
        PagerAdapter pagerAdapter2 = this.f84693S;
        if (pagerAdapter2 != null && (dataSetObserver = this.f84694T) != null) {
            pagerAdapter2.unregisterDataSetObserver(dataSetObserver);
        }
        this.f84693S = pagerAdapter;
        if (z2 && pagerAdapter != null) {
            if (this.f84694T == null) {
                this.f84694T = new PagerAdapterObserver();
            }
            pagerAdapter.registerDataSetObserver(this.f84694T);
        }
        m78091F();
    }

    /* JADX INFO: renamed from: N */
    public void m78098N(int i3, float f3, boolean z2) {
        m78099O(i3, f3, z2, true);
    }

    /* JADX INFO: renamed from: O */
    public void m78099O(int i3, float f3, boolean z2, boolean z3) {
        m78100P(i3, f3, z2, z3, true);
    }

    /* JADX INFO: renamed from: P */
    void m78100P(int i3, float f3, boolean z2, boolean z3, boolean z4) {
        int iRound = Math.round(i3 + f3);
        if (iRound < 0 || iRound >= this.f84703f.getChildCount()) {
            return;
        }
        if (z3) {
            this.f84703f.m78123h(i3, f3);
        }
        ValueAnimator valueAnimator = this.f84691Q;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f84691Q.cancel();
        }
        int iM78080r = m78080r(i3, f3);
        int scrollX = getScrollX();
        boolean z5 = (i3 < getSelectedTabPosition() && iM78080r >= scrollX) || (i3 > getSelectedTabPosition() && iM78080r <= scrollX) || i3 == getSelectedTabPosition();
        if (ViewCompat.m27870F(this) == 1) {
            z5 = (i3 < getSelectedTabPosition() && iM78080r <= scrollX) || (i3 > getSelectedTabPosition() && iM78080r >= scrollX) || i3 == getSelectedTabPosition();
        }
        if (z5 || this.f84698a0 == 1 || z4) {
            if (i3 < 0) {
                iM78080r = 0;
            }
            scrollTo(iM78080r, 0);
        }
        if (z2) {
            setSelectedTabView(iRound);
        }
    }

    /* JADX INFO: renamed from: Q */
    public void m78101Q(ViewPager viewPager, boolean z2) {
        m78065R(viewPager, z2, false);
    }

    /* JADX INFO: renamed from: U */
    void m78102U(boolean z2) {
        for (int i3 = 0; i3 < this.f84703f.getChildCount(); i3++) {
            View childAt = this.f84703f.getChildAt(i3);
            childAt.setMinimumWidth(getTabMinWidth());
            m78067T((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z2) {
                childAt.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: V */
    void m78103V(int i3) {
        this.f84698a0 = i3;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        m78076n(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i3) {
        m78076n(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        m78076n(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m78076n(view);
    }

    /* JADX INFO: renamed from: g */
    public void m78104g(BaseOnTabSelectedListener baseOnTabSelectedListener) {
        if (this.f84689O.contains(baseOnTabSelectedListener)) {
            return;
        }
        this.f84689O.add(baseOnTabSelectedListener);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    public int getSelectedTabPosition() {
        Tab tab = this.f84702d;
        if (tab != null) {
            return tab.m78131g();
        }
        return -1;
    }

    public int getTabCount() {
        return this.f84701c.size();
    }

    public int getTabGravity() {
        return this.f84677C;
    }

    @Nullable
    public ColorStateList getTabIconTint() {
        return this.f84712o;
    }

    public int getTabIndicatorAnimationMode() {
        return this.f84684J;
    }

    public int getTabIndicatorGravity() {
        return this.f84679E;
    }

    int getTabMaxWidth() {
        return this.f84721x;
    }

    public int getTabMode() {
        return this.f84680F;
    }

    @Nullable
    public ColorStateList getTabRippleColor() {
        return this.f84713p;
    }

    @NonNull
    public Drawable getTabSelectedIndicator() {
        return this.f84714q;
    }

    @Nullable
    public ColorStateList getTabTextColors() {
        return this.f84711n;
    }

    /* JADX INFO: renamed from: h */
    public void m78105h(OnTabSelectedListener onTabSelectedListener) {
        m78104g(onTabSelectedListener);
    }

    /* JADX INFO: renamed from: i */
    public void m78106i(Tab tab) {
        m78108k(tab, this.f84701c.isEmpty());
    }

    /* JADX INFO: renamed from: j */
    public void m78107j(Tab tab, int i3, boolean z2) {
        if (tab.f84741h != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        m78081s(tab, i3);
        m78075m(tab);
        if (z2) {
            tab.m78136l();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m78108k(Tab tab, boolean z2) {
        m78107j(tab, this.f84701c.size(), z2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.m77590e(this);
        if (this.f84692R == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                m78065R((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f84697W) {
            setupWithViewPager(null);
            this.f84697W = false;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        for (int i3 = 0; i3 < this.f84703f.getChildCount(); i3++) {
            View childAt = this.f84703f.getChildAt(i3);
            if (childAt instanceof TabView) {
                ((TabView) childAt).m78154j(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        AccessibilityNodeInfoCompat.m28299g1(accessibilityNodeInfo).m28386r0(AccessibilityNodeInfoCompat.CollectionInfoCompat.m28433b(1, getTabCount(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return m78063C() && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        int iRound = Math.round(ViewUtils.m77042g(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i4);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i4 = View.MeasureSpec.makeMeasureSpec(iRound + getPaddingTop() + getPaddingBottom(), 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i4) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i3);
        if (View.MeasureSpec.getMode(i3) != 0) {
            int iM77042g = this.f84723z;
            if (iM77042g <= 0) {
                iM77042g = (int) (size - ViewUtils.m77042g(getContext(), 56));
            }
            this.f84721x = iM77042g;
        }
        super.onMeasure(i3, i4);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i5 = this.f84680F;
            if (i5 == 0) {
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (i5 != 1) {
                if (i5 != 2) {
                    return;
                }
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i4, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || m78063C()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f3) {
        super.setElevation(f3);
        MaterialShapeUtils.m77589d(this, f3);
    }

    public void setInlineLabel(boolean z2) {
        if (this.f84681G != z2) {
            this.f84681G = z2;
            for (int i3 = 0; i3 < this.f84703f.getChildCount(); i3++) {
                View childAt = this.f84703f.getChildAt(i3);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m78167v();
                }
            }
            m78079q();
        }
    }

    public void setInlineLabelResource(@BoolRes int i3) {
        setInlineLabel(getResources().getBoolean(i3));
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable BaseOnTabSelectedListener baseOnTabSelectedListener) {
        BaseOnTabSelectedListener baseOnTabSelectedListener2 = this.f84688N;
        if (baseOnTabSelectedListener2 != null) {
            m78094I(baseOnTabSelectedListener2);
        }
        this.f84688N = baseOnTabSelectedListener;
        if (baseOnTabSelectedListener != null) {
            m78104g(baseOnTabSelectedListener);
        }
    }

    @Deprecated
    public void setOnTabSelectedListener(@Nullable OnTabSelectedListener onTabSelectedListener) {
        setOnTabSelectedListener((BaseOnTabSelectedListener) onTabSelectedListener);
    }

    void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        m78062A();
        this.f84691Q.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(@DrawableRes int i3) {
        if (i3 != 0) {
            setSelectedTabIndicator(AppCompatResources.m875b(getContext(), i3));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    public void setSelectedTabIndicator(@Nullable Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = DrawableCompat.m27199r(drawable).mutate();
        this.f84714q = drawableMutate;
        DrawableUtils.m76559n(drawableMutate, this.f84715r);
        int intrinsicHeight = this.f84683I;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.f84714q.getIntrinsicHeight();
        }
        this.f84703f.m78124i(intrinsicHeight);
    }

    public void setSelectedTabIndicatorColor(@ColorInt int i3) {
        this.f84715r = i3;
        DrawableUtils.m76559n(this.f84714q, i3);
        m78102U(false);
    }

    public void setSelectedTabIndicatorGravity(int i3) {
        if (this.f84679E != i3) {
            this.f84679E = i3;
            ViewCompat.m27938m0(this.f84703f);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i3) {
        this.f84683I = i3;
        this.f84703f.m78124i(i3);
    }

    public void setTabGravity(int i3) {
        if (this.f84677C != i3) {
            this.f84677C = i3;
            m78079q();
        }
    }

    public void setTabIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f84712o != colorStateList) {
            this.f84712o = colorStateList;
            m78066S();
        }
    }

    public void setTabIconTintResource(@ColorRes int i3) {
        setTabIconTint(AppCompatResources.m874a(getContext(), i3));
    }

    public void setTabIndicatorAnimationMode(int i3) {
        this.f84684J = i3;
        if (i3 == 0) {
            this.f84686L = new TabIndicatorInterpolator();
            return;
        }
        if (i3 == 1) {
            this.f84686L = new ElasticTabIndicatorInterpolator();
        } else {
            if (i3 == 2) {
                this.f84686L = new FadeTabIndicatorInterpolator();
                return;
            }
            throw new IllegalArgumentException(i3 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z2) {
        this.f84682H = z2;
        this.f84703f.m78118g();
        ViewCompat.m27938m0(this.f84703f);
    }

    public void setTabMode(int i3) {
        if (i3 != this.f84680F) {
            this.f84680F = i3;
            m78079q();
        }
    }

    public void setTabRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f84713p != colorStateList) {
            this.f84713p = colorStateList;
            for (int i3 = 0; i3 < this.f84703f.getChildCount(); i3++) {
                View childAt = this.f84703f.getChildAt(i3);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m78163u(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(@ColorRes int i3) {
        setTabRippleColor(AppCompatResources.m874a(getContext(), i3));
    }

    public void setTabTextColors(@Nullable ColorStateList colorStateList) {
        if (this.f84711n != colorStateList) {
            this.f84711n = colorStateList;
            m78066S();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(@Nullable PagerAdapter pagerAdapter) {
        m78097M(pagerAdapter, false);
    }

    public void setUnboundedRipple(boolean z2) {
        if (this.f84685K != z2) {
            this.f84685K = z2;
            for (int i3 = 0; i3 < this.f84703f.getChildCount(); i3++) {
                View childAt = this.f84703f.getChildAt(i3);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).m78163u(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(@BoolRes int i3) {
        setUnboundedRipple(getResources().getBoolean(i3));
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager) {
        m78101Q(viewPager, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    /* JADX INFO: renamed from: v */
    protected Tab m78109v() {
        Tab tab = (Tab) f84674d0.mo27660a();
        return tab == null ? new Tab() : tab;
    }
}
