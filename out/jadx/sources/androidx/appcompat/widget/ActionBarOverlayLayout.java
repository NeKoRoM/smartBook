package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.core.graphics.Insets;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParent2;
import androidx.core.view.NestedScrollingParent3;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"UnknownNullness"})
@RestrictTo
public class ActionBarOverlayLayout extends ViewGroup implements DecorContentParent, NestedScrollingParent, NestedScrollingParent2, NestedScrollingParent3 {

    /* JADX INFO: renamed from: H */
    static final int[] f2924H = {R.attr.f1675b, android.R.attr.windowContentOverlay};

    /* JADX INFO: renamed from: A */
    private ActionBarVisibilityCallback f2925A;

    /* JADX INFO: renamed from: B */
    private OverScroller f2926B;

    /* JADX INFO: renamed from: C */
    ViewPropertyAnimator f2927C;

    /* JADX INFO: renamed from: D */
    final AnimatorListenerAdapter f2928D;

    /* JADX INFO: renamed from: E */
    private final Runnable f2929E;

    /* JADX INFO: renamed from: F */
    private final Runnable f2930F;

    /* JADX INFO: renamed from: G */
    private final NestedScrollingParentHelper f2931G;

    /* JADX INFO: renamed from: b */
    private int f2932b;

    /* JADX INFO: renamed from: c */
    private int f2933c;

    /* JADX INFO: renamed from: d */
    private ContentFrameLayout f2934d;

    /* JADX INFO: renamed from: f */
    ActionBarContainer f2935f;

    /* JADX INFO: renamed from: g */
    private DecorToolbar f2936g;

    /* JADX INFO: renamed from: h */
    private Drawable f2937h;

    /* JADX INFO: renamed from: i */
    private boolean f2938i;

    /* JADX INFO: renamed from: j */
    private boolean f2939j;

    /* JADX INFO: renamed from: k */
    private boolean f2940k;

    /* JADX INFO: renamed from: l */
    private boolean f2941l;

    /* JADX INFO: renamed from: m */
    boolean f2942m;

    /* JADX INFO: renamed from: n */
    private int f2943n;

    /* JADX INFO: renamed from: o */
    private int f2944o;

    /* JADX INFO: renamed from: p */
    private final Rect f2945p;

    /* JADX INFO: renamed from: q */
    private final Rect f2946q;

    /* JADX INFO: renamed from: r */
    private final Rect f2947r;

    /* JADX INFO: renamed from: s */
    private final Rect f2948s;

    /* JADX INFO: renamed from: t */
    private final Rect f2949t;

    /* JADX INFO: renamed from: u */
    private final Rect f2950u;

    /* JADX INFO: renamed from: v */
    private final Rect f2951v;

    /* JADX INFO: renamed from: w */
    private WindowInsetsCompat f2952w;

    /* JADX INFO: renamed from: x */
    private WindowInsetsCompat f2953x;

    /* JADX INFO: renamed from: y */
    private WindowInsetsCompat f2954y;

    /* JADX INFO: renamed from: z */
    private WindowInsetsCompat f2955z;

    /* JADX INFO: loaded from: classes9.dex */
    public interface ActionBarVisibilityCallback {
        /* JADX INFO: renamed from: a */
        void mo839a();

        /* JADX INFO: renamed from: b */
        void mo840b();

        /* JADX INFO: renamed from: c */
        void mo841c();

        /* JADX INFO: renamed from: d */
        void mo842d();

        /* JADX INFO: renamed from: e */
        void mo843e(boolean z2);

        void onWindowVisibilityChanged(int i3);
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public LayoutParams(int i3, int i4) {
            super(i3, i4);
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2933c = 0;
        this.f2945p = new Rect();
        this.f2946q = new Rect();
        this.f2947r = new Rect();
        this.f2948s = new Rect();
        this.f2949t = new Rect();
        this.f2950u = new Rect();
        this.f2951v = new Rect();
        WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.f36055b;
        this.f2952w = windowInsetsCompat;
        this.f2953x = windowInsetsCompat;
        this.f2954y = windowInsetsCompat;
        this.f2955z = windowInsetsCompat;
        this.f2928D = new AnimatorListenerAdapter() { // from class: androidx.appcompat.widget.ActionBarOverlayLayout.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.f2927C = null;
                actionBarOverlayLayout.f2942m = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.f2927C = null;
                actionBarOverlayLayout.f2942m = false;
            }
        };
        this.f2929E = new Runnable() { // from class: androidx.appcompat.widget.ActionBarOverlayLayout.2
            @Override // java.lang.Runnable
            public void run() {
                ActionBarOverlayLayout.this.m1247u();
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.f2927C = actionBarOverlayLayout.f2935f.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.f2928D);
            }
        };
        this.f2930F = new Runnable() { // from class: androidx.appcompat.widget.ActionBarOverlayLayout.3
            @Override // java.lang.Runnable
            public void run() {
                ActionBarOverlayLayout.this.m1247u();
                ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
                actionBarOverlayLayout.f2927C = actionBarOverlayLayout.f2935f.animate().translationY(-ActionBarOverlayLayout.this.f2935f.getHeight()).setListener(ActionBarOverlayLayout.this.f2928D);
            }
        };
        m1227v(context);
        this.f2931G = new NestedScrollingParentHelper(this);
    }

    /* JADX INFO: renamed from: A */
    private void m1222A() {
        m1247u();
        this.f2929E.run();
    }

    /* JADX INFO: renamed from: B */
    private boolean m1223B(float f3) {
        this.f2926B.fling(0, 0, 0, (int) f3, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
        return this.f2926B.getFinalY() > this.f2935f.getHeight();
    }

    /* JADX INFO: renamed from: p */
    private void m1224p() {
        m1247u();
        this.f2930F.run();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    private boolean m1225q(View view, Rect rect, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (z2) {
            int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            int i4 = rect.left;
            if (i3 != i4) {
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i4;
                z6 = true;
            } else {
                z6 = false;
            }
        } else {
            z6 = false;
        }
        if (z3) {
            int i5 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            int i6 = rect.top;
            if (i5 != i6) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i6;
                z6 = true;
            }
        }
        if (z5) {
            int i7 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            int i8 = rect.right;
            if (i7 != i8) {
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i8;
                z6 = true;
            }
        }
        if (z4) {
            int i9 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            int i10 = rect.bottom;
            if (i9 != i10) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i10;
                return true;
            }
        }
        return z6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: t */
    private DecorToolbar m1226t(View view) {
        if (view instanceof DecorToolbar) {
            return (DecorToolbar) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    /* JADX INFO: renamed from: v */
    private void m1227v(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f2924H);
        this.f2932b = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.f2937h = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.f2938i = context.getApplicationInfo().targetSdkVersion < 19;
        this.f2926B = new OverScroller(context);
    }

    /* JADX INFO: renamed from: x */
    private void m1228x() {
        m1247u();
        postDelayed(this.f2930F, 600L);
    }

    /* JADX INFO: renamed from: y */
    private void m1229y() {
        m1247u();
        postDelayed(this.f2929E, 600L);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* JADX INFO: renamed from: a */
    public boolean mo1230a() {
        m1249z();
        return this.f2936g.mo1558a();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* JADX INFO: renamed from: b */
    public boolean mo1231b() {
        m1249z();
        return this.f2936g.mo1559b();
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* JADX INFO: renamed from: c */
    public boolean mo1232c() {
        m1249z();
        return this.f2936g.mo1560c();
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* JADX INFO: renamed from: d */
    public boolean mo1233d() {
        m1249z();
        return this.f2936g.mo1561d();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.f2937h == null || this.f2938i) {
            return;
        }
        int bottom = this.f2935f.getVisibility() == 0 ? (int) (this.f2935f.getBottom() + this.f2935f.getTranslationY() + 0.5f) : 0;
        this.f2937h.setBounds(0, bottom, getWidth(), this.f2937h.getIntrinsicHeight() + bottom);
        this.f2937h.draw(canvas);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* JADX INFO: renamed from: e */
    public void mo1234e(Menu menu, MenuPresenter.Callback callback) {
        m1249z();
        this.f2936g.mo1562e(menu, callback);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* JADX INFO: renamed from: f */
    public void mo1235f() {
        m1249z();
        this.f2936g.mo1563f();
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* JADX INFO: renamed from: g */
    public boolean mo1236g() {
        m1249z();
        return this.f2936g.mo1564g();
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f2935f;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f2931G.m27824a();
    }

    public CharSequence getTitle() {
        m1249z();
        return this.f2936g.getTitle();
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: h */
    public void mo1237h(View view, View view2, int i3, int i4) {
        if (i4 == 0) {
            onNestedScrollAccepted(view, view2, i3);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: i */
    public void mo1238i(View view, int i3) {
        if (i3 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: j */
    public void mo1239j(View view, int i3, int i4, int i5, int i6, int i7) {
        if (i7 == 0) {
            onNestedScroll(view, i3, i4, i5, i6);
        }
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* JADX INFO: renamed from: k */
    public void mo1240k(int i3) {
        m1249z();
        if (i3 == 2) {
            this.f2936g.mo1569l();
        } else if (i3 == 5) {
            this.f2936g.mo1573p();
        } else {
            if (i3 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: l */
    public void mo1241l(View view, int i3, int i4, int[] iArr, int i5) {
        if (i5 == 0) {
            onNestedPreScroll(view, i3, i4, iArr);
        }
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    /* JADX INFO: renamed from: m */
    public void mo1242m() {
        m1249z();
        this.f2936g.mo1571n();
    }

    @Override // androidx.core.view.NestedScrollingParent3
    /* JADX INFO: renamed from: n */
    public void mo1243n(View view, int i3, int i4, int i5, int i6, int i7, int[] iArr) {
        mo1239j(view, i3, i4, i5, i6, i7);
    }

    @Override // androidx.core.view.NestedScrollingParent2
    /* JADX INFO: renamed from: o */
    public boolean mo1244o(View view, View view2, int i3, int i4) {
        return i4 == 0 && onStartNestedScroll(view, view2, i3);
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        m1249z();
        WindowInsetsCompat windowInsetsCompatM28184z = WindowInsetsCompat.m28184z(windowInsets, this);
        boolean zM1225q = m1225q(this.f2935f, new Rect(windowInsetsCompatM28184z.m28195k(), windowInsetsCompatM28184z.m28197m(), windowInsetsCompatM28184z.m28196l(), windowInsetsCompatM28184z.m28194j()), true, true, false, true);
        ViewCompat.m27929i(this, windowInsetsCompatM28184z, this.f2945p);
        Rect rect = this.f2945p;
        WindowInsetsCompat windowInsetsCompatM28199o = windowInsetsCompatM28184z.m28199o(rect.left, rect.top, rect.right, rect.bottom);
        this.f2952w = windowInsetsCompatM28199o;
        boolean z2 = true;
        if (!this.f2953x.equals(windowInsetsCompatM28199o)) {
            this.f2953x = this.f2952w;
            zM1225q = true;
        }
        if (this.f2946q.equals(this.f2945p)) {
            z2 = zM1225q;
        } else {
            this.f2946q.set(this.f2945p);
        }
        if (z2) {
            requestLayout();
        }
        return windowInsetsCompatM28184z.m28185a().m28187c().m28186b().m28207x();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m1227v(getContext());
        ViewCompat.m27950s0(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m1247u();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i8 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + paddingLeft;
                int i9 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + paddingTop;
                childAt.layout(i8, i9, measuredWidth + i8, measuredHeight + i9);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i3, int i4) {
        int measuredHeight;
        m1249z();
        measureChildWithMargins(this.f2935f, i3, 0, i4, 0);
        LayoutParams layoutParams = (LayoutParams) this.f2935f.getLayoutParams();
        int iMax = Math.max(0, this.f2935f.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
        int iMax2 = Math.max(0, this.f2935f.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.f2935f.getMeasuredState());
        boolean z2 = (ViewCompat.m27894R(this) & 256) != 0;
        if (z2) {
            measuredHeight = this.f2932b;
            if (this.f2940k && this.f2935f.getTabContainer() != null) {
                measuredHeight += this.f2932b;
            }
        } else {
            measuredHeight = this.f2935f.getVisibility() != 8 ? this.f2935f.getMeasuredHeight() : 0;
        }
        this.f2947r.set(this.f2945p);
        WindowInsetsCompat windowInsetsCompat = this.f2952w;
        this.f2954y = windowInsetsCompat;
        if (this.f2939j || z2) {
            this.f2954y = new WindowInsetsCompat.Builder(this.f2954y).m28212d(Insets.m27091b(windowInsetsCompat.m28195k(), this.f2954y.m28197m() + measuredHeight, this.f2954y.m28196l(), this.f2954y.m28194j())).m28209a();
        } else {
            Rect rect = this.f2947r;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.f2954y = windowInsetsCompat.m28199o(0, measuredHeight, 0, 0);
        }
        m1225q(this.f2934d, this.f2947r, true, true, true, true);
        if (!this.f2955z.equals(this.f2954y)) {
            WindowInsetsCompat windowInsetsCompat2 = this.f2954y;
            this.f2955z = windowInsetsCompat2;
            ViewCompat.m27931j(this.f2934d, windowInsetsCompat2);
        }
        measureChildWithMargins(this.f2934d, i3, 0, i4, 0);
        LayoutParams layoutParams2 = (LayoutParams) this.f2934d.getLayoutParams();
        int iMax3 = Math.max(iMax, this.f2934d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
        int iMax4 = Math.max(iMax2, this.f2934d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f2934d.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i3, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i4, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f3, float f4, boolean z2) {
        if (!this.f2941l || !z2) {
            return false;
        }
        if (m1223B(f4)) {
            m1224p();
        } else {
            m1222A();
        }
        this.f2942m = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f3, float f4) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i3, int i4, int[] iArr) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i3, int i4, int i5, int i6) {
        int i7 = this.f2943n + i4;
        this.f2943n = i7;
        setActionBarHideOffset(i7);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i3) {
        this.f2931G.m27825b(view, view2, i3);
        this.f2943n = getActionBarHideOffset();
        m1247u();
        ActionBarVisibilityCallback actionBarVisibilityCallback = this.f2925A;
        if (actionBarVisibilityCallback != null) {
            actionBarVisibilityCallback.mo842d();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i3) {
        if ((i3 & 2) == 0 || this.f2935f.getVisibility() != 0) {
            return false;
        }
        return this.f2941l;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.f2941l && !this.f2942m) {
            if (this.f2943n <= this.f2935f.getHeight()) {
                m1229y();
            } else {
                m1228x();
            }
        }
        ActionBarVisibilityCallback actionBarVisibilityCallback = this.f2925A;
        if (actionBarVisibilityCallback != null) {
            actionBarVisibilityCallback.mo840b();
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i3) {
        super.onWindowSystemUiVisibilityChanged(i3);
        m1249z();
        int i4 = this.f2944o ^ i3;
        this.f2944o = i3;
        boolean z2 = (i3 & 4) == 0;
        boolean z3 = (i3 & 256) != 0;
        ActionBarVisibilityCallback actionBarVisibilityCallback = this.f2925A;
        if (actionBarVisibilityCallback != null) {
            actionBarVisibilityCallback.mo843e(!z3);
            if (z2 || !z3) {
                this.f2925A.mo839a();
            } else {
                this.f2925A.mo841c();
            }
        }
        if ((i4 & 256) == 0 || this.f2925A == null) {
            return;
        }
        ViewCompat.m27950s0(this);
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i3) {
        super.onWindowVisibilityChanged(i3);
        this.f2933c = i3;
        ActionBarVisibilityCallback actionBarVisibilityCallback = this.f2925A;
        if (actionBarVisibilityCallback != null) {
            actionBarVisibilityCallback.onWindowVisibilityChanged(i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public void setActionBarHideOffset(int i3) {
        m1247u();
        this.f2935f.setTranslationY(-Math.max(0, Math.min(i3, this.f2935f.getHeight())));
    }

    public void setActionBarVisibilityCallback(ActionBarVisibilityCallback actionBarVisibilityCallback) {
        this.f2925A = actionBarVisibilityCallback;
        if (getWindowToken() != null) {
            this.f2925A.onWindowVisibilityChanged(this.f2933c);
            int i3 = this.f2944o;
            if (i3 != 0) {
                onWindowSystemUiVisibilityChanged(i3);
                ViewCompat.m27950s0(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z2) {
        this.f2940k = z2;
    }

    public void setHideOnContentScrollEnabled(boolean z2) {
        if (z2 != this.f2941l) {
            this.f2941l = z2;
            if (z2) {
                return;
            }
            m1247u();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i3) {
        m1249z();
        this.f2936g.setIcon(i3);
    }

    public void setIcon(Drawable drawable) {
        m1249z();
        this.f2936g.setIcon(drawable);
    }

    public void setLogo(int i3) {
        m1249z();
        this.f2936g.mo1580w(i3);
    }

    public void setOverlayMode(boolean z2) {
        this.f2939j = z2;
        this.f2938i = z2 && getContext().getApplicationInfo().targetSdkVersion < 19;
    }

    public void setShowingForActionMode(boolean z2) {
    }

    public void setUiOptions(int i3) {
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setWindowCallback(Window.Callback callback) {
        m1249z();
        this.f2936g.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.DecorContentParent
    public void setWindowTitle(CharSequence charSequence) {
        m1249z();
        this.f2936g.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX INFO: renamed from: u */
    void m1247u() {
        removeCallbacks(this.f2929E);
        removeCallbacks(this.f2930F);
        ViewPropertyAnimator viewPropertyAnimator = this.f2927C;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    /* JADX INFO: renamed from: w */
    public boolean m1248w() {
        return this.f2939j;
    }

    /* JADX INFO: renamed from: z */
    void m1249z() {
        if (this.f2934d == null) {
            this.f2934d = (ContentFrameLayout) findViewById(R.id.f1792b);
            this.f2935f = (ActionBarContainer) findViewById(R.id.f1793c);
            this.f2936g = m1226t(findViewById(R.id.f1791a));
        }
    }
}
