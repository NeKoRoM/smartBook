package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.math.MathUtils;
import androidx.core.util.ObjectsCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.elevation.ElevationOverlayProvider;
import com.google.android.material.internal.CollapsingTextHelper;
import com.google.android.material.internal.DescendantOffsetUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes9.dex */
public class CollapsingToolbarLayout extends FrameLayout {

    /* JADX INFO: renamed from: H */
    private static final int f82217H = R.style.f81601q;

    /* JADX INFO: renamed from: A */
    int f82218A;

    /* JADX INFO: renamed from: B */
    private int f82219B;

    /* JADX INFO: renamed from: C */
    WindowInsetsCompat f82220C;

    /* JADX INFO: renamed from: D */
    private int f82221D;

    /* JADX INFO: renamed from: E */
    private boolean f82222E;

    /* JADX INFO: renamed from: F */
    private int f82223F;

    /* JADX INFO: renamed from: G */
    private boolean f82224G;

    /* JADX INFO: renamed from: b */
    private boolean f82225b;

    /* JADX INFO: renamed from: c */
    private int f82226c;

    /* JADX INFO: renamed from: d */
    private ViewGroup f82227d;

    /* JADX INFO: renamed from: f */
    private View f82228f;

    /* JADX INFO: renamed from: g */
    private View f82229g;

    /* JADX INFO: renamed from: h */
    private int f82230h;

    /* JADX INFO: renamed from: i */
    private int f82231i;

    /* JADX INFO: renamed from: j */
    private int f82232j;

    /* JADX INFO: renamed from: k */
    private int f82233k;

    /* JADX INFO: renamed from: l */
    private final Rect f82234l;

    /* JADX INFO: renamed from: m */
    final CollapsingTextHelper f82235m;

    /* JADX INFO: renamed from: n */
    final ElevationOverlayProvider f82236n;

    /* JADX INFO: renamed from: o */
    private boolean f82237o;

    /* JADX INFO: renamed from: p */
    private boolean f82238p;

    /* JADX INFO: renamed from: q */
    private Drawable f82239q;

    /* JADX INFO: renamed from: r */
    Drawable f82240r;

    /* JADX INFO: renamed from: s */
    private int f82241s;

    /* JADX INFO: renamed from: t */
    private boolean f82242t;

    /* JADX INFO: renamed from: u */
    private ValueAnimator f82243u;

    /* JADX INFO: renamed from: v */
    private long f82244v;

    /* JADX INFO: renamed from: w */
    private final TimeInterpolator f82245w;

    /* JADX INFO: renamed from: x */
    private final TimeInterpolator f82246x;

    /* JADX INFO: renamed from: y */
    private int f82247y;

    /* JADX INFO: renamed from: z */
    private AppBarLayout.OnOffsetChangedListener f82248z;

    /* JADX INFO: renamed from: com.google.android.material.appbar.CollapsingToolbarLayout$1 */
    /* JADX INFO: loaded from: classes10.dex */
    class C104071 implements OnApplyWindowInsetsListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ CollapsingToolbarLayout f82249b;

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        /* JADX INFO: renamed from: a */
        public WindowInsetsCompat mo721a(View view, WindowInsetsCompat windowInsetsCompat) {
            return this.f82249b.m74859n(windowInsetsCompat);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class LayoutParams extends FrameLayout.LayoutParams {

        /* JADX INFO: renamed from: a */
        int f82251a;

        /* JADX INFO: renamed from: b */
        float f82252b;

        public LayoutParams(int i3, int i4) {
            super(i3, i4);
            this.f82251a = 0;
            this.f82252b = 0.5f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f82251a = 0;
            this.f82252b = 0.5f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f81807S1);
            this.f82251a = typedArrayObtainStyledAttributes.getInt(R.styleable.f81817T1, 0);
            m74862a(typedArrayObtainStyledAttributes.getFloat(R.styleable.f81827U1, 0.5f));
            typedArrayObtainStyledAttributes.recycle();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f82251a = 0;
            this.f82252b = 0.5f;
        }

        /* JADX INFO: renamed from: a */
        public void m74862a(float f3) {
            this.f82252b = f3;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private class OffsetUpdateListener implements AppBarLayout.OnOffsetChangedListener {
        OffsetUpdateListener() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
        /* JADX INFO: renamed from: a */
        public void mo74819a(AppBarLayout appBarLayout, int i3) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.f82218A = i3;
            WindowInsetsCompat windowInsetsCompat = collapsingToolbarLayout.f82220C;
            int iM28197m = windowInsetsCompat != null ? windowInsetsCompat.m28197m() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i4);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                ViewOffsetHelper viewOffsetHelperM74845j = CollapsingToolbarLayout.m74845j(childAt);
                int i5 = layoutParams.f82251a;
                if (i5 == 1) {
                    viewOffsetHelperM74845j.m74885f(MathUtils.m27402b(-i3, 0, CollapsingToolbarLayout.this.m74858h(childAt)));
                } else if (i5 == 2) {
                    viewOffsetHelperM74845j.m74885f(Math.round((-i3) * layoutParams.f82252b));
                }
            }
            CollapsingToolbarLayout.this.m74861u();
            CollapsingToolbarLayout collapsingToolbarLayout2 = CollapsingToolbarLayout.this;
            if (collapsingToolbarLayout2.f82240r != null && iM28197m > 0) {
                ViewCompat.m27938m0(collapsingToolbarLayout2);
            }
            int height = CollapsingToolbarLayout.this.getHeight();
            int iM27872G = (height - ViewCompat.m27872G(CollapsingToolbarLayout.this)) - iM28197m;
            float f3 = iM27872G;
            CollapsingToolbarLayout.this.f82235m.m76817A0(Math.min(1.0f, (height - CollapsingToolbarLayout.this.getScrimVisibleHeightTrigger()) / f3));
            CollapsingToolbarLayout collapsingToolbarLayout3 = CollapsingToolbarLayout.this;
            collapsingToolbarLayout3.f82235m.m76857n0(collapsingToolbarLayout3.f82218A + iM27872G);
            CollapsingToolbarLayout.this.f82235m.m76873y0(Math.abs(i3) / f3);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    @RestrictTo
    public interface StaticLayoutBuilderConfigurer extends com.google.android.material.internal.StaticLayoutBuilderConfigurer {
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface TitleCollapseMode {
    }

    /* JADX INFO: renamed from: a */
    private void m74839a(int i3) {
        m74841c();
        ValueAnimator valueAnimator = this.f82243u;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.f82243u = valueAnimator2;
            valueAnimator2.setInterpolator(i3 > this.f82241s ? this.f82245w : this.f82246x);
            this.f82243u.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.CollapsingToolbarLayout.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator3.getAnimatedValue()).intValue());
                }
            });
        } else if (valueAnimator.isRunning()) {
            this.f82243u.cancel();
        }
        this.f82243u.setDuration(this.f82244v);
        this.f82243u.setIntValues(this.f82241s, i3);
        this.f82243u.start();
    }

    /* JADX INFO: renamed from: b */
    private void m74840b(AppBarLayout appBarLayout) {
        if (m74846k()) {
            appBarLayout.setLiftOnScroll(false);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m74841c() {
        if (this.f82225b) {
            ViewGroup viewGroup = null;
            this.f82227d = null;
            this.f82228f = null;
            int i3 = this.f82226c;
            if (i3 != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i3);
                this.f82227d = viewGroup2;
                if (viewGroup2 != null) {
                    this.f82228f = m74842d(viewGroup2);
                }
            }
            if (this.f82227d == null) {
                int childCount = getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = getChildAt(i4);
                    if (m74847l(childAt)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.f82227d = viewGroup;
            }
            m74853t();
            this.f82225b = false;
        }
    }

    /* JADX INFO: renamed from: d */
    private View m74842d(View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = parent;
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: g */
    private static int m74843g(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getMeasuredHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    @ColorInt
    private int getDefaultContentScrimColorForTitleCollapseFadeMode() {
        ColorStateList colorStateListM75905h = MaterialColors.m75905h(getContext(), R.attr.f81240v);
        if (colorStateListM75905h != null) {
            return colorStateListM75905h.getDefaultColor();
        }
        return this.f82236n.m76572d(getResources().getDimension(R.dimen.f81343a));
    }

    /* JADX INFO: renamed from: i */
    private static CharSequence m74844i(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getTitle();
        }
        if (view instanceof android.widget.Toolbar) {
            return ((android.widget.Toolbar) view).getTitle();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    static ViewOffsetHelper m74845j(View view) {
        ViewOffsetHelper viewOffsetHelper = (ViewOffsetHelper) view.getTag(R.id.f81460t0);
        if (viewOffsetHelper != null) {
            return viewOffsetHelper;
        }
        ViewOffsetHelper viewOffsetHelper2 = new ViewOffsetHelper(view);
        view.setTag(R.id.f81460t0, viewOffsetHelper2);
        return viewOffsetHelper2;
    }

    /* JADX INFO: renamed from: k */
    private boolean m74846k() {
        return this.f82219B == 1;
    }

    /* JADX INFO: renamed from: l */
    private static boolean m74847l(View view) {
        return (view instanceof Toolbar) || (view instanceof android.widget.Toolbar);
    }

    /* JADX INFO: renamed from: m */
    private boolean m74848m(View view) {
        View view2 = this.f82228f;
        if (view2 == null || view2 == this) {
            if (view != this.f82227d) {
                return false;
            }
        } else if (view != view2) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: p */
    private void m74849p(boolean z2) {
        int titleMarginStart;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        View view = this.f82228f;
        if (view == null) {
            view = this.f82227d;
        }
        int iM74858h = m74858h(view);
        DescendantOffsetUtils.m76878a(this, this.f82229g, this.f82234l);
        ViewGroup viewGroup = this.f82227d;
        if (viewGroup instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) viewGroup;
            titleMarginStart = toolbar.getTitleMarginStart();
            titleMarginEnd = toolbar.getTitleMarginEnd();
            titleMarginTop = toolbar.getTitleMarginTop();
            titleMarginBottom = toolbar.getTitleMarginBottom();
        } else if (Build.VERSION.SDK_INT < 24 || !(viewGroup instanceof android.widget.Toolbar)) {
            titleMarginStart = 0;
            titleMarginBottom = 0;
            titleMarginEnd = 0;
            titleMarginTop = 0;
        } else {
            android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
            titleMarginStart = toolbar2.getTitleMarginStart();
            titleMarginEnd = toolbar2.getTitleMarginEnd();
            titleMarginTop = toolbar2.getTitleMarginTop();
            titleMarginBottom = toolbar2.getTitleMarginBottom();
        }
        CollapsingTextHelper collapsingTextHelper = this.f82235m;
        Rect rect = this.f82234l;
        int i3 = rect.left + (z2 ? titleMarginEnd : titleMarginStart);
        int i4 = rect.top + iM74858h + titleMarginTop;
        int i5 = rect.right;
        if (!z2) {
            titleMarginStart = titleMarginEnd;
        }
        collapsingTextHelper.m76849e0(i3, i4, i5 - titleMarginStart, (rect.bottom + iM74858h) - titleMarginBottom);
    }

    /* JADX INFO: renamed from: q */
    private void m74850q() {
        setContentDescription(getTitle());
    }

    /* JADX INFO: renamed from: r */
    private void m74851r(Drawable drawable, int i3, int i4) {
        m74852s(drawable, this.f82227d, i3, i4);
    }

    /* JADX INFO: renamed from: s */
    private void m74852s(Drawable drawable, View view, int i3, int i4) {
        if (m74846k() && view != null && this.f82237o) {
            i4 = view.getBottom();
        }
        drawable.setBounds(0, 0, i3, i4);
    }

    /* JADX INFO: renamed from: t */
    private void m74853t() {
        View view;
        if (!this.f82237o && (view = this.f82229g) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f82229g);
            }
        }
        if (!this.f82237o || this.f82227d == null) {
            return;
        }
        if (this.f82229g == null) {
            this.f82229g = new View(getContext());
        }
        if (this.f82229g.getParent() == null) {
            this.f82227d.addView(this.f82229g, -1, -1);
        }
    }

    /* JADX INFO: renamed from: v */
    private void m74854v(int i3, int i4, int i5, int i6, boolean z2) {
        View view;
        if (!this.f82237o || (view = this.f82229g) == null) {
            return;
        }
        boolean z3 = ViewCompat.m27908Y(view) && this.f82229g.getVisibility() == 0;
        this.f82238p = z3;
        if (z3 || z2) {
            boolean z4 = ViewCompat.m27870F(this) == 1;
            m74849p(z4);
            this.f82235m.m76859o0(z4 ? this.f82232j : this.f82230h, this.f82234l.top + this.f82231i, (i5 - i3) - (z4 ? this.f82230h : this.f82232j), (i6 - i4) - this.f82233k);
            this.f82235m.m76847b0(z2);
        }
    }

    /* JADX INFO: renamed from: w */
    private void m74855w() {
        if (this.f82227d != null && this.f82237o && TextUtils.isEmpty(this.f82235m.m76842O())) {
            setTitle(m74844i(this.f82227d));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        m74841c();
        if (this.f82227d == null && (drawable = this.f82239q) != null && this.f82241s > 0) {
            drawable.mutate().setAlpha(this.f82241s);
            this.f82239q.draw(canvas);
        }
        if (this.f82237o && this.f82238p) {
            if (this.f82227d == null || this.f82239q == null || this.f82241s <= 0 || !m74846k() || this.f82235m.m76825F() >= this.f82235m.m76827G()) {
                this.f82235m.m76855l(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.f82239q.getBounds(), Region.Op.DIFFERENCE);
                this.f82235m.m76855l(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.f82240r == null || this.f82241s <= 0) {
            return;
        }
        WindowInsetsCompat windowInsetsCompat = this.f82220C;
        int iM28197m = windowInsetsCompat != null ? windowInsetsCompat.m28197m() : 0;
        if (iM28197m > 0) {
            this.f82240r.setBounds(0, -this.f82218A, getWidth(), iM28197m - this.f82218A);
            this.f82240r.mutate().setAlpha(this.f82241s);
            this.f82240r.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j3) {
        boolean z2;
        if (this.f82239q == null || this.f82241s <= 0 || !m74848m(view)) {
            z2 = false;
        } else {
            m74852s(this.f82239q, view, getWidth(), getHeight());
            this.f82239q.mutate().setAlpha(this.f82241s);
            this.f82239q.draw(canvas);
            z2 = true;
        }
        return super.drawChild(canvas, view, j3) || z2;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f82240r;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f82239q;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        CollapsingTextHelper collapsingTextHelper = this.f82235m;
        if (collapsingTextHelper != null) {
            state |= collapsingTextHelper.m76832I0(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public int getCollapsedTitleGravity() {
        return this.f82235m.m76862q();
    }

    public float getCollapsedTitleTextSize() {
        return this.f82235m.m76867u();
    }

    @NonNull
    public Typeface getCollapsedTitleTypeface() {
        return this.f82235m.m76869v();
    }

    @Nullable
    public Drawable getContentScrim() {
        return this.f82239q;
    }

    public int getExpandedTitleGravity() {
        return this.f82235m.m76818B();
    }

    public int getExpandedTitleMarginBottom() {
        return this.f82233k;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f82232j;
    }

    public int getExpandedTitleMarginStart() {
        return this.f82230h;
    }

    public int getExpandedTitleMarginTop() {
        return this.f82231i;
    }

    public float getExpandedTitleTextSize() {
        return this.f82235m.m76821D();
    }

    @NonNull
    public Typeface getExpandedTitleTypeface() {
        return this.f82235m.m76823E();
    }

    @RequiresApi
    @RestrictTo
    public int getHyphenationFrequency() {
        return this.f82235m.m76829H();
    }

    @RestrictTo
    public int getLineCount() {
        return this.f82235m.m76831I();
    }

    @RequiresApi
    @RestrictTo
    public float getLineSpacingAdd() {
        return this.f82235m.m76833J();
    }

    @RequiresApi
    @RestrictTo
    public float getLineSpacingMultiplier() {
        return this.f82235m.m76835K();
    }

    @RestrictTo
    public int getMaxLines() {
        return this.f82235m.m76837L();
    }

    int getScrimAlpha() {
        return this.f82241s;
    }

    public long getScrimAnimationDuration() {
        return this.f82244v;
    }

    public int getScrimVisibleHeightTrigger() {
        int i3 = this.f82247y;
        if (i3 >= 0) {
            return i3 + this.f82221D + this.f82223F;
        }
        WindowInsetsCompat windowInsetsCompat = this.f82220C;
        int iM28197m = windowInsetsCompat != null ? windowInsetsCompat.m28197m() : 0;
        int iM27872G = ViewCompat.m27872G(this);
        return iM27872G > 0 ? Math.min((iM27872G * 2) + iM28197m, getHeight()) : getHeight() / 3;
    }

    @Nullable
    public Drawable getStatusBarScrim() {
        return this.f82240r;
    }

    @Nullable
    public CharSequence getTitle() {
        if (this.f82237o) {
            return this.f82235m.m76842O();
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.f82219B;
    }

    @Nullable
    public TimeInterpolator getTitlePositionInterpolator() {
        return this.f82235m.m76840N();
    }

    @NonNull
    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.f82235m.m76843R();
    }

    /* JADX INFO: renamed from: h */
    final int m74858h(View view) {
        return ((getHeight() - m74845j(view).m74881b()) - view.getHeight()) - ((FrameLayout.LayoutParams) ((LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    /* JADX INFO: renamed from: n */
    WindowInsetsCompat m74859n(WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat windowInsetsCompat2 = ViewCompat.m27864C(this) ? windowInsetsCompat : null;
        if (!ObjectsCompat.m27654a(this.f82220C, windowInsetsCompat2)) {
            this.f82220C = windowInsetsCompat2;
            requestLayout();
        }
        return windowInsetsCompat.m28187c();
    }

    /* JADX INFO: renamed from: o */
    public void m74860o(boolean z2, boolean z3) {
        if (this.f82242t != z2) {
            if (z3) {
                m74839a(z2 ? 255 : 0);
            } else {
                setScrimAlpha(z2 ? 255 : 0);
            }
            this.f82242t = z2;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            m74840b(appBarLayout);
            ViewCompat.m27871F0(this, ViewCompat.m27864C(appBarLayout));
            if (this.f82248z == null) {
                this.f82248z = new OffsetUpdateListener();
            }
            appBarLayout.addOnOffsetChangedListener(this.f82248z);
            ViewCompat.m27950s0(this);
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f82235m.m76845Y(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.OnOffsetChangedListener onOffsetChangedListener = this.f82248z;
        if (onOffsetChangedListener != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).removeOnOffsetChangedListener(onOffsetChangedListener);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        super.onLayout(z2, i3, i4, i5, i6);
        WindowInsetsCompat windowInsetsCompat = this.f82220C;
        if (windowInsetsCompat != null) {
            int iM28197m = windowInsetsCompat.m28197m();
            int childCount = getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = getChildAt(i7);
                if (!ViewCompat.m27864C(childAt) && childAt.getTop() < iM28197m) {
                    ViewCompat.m27926g0(childAt, iM28197m);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i8 = 0; i8 < childCount2; i8++) {
            m74845j(getChildAt(i8)).m74883d();
        }
        m74854v(i3, i4, i5, i6, false);
        m74855w();
        m74861u();
        int childCount3 = getChildCount();
        for (int i9 = 0; i9 < childCount3; i9++) {
            m74845j(getChildAt(i9)).m74880a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        m74841c();
        super.onMeasure(i3, i4);
        int mode = View.MeasureSpec.getMode(i4);
        WindowInsetsCompat windowInsetsCompat = this.f82220C;
        int iM28197m = windowInsetsCompat != null ? windowInsetsCompat.m28197m() : 0;
        if ((mode == 0 || this.f82222E) && iM28197m > 0) {
            this.f82221D = iM28197m;
            super.onMeasure(i3, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iM28197m, 1073741824));
        }
        if (this.f82224G && this.f82235m.m76837L() > 1) {
            m74855w();
            m74854v(0, 0, getMeasuredWidth(), getMeasuredHeight(), true);
            int iM76874z = this.f82235m.m76874z();
            if (iM76874z > 1) {
                this.f82223F = Math.round(this.f82235m.m76816A()) * (iM76874z - 1);
                super.onMeasure(i3, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + this.f82223F, 1073741824));
            }
        }
        ViewGroup viewGroup = this.f82227d;
        if (viewGroup != null) {
            View view = this.f82228f;
            if (view == null || view == this) {
                setMinimumHeight(m74843g(viewGroup));
            } else {
                setMinimumHeight(m74843g(view));
            }
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        Drawable drawable = this.f82239q;
        if (drawable != null) {
            m74851r(drawable, i3, i4);
        }
    }

    public void setCollapsedTitleGravity(int i3) {
        this.f82235m.m76853j0(i3);
    }

    public void setCollapsedTitleTextAppearance(@StyleRes int i3) {
        this.f82235m.m76851g0(i3);
    }

    public void setCollapsedTitleTextColor(@ColorInt int i3) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i3));
    }

    public void setCollapsedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f82235m.m76852i0(colorStateList);
    }

    public void setCollapsedTitleTextSize(float f3) {
        this.f82235m.m76854k0(f3);
    }

    public void setCollapsedTitleTypeface(@Nullable Typeface typeface) {
        this.f82235m.m76856l0(typeface);
    }

    public void setContentScrim(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f82239q;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f82239q = drawableMutate;
            if (drawableMutate != null) {
                m74851r(drawableMutate, getWidth(), getHeight());
                this.f82239q.setCallback(this);
                this.f82239q.setAlpha(this.f82241s);
            }
            ViewCompat.m27938m0(this);
        }
    }

    public void setContentScrimColor(@ColorInt int i3) {
        setContentScrim(new ColorDrawable(i3));
    }

    public void setContentScrimResource(@DrawableRes int i3) {
        setContentScrim(ContextCompat.getDrawable(getContext(), i3));
    }

    public void setExpandedTitleColor(@ColorInt int i3) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i3));
    }

    public void setExpandedTitleGravity(int i3) {
        this.f82235m.m76868u0(i3);
    }

    public void setExpandedTitleMarginBottom(int i3) {
        this.f82233k = i3;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i3) {
        this.f82232j = i3;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i3) {
        this.f82230h = i3;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i3) {
        this.f82231i = i3;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(@StyleRes int i3) {
        this.f82235m.m76865r0(i3);
    }

    public void setExpandedTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.f82235m.m76866t0(colorStateList);
    }

    public void setExpandedTitleTextSize(float f3) {
        this.f82235m.m76870v0(f3);
    }

    public void setExpandedTitleTypeface(@Nullable Typeface typeface) {
        this.f82235m.m76872w0(typeface);
    }

    @RestrictTo
    public void setExtraMultilineHeightEnabled(boolean z2) {
        this.f82224G = z2;
    }

    @RestrictTo
    public void setForceApplySystemWindowInsetTop(boolean z2) {
        this.f82222E = z2;
    }

    @RequiresApi
    @RestrictTo
    public void setHyphenationFrequency(int i3) {
        this.f82235m.m76819B0(i3);
    }

    @RequiresApi
    @RestrictTo
    public void setLineSpacingAdd(float f3) {
        this.f82235m.m76822D0(f3);
    }

    @RequiresApi
    @RestrictTo
    public void setLineSpacingMultiplier(@FloatRange float f3) {
        this.f82235m.m76824E0(f3);
    }

    @RestrictTo
    public void setMaxLines(int i3) {
        this.f82235m.m76826F0(i3);
    }

    @RestrictTo
    public void setRtlTextDirectionHeuristicsEnabled(boolean z2) {
        this.f82235m.m76830H0(z2);
    }

    void setScrimAlpha(int i3) {
        ViewGroup viewGroup;
        if (i3 != this.f82241s) {
            if (this.f82239q != null && (viewGroup = this.f82227d) != null) {
                ViewCompat.m27938m0(viewGroup);
            }
            this.f82241s = i3;
            ViewCompat.m27938m0(this);
        }
    }

    public void setScrimAnimationDuration(@IntRange long j3) {
        this.f82244v = j3;
    }

    public void setScrimVisibleHeightTrigger(@IntRange int i3) {
        if (this.f82247y != i3) {
            this.f82247y = i3;
            m74861u();
        }
    }

    public void setScrimsShown(boolean z2) {
        m74860o(z2, ViewCompat.m27910Z(this) && !isInEditMode());
    }

    @RequiresApi
    @RestrictTo
    public void setStaticLayoutBuilderConfigurer(@Nullable StaticLayoutBuilderConfigurer staticLayoutBuilderConfigurer) {
        this.f82235m.m76834J0(staticLayoutBuilderConfigurer);
    }

    public void setStatusBarScrim(@Nullable Drawable drawable) {
        Drawable drawable2 = this.f82240r;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.f82240r = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.f82240r.setState(getDrawableState());
                }
                DrawableCompat.m27194m(this.f82240r, ViewCompat.m27870F(this));
                this.f82240r.setVisible(getVisibility() == 0, false);
                this.f82240r.setCallback(this);
                this.f82240r.setAlpha(this.f82241s);
            }
            ViewCompat.m27938m0(this);
        }
    }

    public void setStatusBarScrimColor(@ColorInt int i3) {
        setStatusBarScrim(new ColorDrawable(i3));
    }

    public void setStatusBarScrimResource(@DrawableRes int i3) {
        setStatusBarScrim(ContextCompat.getDrawable(getContext(), i3));
    }

    public void setTitle(@Nullable CharSequence charSequence) {
        this.f82235m.m76836K0(charSequence);
        m74850q();
    }

    public void setTitleCollapseMode(int i3) {
        this.f82219B = i3;
        boolean zM74846k = m74846k();
        this.f82235m.m76875z0(zM74846k);
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            m74840b((AppBarLayout) parent);
        }
        if (zM74846k && this.f82239q == null) {
            setContentScrimColor(getDefaultContentScrimColorForTitleCollapseFadeMode());
        }
    }

    public void setTitleEllipsize(@NonNull TextUtils.TruncateAt truncateAt) {
        this.f82235m.m76839M0(truncateAt);
    }

    public void setTitleEnabled(boolean z2) {
        if (z2 != this.f82237o) {
            this.f82237o = z2;
            m74850q();
            m74853t();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(@Nullable TimeInterpolator timeInterpolator) {
        this.f82235m.m76828G0(timeInterpolator);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z2 = i3 == 0;
        Drawable drawable = this.f82240r;
        if (drawable != null && drawable.isVisible() != z2) {
            this.f82240r.setVisible(z2, false);
        }
        Drawable drawable2 = this.f82239q;
        if (drawable2 == null || drawable2.isVisible() == z2) {
            return;
        }
        this.f82239q.setVisible(z2, false);
    }

    /* JADX INFO: renamed from: u */
    final void m74861u() {
        if (this.f82239q == null && this.f82240r == null) {
            return;
        }
        setScrimsShown(getHeight() + this.f82218A < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f82239q || drawable == this.f82240r;
    }
}
