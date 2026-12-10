package com.yandex.div.internal.widget.tabs;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pools;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.yandex.div.R;
import com.yandex.div.core.font.DivTypefaceProvider;
import com.yandex.div.core.util.ViewsKt;
import com.yandex.div.core.view2.divs.BaseDivViewExtensionsKt;
import com.yandex.div.core.view2.reuse.InputFocusTracker;
import com.yandex.div.internal.Log;
import com.yandex.div.internal.util.NestedHorizontalScrollCompanion;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class BaseIndicatorTabLayout extends HorizontalScrollView {

    /* JADX INFO: renamed from: I */
    private static final TimeInterpolator f136157I = new FastOutSlowInInterpolator();

    /* JADX INFO: renamed from: J */
    private static final Pools.Pool f136158J = new Pools.SynchronizedPool(16);

    /* JADX INFO: renamed from: A */
    private ValueAnimator f136159A;

    /* JADX INFO: renamed from: B */
    private ViewPager f136160B;

    /* JADX INFO: renamed from: C */
    private PagerAdapter f136161C;

    /* JADX INFO: renamed from: D */
    private DataSetObserver f136162D;

    /* JADX INFO: renamed from: E */
    private TabLayoutOnPageChangeListener f136163E;

    /* JADX INFO: renamed from: F */
    private final TabTitleDelimitersController f136164F;

    /* JADX INFO: renamed from: G */
    private InputFocusTracker f136165G;

    /* JADX INFO: renamed from: H */
    private final Pools.Pool f136166H;

    /* JADX INFO: renamed from: b */
    private final ArrayList f136167b;

    /* JADX INFO: renamed from: c */
    private Tab f136168c;

    /* JADX INFO: renamed from: d */
    private final OvalIndicators f136169d;

    /* JADX INFO: renamed from: f */
    private int f136170f;

    /* JADX INFO: renamed from: g */
    private int f136171g;

    /* JADX INFO: renamed from: h */
    private int f136172h;

    /* JADX INFO: renamed from: i */
    private int f136173i;

    /* JADX INFO: renamed from: j */
    private long f136174j;

    /* JADX INFO: renamed from: k */
    private int f136175k;

    /* JADX INFO: renamed from: l */
    private DivTypefaceProvider f136176l;

    /* JADX INFO: renamed from: m */
    private ColorStateList f136177m;

    /* JADX INFO: renamed from: n */
    private boolean f136178n;

    /* JADX INFO: renamed from: o */
    private int f136179o;

    /* JADX INFO: renamed from: p */
    private final int f136180p;

    /* JADX INFO: renamed from: q */
    private final int f136181q;

    /* JADX INFO: renamed from: r */
    private final int f136182r;

    /* JADX INFO: renamed from: s */
    private final boolean f136183s;

    /* JADX INFO: renamed from: t */
    private final boolean f136184t;

    /* JADX INFO: renamed from: u */
    private final int f136185u;

    /* JADX INFO: renamed from: v */
    private final NestedHorizontalScrollCompanion f136186v;

    /* JADX INFO: renamed from: w */
    private int f136187w;

    /* JADX INFO: renamed from: x */
    private int f136188x;

    /* JADX INFO: renamed from: y */
    private int f136189y;

    /* JADX INFO: renamed from: z */
    private OnTabSelectedListener f136190z;

    /* JADX INFO: renamed from: com.yandex.div.internal.widget.tabs.BaseIndicatorTabLayout$1 */
    /* JADX INFO: loaded from: classes8.dex */
    static /* synthetic */ class C190571 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f136191a;

        static {
            int[] iArr = new int[AnimationType.values().length];
            f136191a = iArr;
            try {
                iArr[AnimationType.FADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f136191a[AnimationType.SLIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public enum AnimationType {
        SLIDE,
        FADE,
        NONE
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    /* JADX INFO: loaded from: classes5.dex */
    public interface OnTabSelectedListener {
        /* JADX INFO: renamed from: a */
        void mo124050a(Tab tab);

        /* JADX INFO: renamed from: b */
        void mo124051b(Tab tab);

        /* JADX INFO: renamed from: c */
        void mo124052c(Tab tab);
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class OvalIndicators extends LinearLayout {

        /* JADX INFO: renamed from: b */
        protected int f136196b;

        /* JADX INFO: renamed from: c */
        protected int f136197c;

        /* JADX INFO: renamed from: d */
        protected int f136198d;

        /* JADX INFO: renamed from: f */
        protected int f136199f;

        /* JADX INFO: renamed from: g */
        protected float f136200g;

        /* JADX INFO: renamed from: h */
        protected int f136201h;

        /* JADX INFO: renamed from: i */
        protected int[] f136202i;

        /* JADX INFO: renamed from: j */
        protected int[] f136203j;

        /* JADX INFO: renamed from: k */
        protected float[] f136204k;

        /* JADX INFO: renamed from: l */
        protected int f136205l;

        /* JADX INFO: renamed from: m */
        protected int f136206m;

        /* JADX INFO: renamed from: n */
        private int f136207n;

        /* JADX INFO: renamed from: o */
        protected ValueAnimator f136208o;

        /* JADX INFO: renamed from: p */
        private final Paint f136209p;

        /* JADX INFO: renamed from: q */
        private final Path f136210q;

        /* JADX INFO: renamed from: r */
        private final RectF f136211r;

        /* JADX INFO: renamed from: s */
        private final int f136212s;

        /* JADX INFO: renamed from: t */
        private final int f136213t;

        /* JADX INFO: renamed from: u */
        private boolean f136214u;

        /* JADX INFO: renamed from: v */
        private float f136215v;

        /* JADX INFO: renamed from: w */
        private int f136216w;

        /* JADX INFO: renamed from: x */
        private AnimationType f136217x;

        private OvalIndicators(Context context, int i3, int i4) {
            super(context);
            this.f136197c = -1;
            this.f136198d = -1;
            this.f136199f = -1;
            this.f136201h = 0;
            this.f136205l = -1;
            this.f136206m = -1;
            this.f136215v = 1.0f;
            this.f136216w = -1;
            this.f136217x = AnimationType.SLIDE;
            setId(R.id.f131634u);
            setWillNotDraw(false);
            int childCount = getChildCount();
            this.f136207n = childCount;
            if (this.f136214u) {
                this.f136207n = (childCount + 1) / 2;
            }
            m124061m(this.f136207n);
            Paint paint = new Paint();
            this.f136209p = paint;
            paint.setAntiAlias(true);
            this.f136211r = new RectF();
            this.f136212s = i3;
            this.f136213t = i4;
            this.f136210q = new Path();
            this.f136204k = new float[8];
        }

        /* synthetic */ OvalIndicators(Context context, int i3, int i4, C190571 c190571) {
            this(context, i3, i4);
        }

        /* JADX INFO: renamed from: h */
        private static float m124058h(float f3, float f4, float f5) {
            if (f5 <= 0.0f || f4 <= 0.0f) {
                return 0.0f;
            }
            float fMin = Math.min(f5, f4) / 2.0f;
            if (f3 == -1.0f) {
                return fMin;
            }
            if (f3 > fMin) {
                Log.m123253b("BaseIndicatorTabLayout", "Corner radius is too big");
            }
            return Math.min(f3, fMin);
        }

        /* JADX INFO: renamed from: i */
        private void m124059i(Canvas canvas, int i3, int i4, float f3, int i5, float f4) {
            if (i3 < 0 || i4 <= i3) {
                return;
            }
            this.f136211r.set(i3, this.f136212s, i4, f3 - this.f136213t);
            float fWidth = this.f136211r.width();
            float fHeight = this.f136211r.height();
            float[] fArr = new float[8];
            for (int i6 = 0; i6 < 8; i6++) {
                fArr[i6] = m124058h(this.f136204k[i6], fWidth, fHeight);
            }
            this.f136210q.reset();
            this.f136210q.addRoundRect(this.f136211r, fArr, Path.Direction.CW);
            this.f136210q.close();
            this.f136209p.setColor(i5);
            this.f136209p.setAlpha(Math.round(this.f136209p.getAlpha() * f4));
            canvas.drawPath(this.f136210q, this.f136209p);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public int m124060k(int i3) {
            return (!this.f136214u || i3 == -1) ? i3 : i3 * 2;
        }

        /* JADX INFO: renamed from: m */
        private void m124061m(int i3) {
            this.f136207n = i3;
            this.f136202i = new int[i3];
            this.f136203j = new int[i3];
            for (int i4 = 0; i4 < this.f136207n; i4++) {
                this.f136202i[i4] = -1;
                this.f136203j[i4] = -1;
            }
        }

        /* JADX INFO: renamed from: n */
        private static boolean m124062n(int i3) {
            return (i3 >> 24) == 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public /* synthetic */ void m124063o(ValueAnimator valueAnimator) {
            this.f136215v = 1.0f - valueAnimator.getAnimatedFraction();
            ViewCompat.m27938m0(this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public /* synthetic */ void m124064p(int i3, int i4, int i5, int i6, ValueAnimator valueAnimator) {
            float animatedFraction = valueAnimator.getAnimatedFraction();
            m124084z(m124065q(i3, i4, animatedFraction), m124065q(i5, i6, animatedFraction));
            ViewCompat.m27938m0(this);
        }

        /* JADX INFO: renamed from: q */
        private static int m124065q(int i3, int i4, float f3) {
            return i3 + Math.round(f3 * (i4 - i3));
        }

        /* JADX INFO: renamed from: x */
        private ViewGroup.MarginLayoutParams m124066x(ViewGroup.LayoutParams layoutParams, int i3) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = i3;
            return marginLayoutParams;
        }

        /* JADX INFO: renamed from: A */
        void m124067A(int i3, float f3) {
            ValueAnimator valueAnimator = this.f136208o;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f136208o.cancel();
            }
            this.f136199f = i3;
            this.f136200g = f3;
            m124071E();
            m124072F();
        }

        /* JADX INFO: renamed from: B */
        protected void m124068B(int i3, int i4, int i5) {
            int[] iArr = this.f136202i;
            int i6 = iArr[i3];
            int[] iArr2 = this.f136203j;
            int i7 = iArr2[i3];
            if (i4 == i6 && i5 == i7) {
                return;
            }
            iArr[i3] = i4;
            iArr2[i3] = i5;
            ViewCompat.m27938m0(this);
        }

        /* JADX INFO: renamed from: C */
        protected void m124069C(int i3, long j3) {
            if (i3 != this.f136199f) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setInterpolator(BaseIndicatorTabLayout.f136157I);
                valueAnimatorOfFloat.setDuration(j3);
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.yandex.div.internal.widget.tabs.i
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        this.f136301a.m124063o(valueAnimator);
                    }
                });
                valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.yandex.div.internal.widget.tabs.BaseIndicatorTabLayout.OvalIndicators.2

                    /* JADX INFO: renamed from: a */
                    private boolean f136220a = false;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                        this.f136220a = true;
                        OvalIndicators.this.f136215v = 1.0f;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (this.f136220a) {
                            return;
                        }
                        OvalIndicators ovalIndicators = OvalIndicators.this;
                        ovalIndicators.f136199f = ovalIndicators.f136216w;
                        OvalIndicators.this.f136200g = 0.0f;
                    }
                });
                this.f136216w = i3;
                this.f136208o = valueAnimatorOfFloat;
                valueAnimatorOfFloat.start();
            }
        }

        /* JADX INFO: renamed from: D */
        protected void m124070D(int i3, long j3, final int i4, final int i5, final int i6, final int i7) {
            if (i4 == i6 && i5 == i7) {
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setInterpolator(BaseIndicatorTabLayout.f136157I);
            valueAnimatorOfFloat.setDuration(j3);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.yandex.div.internal.widget.tabs.h
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f136296a.m124064p(i4, i6, i5, i7, valueAnimator);
                }
            });
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.yandex.div.internal.widget.tabs.BaseIndicatorTabLayout.OvalIndicators.1

                /* JADX INFO: renamed from: a */
                private boolean f136218a = false;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    this.f136218a = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (this.f136218a) {
                        return;
                    }
                    OvalIndicators ovalIndicators = OvalIndicators.this;
                    ovalIndicators.f136199f = ovalIndicators.f136216w;
                    OvalIndicators.this.f136200g = 0.0f;
                }
            });
            this.f136216w = i3;
            this.f136208o = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
        }

        /* JADX INFO: renamed from: E */
        protected void m124071E() {
            int i3;
            int right;
            int i4;
            int i5;
            int childCount = getChildCount();
            if (childCount != this.f136207n) {
                m124061m(childCount);
            }
            int iM124060k = m124060k(this.f136199f);
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                if (childAt instanceof TabView) {
                    if (childAt.getWidth() > 0) {
                        int left = childAt.getLeft();
                        right = childAt.getRight();
                        if (this.f136217x != AnimationType.SLIDE || i6 != iM124060k || this.f136200g <= 0.0f || i6 >= childCount - 1) {
                            i4 = left;
                            i5 = i4;
                            i3 = right;
                        } else {
                            View childAt2 = getChildAt(this.f136214u ? i6 + 2 : i6 + 1);
                            float left2 = this.f136200g * childAt2.getLeft();
                            float f3 = this.f136200g;
                            i5 = (int) (left2 + ((1.0f - f3) * left));
                            int right2 = (int) ((f3 * childAt2.getRight()) + ((1.0f - this.f136200g) * right));
                            i4 = left;
                            i3 = right2;
                        }
                    } else {
                        i3 = -1;
                        right = -1;
                        i4 = -1;
                        i5 = -1;
                    }
                    m124068B(i6, i4, right);
                    if (i6 == iM124060k) {
                        m124084z(i5, i3);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: F */
        protected void m124072F() {
            float f3 = 1.0f - this.f136200g;
            if (f3 != this.f136215v) {
                this.f136215v = f3;
                int i3 = this.f136199f + 1;
                if (i3 >= this.f136207n) {
                    i3 = -1;
                }
                this.f136216w = i3;
                ViewCompat.m27938m0(this);
            }
        }

        @Override // android.view.ViewGroup
        public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
            int childCount = getChildCount();
            if (i3 < 0) {
                i3 = childCount;
            }
            if (i3 != 0) {
                super.addView(view, i3, m124066x(layoutParams, this.f136201h));
                return;
            }
            if (childCount != 0) {
                View childAt = getChildAt(0);
                updateViewLayout(childAt, m124066x(childAt.getLayoutParams(), this.f136201h));
            }
            super.addView(view, i3, m124066x(layoutParams, 0));
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            float height = getHeight();
            if (this.f136198d != -1) {
                int i3 = this.f136207n;
                for (int i4 = 0; i4 < i3; i4++) {
                    m124059i(canvas, this.f136202i[i4], this.f136203j[i4], height, this.f136198d, 1.0f);
                }
            }
            if (this.f136197c != -1) {
                int iM124060k = m124060k(this.f136199f);
                int iM124060k2 = m124060k(this.f136216w);
                int i5 = C190571.f136191a[this.f136217x.ordinal()];
                if (i5 == 1) {
                    m124059i(canvas, this.f136202i[iM124060k], this.f136203j[iM124060k], height, this.f136197c, this.f136215v);
                    if (this.f136216w != -1) {
                        m124059i(canvas, this.f136202i[iM124060k2], this.f136203j[iM124060k2], height, this.f136197c, 1.0f - this.f136215v);
                    }
                } else if (i5 != 2) {
                    m124059i(canvas, this.f136202i[iM124060k], this.f136203j[iM124060k], height, this.f136197c, 1.0f);
                } else {
                    m124059i(canvas, this.f136205l, this.f136206m, height, this.f136197c, 1.0f);
                }
            }
            super.draw(canvas);
        }

        /* JADX INFO: renamed from: f */
        void m124073f(int i3, long j3) {
            ValueAnimator valueAnimator = this.f136208o;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.f136208o.cancel();
                j3 = Math.round((1.0f - this.f136208o.getAnimatedFraction()) * this.f136208o.getDuration());
            }
            long j4 = j3;
            View viewM124075j = m124075j(i3);
            if (viewM124075j == null) {
                m124071E();
                return;
            }
            int i4 = C190571.f136191a[this.f136217x.ordinal()];
            if (i4 == 1) {
                m124069C(i3, j4);
            } else if (i4 != 2) {
                m124067A(i3, 0.0f);
            } else {
                m124070D(i3, j4, this.f136205l, this.f136206m, viewM124075j.getLeft(), viewM124075j.getRight());
            }
        }

        /* JADX INFO: renamed from: g */
        boolean m124074g() {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (getChildAt(i3).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: j */
        View m124075j(int i3) {
            return getChildAt(m124060k(i3));
        }

        /* JADX INFO: renamed from: l */
        boolean m124076l() {
            return this.f136214u;
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        protected void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
            super.onLayout(z2, i3, i4, i5, i6);
            m124071E();
            ValueAnimator valueAnimator = this.f136208o;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                return;
            }
            this.f136208o.cancel();
            m124073f(this.f136216w, Math.round((1.0f - this.f136208o.getAnimatedFraction()) * this.f136208o.getDuration()));
        }

        /* JADX INFO: renamed from: r */
        void m124077r(AnimationType animationType) {
            if (this.f136217x != animationType) {
                this.f136217x = animationType;
                ValueAnimator valueAnimator = this.f136208o;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.f136208o.cancel();
            }
        }

        /* JADX INFO: renamed from: s */
        void m124078s(boolean z2) {
            if (this.f136214u != z2) {
                this.f136214u = z2;
                m124072F();
                m124071E();
            }
        }

        /* JADX INFO: renamed from: t */
        void m124079t(int i3) {
            if (this.f136198d != i3) {
                if (m124062n(i3)) {
                    this.f136198d = -1;
                } else {
                    this.f136198d = i3;
                }
                ViewCompat.m27938m0(this);
            }
        }

        /* JADX INFO: renamed from: u */
        void m124080u(float[] fArr) {
            if (Arrays.equals(this.f136204k, fArr)) {
                return;
            }
            this.f136204k = fArr;
            ViewCompat.m27938m0(this);
        }

        /* JADX INFO: renamed from: v */
        void m124081v(int i3) {
            if (this.f136196b != i3) {
                this.f136196b = i3;
                ViewCompat.m27938m0(this);
            }
        }

        /* JADX INFO: renamed from: w */
        void m124082w(int i3) {
            if (i3 != this.f136201h) {
                this.f136201h = i3;
                int childCount = getChildCount();
                for (int i4 = 1; i4 < childCount; i4++) {
                    View childAt = getChildAt(i4);
                    updateViewLayout(childAt, m124066x(childAt.getLayoutParams(), this.f136201h));
                }
            }
        }

        /* JADX INFO: renamed from: y */
        void m124083y(int i3) {
            if (this.f136197c != i3) {
                if (m124062n(i3)) {
                    this.f136197c = -1;
                } else {
                    this.f136197c = i3;
                }
                ViewCompat.m27938m0(this);
            }
        }

        /* JADX INFO: renamed from: z */
        protected void m124084z(int i3, int i4) {
            if (i3 == this.f136205l && i4 == this.f136206m) {
                return;
            }
            this.f136205l = i3;
            this.f136206m = i4;
            ViewCompat.m27938m0(this);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private class PagerAdapterObserver extends DataSetObserver {
        private PagerAdapterObserver() {
        }

        /* synthetic */ PagerAdapterObserver(BaseIndicatorTabLayout baseIndicatorTabLayout, C190571 c190571) {
            this();
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            BaseIndicatorTabLayout.this.m124011E();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            BaseIndicatorTabLayout.this.m124011E();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class Tab {

        /* JADX INFO: renamed from: a */
        private CharSequence f136223a;

        /* JADX INFO: renamed from: b */
        private int f136224b;

        /* JADX INFO: renamed from: c */
        private BaseIndicatorTabLayout f136225c;

        /* JADX INFO: renamed from: d */
        private TabView f136226d;

        private Tab() {
            this.f136224b = -1;
        }

        /* synthetic */ Tab(C190571 c190571) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public void m124090i() {
            this.f136225c = null;
            this.f136226d = null;
            this.f136223a = null;
            this.f136224b = -1;
        }

        /* JADX INFO: renamed from: m */
        private void m124091m() {
            TabView tabView = this.f136226d;
            if (tabView != null) {
                tabView.m124133H();
            }
        }

        /* JADX INFO: renamed from: f */
        public int m124092f() {
            return this.f136224b;
        }

        /* JADX INFO: renamed from: g */
        public TabView m124093g() {
            return this.f136226d;
        }

        /* JADX INFO: renamed from: h */
        public CharSequence m124094h() {
            return this.f136223a;
        }

        /* JADX INFO: renamed from: j */
        public void m124095j() {
            BaseIndicatorTabLayout baseIndicatorTabLayout = this.f136225c;
            if (baseIndicatorTabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            baseIndicatorTabLayout.m124039I(this);
        }

        /* JADX INFO: renamed from: k */
        void m124096k(int i3) {
            this.f136224b = i3;
        }

        /* JADX INFO: renamed from: l */
        public Tab m124097l(CharSequence charSequence) {
            this.f136223a = charSequence;
            m124091m();
            return this;
        }
    }

    public static class TabLayoutOnPageChangeListener implements ViewPager.OnPageChangeListener {

        /* JADX INFO: renamed from: a */
        private final WeakReference f136227a;

        /* JADX INFO: renamed from: b */
        private int f136228b;

        /* JADX INFO: renamed from: c */
        private int f136229c;

        TabLayoutOnPageChangeListener(BaseIndicatorTabLayout baseIndicatorTabLayout) {
            this.f136227a = new WeakReference(baseIndicatorTabLayout);
        }

        /* JADX INFO: renamed from: a */
        public void m124098a() {
            this.f136229c = 0;
            this.f136228b = 0;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: b */
        public void mo41264b(int i3) {
            BaseIndicatorTabLayout baseIndicatorTabLayout = (BaseIndicatorTabLayout) this.f136227a.get();
            if (baseIndicatorTabLayout == null || baseIndicatorTabLayout.getSelectedTabPosition() == i3) {
                return;
            }
            int i4 = this.f136229c;
            baseIndicatorTabLayout.m124040J(baseIndicatorTabLayout.m124048y(i3), i4 == 0 || (i4 == 2 && this.f136228b == 0));
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: c */
        public void mo41265c(int i3, float f3, int i4) {
            BaseIndicatorTabLayout baseIndicatorTabLayout = (BaseIndicatorTabLayout) this.f136227a.get();
            if (baseIndicatorTabLayout != null) {
                if (this.f136229c != 2 || this.f136228b == 1) {
                    baseIndicatorTabLayout.m124014M(i3, f3, true, true);
                }
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: d */
        public void mo41266d(int i3) {
            this.f136228b = this.f136229c;
            this.f136229c = i3;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    public static class ViewPagerOnTabSelectedListener implements OnTabSelectedListener {

        /* JADX INFO: renamed from: a */
        private final ViewPager f136230a;

        ViewPagerOnTabSelectedListener(ViewPager viewPager) {
            this.f136230a = viewPager;
        }

        @Override // com.yandex.div.internal.widget.tabs.BaseIndicatorTabLayout.OnTabSelectedListener
        /* JADX INFO: renamed from: a */
        public void mo124050a(Tab tab) {
        }

        @Override // com.yandex.div.internal.widget.tabs.BaseIndicatorTabLayout.OnTabSelectedListener
        /* JADX INFO: renamed from: b */
        public void mo124051b(Tab tab) {
        }

        @Override // com.yandex.div.internal.widget.tabs.BaseIndicatorTabLayout.OnTabSelectedListener
        /* JADX INFO: renamed from: c */
        public void mo124052c(Tab tab) {
            this.f136230a.setCurrentItem(tab.m124092f());
        }
    }

    public BaseIndicatorTabLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f136167b = new ArrayList();
        this.f136174j = 300L;
        this.f136176l = DivTypefaceProvider.f132175b;
        this.f136179o = Integer.MAX_VALUE;
        this.f136186v = new NestedHorizontalScrollCompanion(this);
        this.f136166H = new Pools.SimplePool(12);
        setHorizontalScrollBarEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f131669s, i3, R.style.f131639c);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R.styleable.f131655e, 0, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R.styleable.f131659i, 0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R.styleable.f131658h, 0);
        this.f136178n = typedArrayObtainStyledAttributes2.getBoolean(R.styleable.f131662l, false);
        this.f136188x = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R.styleable.f131656f, 0);
        this.f136183s = typedArrayObtainStyledAttributes2.getBoolean(R.styleable.f131657g, true);
        this.f136184t = typedArrayObtainStyledAttributes2.getBoolean(R.styleable.f131661k, false);
        this.f136185u = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R.styleable.f131660j, 0);
        typedArrayObtainStyledAttributes2.recycle();
        OvalIndicators ovalIndicators = new OvalIndicators(context, dimensionPixelSize, dimensionPixelSize2, null);
        this.f136169d = ovalIndicators;
        super.addView(ovalIndicators, 0, new FrameLayout.LayoutParams(-2, -1));
        ovalIndicators.m124081v(typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f131673w, 0));
        ovalIndicators.m124083y(typedArrayObtainStyledAttributes.getColor(R.styleable.f131672v, 0));
        ovalIndicators.m124079t(typedArrayObtainStyledAttributes.getColor(R.styleable.f131670t, 0));
        this.f136164F = new TabTitleDelimitersController(getContext(), ovalIndicators);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f131642A, 0);
        this.f136173i = dimensionPixelSize3;
        this.f136172h = dimensionPixelSize3;
        this.f136171g = dimensionPixelSize3;
        this.f136170f = dimensionPixelSize3;
        this.f136170f = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f131645D, dimensionPixelSize3);
        this.f136171g = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f131646E, this.f136171g);
        this.f136172h = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f131644C, this.f136172h);
        this.f136173i = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f131643B, this.f136173i);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.f131648G, R.style.f131640d);
        this.f136175k = resourceId;
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(resourceId, androidx.appcompat.R.styleable.f2008c3);
        try {
            this.f136177m = typedArrayObtainStyledAttributes3.getColorStateList(androidx.appcompat.R.styleable.f2030g3);
            typedArrayObtainStyledAttributes3.recycle();
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f131649H)) {
                this.f136177m = typedArrayObtainStyledAttributes.getColorStateList(R.styleable.f131649H);
            }
            if (typedArrayObtainStyledAttributes.hasValue(R.styleable.f131647F)) {
                this.f136177m = m124031v(this.f136177m.getDefaultColor(), typedArrayObtainStyledAttributes.getColor(R.styleable.f131647F, 0));
            }
            this.f136180p = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f131675y, -1);
            this.f136181q = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f131674x, -1);
            this.f136187w = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.f131671u, 0);
            this.f136189y = typedArrayObtainStyledAttributes.getInt(R.styleable.f131676z, 1);
            typedArrayObtainStyledAttributes.recycle();
            this.f136182r = getResources().getDimensionPixelSize(R.dimen.f131604f);
            m124027q();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes3.recycle();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public /* synthetic */ void m124010A(ValueAnimator valueAnimator) {
        scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public void m124011E() {
        int currentItem;
        m124037F();
        PagerAdapter pagerAdapter = this.f136161C;
        if (pagerAdapter == null) {
            m124037F();
            return;
        }
        int count = pagerAdapter.getCount();
        for (int i3 = 0; i3 < count; i3++) {
            m124045l(m124034B().m124097l(this.f136161C.getPageTitle(i3)), false);
        }
        ViewPager viewPager = this.f136160B;
        if (viewPager == null || count <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
            return;
        }
        m124039I(m124048y(currentItem));
    }

    /* JADX INFO: renamed from: G */
    private void m124012G(int i3) {
        TabView tabView = (TabView) this.f136169d.getChildAt(i3);
        int iM124060k = this.f136169d.m124060k(i3);
        this.f136169d.removeViewAt(iM124060k);
        this.f136164F.m124117f(iM124060k);
        if (tabView != null) {
            tabView.m124130D();
            this.f136166H.mo27661b(tabView);
        }
        requestLayout();
    }

    /* JADX INFO: renamed from: K */
    private void m124013K(PagerAdapter pagerAdapter, boolean z2) {
        DataSetObserver dataSetObserver;
        PagerAdapter pagerAdapter2 = this.f136161C;
        if (pagerAdapter2 != null && (dataSetObserver = this.f136162D) != null) {
            pagerAdapter2.unregisterDataSetObserver(dataSetObserver);
        }
        this.f136161C = pagerAdapter;
        if (z2 && pagerAdapter != null) {
            if (this.f136162D == null) {
                this.f136162D = new PagerAdapterObserver(this, null);
            }
            pagerAdapter.registerDataSetObserver(this.f136162D);
        }
        m124011E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public void m124014M(int i3, float f3, boolean z2, boolean z3) {
        int iRound = Math.round(i3 + f3);
        if (iRound < 0 || iRound >= this.f136169d.getChildCount()) {
            return;
        }
        if (z3) {
            this.f136169d.m124067A(i3, f3);
        }
        ValueAnimator valueAnimator = this.f136159A;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f136159A.cancel();
        }
        scrollTo(m124028s(i3, f3), 0);
        if (z2) {
            setSelectedTabView(iRound);
        }
    }

    /* JADX INFO: renamed from: N */
    private void m124015N() {
        int iM124092f;
        Tab tab = this.f136168c;
        if (tab == null || (iM124092f = tab.m124092f()) == -1) {
            return;
        }
        m124041L(iM124092f, 0.0f, true);
    }

    /* JADX INFO: renamed from: Q */
    private void m124016Q(LinearLayout.LayoutParams layoutParams) {
        layoutParams.width = -2;
        layoutParams.weight = 0.0f;
    }

    /* JADX INFO: renamed from: R */
    private void m124017R(boolean z2) {
        for (int i3 = 0; i3 < this.f136169d.getChildCount(); i3++) {
            View childAt = this.f136169d.getChildAt(i3);
            if (childAt instanceof TabView) {
                childAt.setMinimumWidth(getTabMinWidth());
                m124016Q((LinearLayout.LayoutParams) childAt.getLayoutParams());
                if (z2) {
                    childAt.requestLayout();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getTabMaxWidth() {
        return this.f136179o;
    }

    private int getTabMinWidth() {
        int i3 = this.f136180p;
        if (i3 != -1) {
            return i3;
        }
        if (this.f136189y == 0) {
            return this.f136182r;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f136169d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    /* JADX INFO: renamed from: m */
    private void m124023m(TabItem tabItem) {
        Tab tabM124034B = m124034B();
        CharSequence charSequence = tabItem.f136244b;
        if (charSequence != null) {
            tabM124034B.m124097l(charSequence);
        }
        m124044k(tabM124034B);
    }

    /* JADX INFO: renamed from: n */
    private void m124024n(Tab tab, boolean z2) {
        TabView tabView = tab.f136226d;
        this.f136169d.addView(tabView, m124032w());
        this.f136164F.m124116e(this.f136169d.getChildCount() - 1);
        if (z2) {
            tabView.setSelected(true);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m124025o(View view) {
        if (!(view instanceof TabItem)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        m124023m((TabItem) view);
    }

    /* JADX INFO: renamed from: p */
    private void m124026p(int i3) {
        if (i3 == -1) {
            return;
        }
        if (getWindowToken() == null || !ViewsKt.m120820d(this) || this.f136169d.m124074g()) {
            m124041L(i3, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int iM124028s = m124028s(i3, 0.0f);
        if (scrollX != iM124028s) {
            if (this.f136159A == null) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(new int[0]);
                this.f136159A = valueAnimatorOfInt;
                valueAnimatorOfInt.setInterpolator(f136157I);
                this.f136159A.setDuration(this.f136174j);
                this.f136159A.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.yandex.div.internal.widget.tabs.e
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        this.f136293a.m124010A(valueAnimator);
                    }
                });
            }
            this.f136159A.setIntValues(scrollX, iM124028s);
            this.f136159A.start();
        }
        this.f136169d.m124073f(i3, this.f136174j);
    }

    /* JADX INFO: renamed from: q */
    private void m124027q() {
        int iMax;
        int iMax2;
        if (this.f136189y == 0) {
            iMax = Math.max(0, this.f136187w - this.f136170f);
            iMax2 = Math.max(0, this.f136188x - this.f136172h);
        } else {
            iMax = 0;
            iMax2 = 0;
        }
        ViewCompat.m27889O0(this.f136169d, iMax, 0, iMax2, 0);
        if (this.f136189y != 1) {
            this.f136169d.setGravity(8388611);
        } else {
            this.f136169d.setGravity(1);
        }
        m124017R(true);
    }

    /* JADX INFO: renamed from: s */
    private int m124028s(int i3, float f3) {
        View viewM124075j;
        int left;
        int width;
        if (this.f136189y != 0 || (viewM124075j = this.f136169d.m124075j(i3)) == null) {
            return 0;
        }
        int width2 = viewM124075j.getWidth();
        if (this.f136184t) {
            left = viewM124075j.getLeft();
            width = this.f136185u;
        } else {
            int i4 = i3 + 1;
            View childAt = i4 < this.f136169d.getChildCount() ? this.f136169d.getChildAt(i4) : null;
            left = viewM124075j.getLeft() + ((int) ((width2 + (childAt != null ? childAt.getWidth() : 0)) * f3 * 0.5f)) + (viewM124075j.getWidth() / 2);
            width = getWidth() / 2;
        }
        return left - width;
    }

    private void setSelectedTabView(int i3) {
        int childCount = this.f136169d.getChildCount();
        int iM124060k = this.f136169d.m124060k(i3);
        if (iM124060k >= childCount || this.f136169d.getChildAt(iM124060k).isSelected()) {
            return;
        }
        int i4 = 0;
        while (i4 < childCount) {
            this.f136169d.getChildAt(i4).setSelected(i4 == iM124060k);
            i4++;
        }
    }

    /* JADX INFO: renamed from: t */
    private void m124029t(Tab tab, int i3) {
        tab.m124096k(i3);
        this.f136167b.add(i3, tab);
        int size = this.f136167b.size();
        while (true) {
            i3++;
            if (i3 >= size) {
                return;
            } else {
                ((Tab) this.f136167b.get(i3)).m124096k(i3);
            }
        }
    }

    /* JADX INFO: renamed from: u */
    private void m124030u(TabView tabView) {
        tabView.m124131E(this.f136170f, this.f136171g, this.f136172h, this.f136173i);
        tabView.m124132F(this.f136176l, this.f136175k);
        tabView.setInputFocusTracker(this.f136165G);
        tabView.setTextColorList(this.f136177m);
        tabView.setBoldTextOnSelection(this.f136178n);
        tabView.setEllipsizeEnabled(this.f136183s);
        tabView.setMaxWidthProvider(new TabView.MaxWidthProvider() { // from class: com.yandex.div.internal.widget.tabs.f
            @Override // com.yandex.div.internal.widget.tabs.TabView.MaxWidthProvider
            /* JADX INFO: renamed from: w */
            public final int mo124134w() {
                return this.f136294a.getTabMaxWidth();
            }
        });
        tabView.setOnUpdateListener(new TabView.OnUpdateListener() { // from class: com.yandex.div.internal.widget.tabs.g
            @Override // com.yandex.div.internal.widget.tabs.TabView.OnUpdateListener
            /* JADX INFO: renamed from: a */
            public final void mo124135a(TabView tabView2) {
                this.f136295a.m124036D(tabView2);
            }
        });
    }

    /* JADX INFO: renamed from: v */
    private static ColorStateList m124031v(int i3, int i4) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i4, i3});
    }

    /* JADX INFO: renamed from: w */
    private LinearLayout.LayoutParams m124032w() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        m124016Q(layoutParams);
        return layoutParams;
    }

    /* JADX INFO: renamed from: z */
    private TabView m124033z(Tab tab) {
        TabView tabViewMo124047x = (TabView) this.f136166H.mo27660a();
        if (tabViewMo124047x == null) {
            tabViewMo124047x = mo124047x(getContext());
            m124030u(tabViewMo124047x);
            m124035C(tabViewMo124047x);
        }
        tabViewMo124047x.setTab(tab);
        tabViewMo124047x.setFocusable(true);
        tabViewMo124047x.setMinimumWidth(getTabMinWidth());
        return tabViewMo124047x;
    }

    /* JADX INFO: renamed from: B */
    public Tab m124034B() {
        Tab tab = (Tab) f136158J.mo27660a();
        if (tab == null) {
            tab = new Tab(null);
        }
        tab.f136225c = this;
        tab.f136226d = m124033z(tab);
        return tab;
    }

    /* JADX INFO: renamed from: C */
    protected void m124035C(TextView textView) {
    }

    /* JADX INFO: renamed from: D */
    protected void m124036D(TextView textView) {
    }

    /* JADX INFO: renamed from: F */
    public void m124037F() {
        for (int size = this.f136167b.size() - 1; size >= 0; size--) {
            m124012G(size);
        }
        Iterator it = this.f136167b.iterator();
        while (it.hasNext()) {
            Tab tab = (Tab) it.next();
            it.remove();
            tab.m124090i();
            f136158J.mo27661b(tab);
        }
        this.f136168c = null;
    }

    /* JADX INFO: renamed from: H */
    public void m124038H(int i3) {
        Tab tabM124048y;
        if (getSelectedTabPosition() == i3 || (tabM124048y = m124048y(i3)) == null) {
            return;
        }
        tabM124048y.m124095j();
    }

    /* JADX INFO: renamed from: I */
    void m124039I(Tab tab) {
        m124040J(tab, true);
    }

    /* JADX INFO: renamed from: J */
    void m124040J(Tab tab, boolean z2) {
        OnTabSelectedListener onTabSelectedListener;
        OnTabSelectedListener onTabSelectedListener2;
        Tab tab2 = this.f136168c;
        if (tab2 == tab) {
            if (tab2 != null) {
                OnTabSelectedListener onTabSelectedListener3 = this.f136190z;
                if (onTabSelectedListener3 != null) {
                    onTabSelectedListener3.mo124050a(tab2);
                }
                m124026p(tab.m124092f());
                return;
            }
            return;
        }
        if (z2) {
            int iM124092f = tab != null ? tab.m124092f() : -1;
            if (iM124092f != -1) {
                setSelectedTabView(iM124092f);
            }
            Tab tab3 = this.f136168c;
            if ((tab3 == null || tab3.m124092f() == -1) && iM124092f != -1) {
                m124041L(iM124092f, 0.0f, true);
            } else {
                m124026p(iM124092f);
            }
        }
        Tab tab4 = this.f136168c;
        if (tab4 != null && (onTabSelectedListener2 = this.f136190z) != null) {
            onTabSelectedListener2.mo124051b(tab4);
        }
        this.f136168c = tab;
        if (tab == null || (onTabSelectedListener = this.f136190z) == null) {
            return;
        }
        onTabSelectedListener.mo124052c(tab);
    }

    /* JADX INFO: renamed from: L */
    public void m124041L(int i3, float f3, boolean z2) {
        m124014M(i3, f3, z2, true);
    }

    /* JADX INFO: renamed from: O */
    public void m124042O(Bitmap bitmap, int i3, int i4) {
        this.f136164F.m124118g(bitmap, i3, i4);
    }

    /* JADX INFO: renamed from: P */
    public void m124043P(int i3, int i4) {
        setTabTextColors(m124031v(i3, i4));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        m124025o(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i3) {
        m124025o(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        m124025o(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m124025o(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        this.f136186v.m123547c(motionEvent);
        return zDispatchTouchEvent;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @NonNull
    public TabLayoutOnPageChangeListener getPageChangeListener() {
        if (this.f136163E == null) {
            this.f136163E = new TabLayoutOnPageChangeListener(this);
        }
        return this.f136163E;
    }

    public int getSelectedTabPosition() {
        Tab tab = this.f136168c;
        if (tab != null) {
            return tab.m124092f();
        }
        return -1;
    }

    @ColorInt
    public int getSelectedTabTextColor() {
        return this.f136177m.getColorForState(HorizontalScrollView.SELECTED_STATE_SET, -1);
    }

    public int getTabCount() {
        return this.f136167b.size();
    }

    public int getTabMode() {
        return this.f136189y;
    }

    @Nullable
    public ColorStateList getTabTextColors() {
        return this.f136177m;
    }

    /* JADX INFO: renamed from: k */
    public void m124044k(Tab tab) {
        m124045l(tab, this.f136167b.isEmpty());
    }

    /* JADX INFO: renamed from: l */
    public void m124045l(Tab tab, boolean z2) {
        if (tab.f136225c != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        m124024n(tab, z2);
        m124029t(tab, this.f136167b.size());
        if (z2) {
            tab.m124095j();
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i3, int i4) {
        int iM121327I = BaseDivViewExtensionsKt.m121327I(44, getResources().getDisplayMetrics()) + getPaddingTop() + getPaddingBottom();
        int mode = View.MeasureSpec.getMode(i4);
        if (mode == Integer.MIN_VALUE) {
            i4 = View.MeasureSpec.makeMeasureSpec(Math.min(iM121327I, View.MeasureSpec.getSize(i4)), 1073741824);
        } else if (mode == 0) {
            i4 = View.MeasureSpec.makeMeasureSpec(iM121327I, 1073741824);
        }
        int size = View.MeasureSpec.getSize(i3);
        if (View.MeasureSpec.getMode(i3) != 0) {
            int iM121327I2 = this.f136181q;
            if (iM121327I2 <= 0) {
                iM121327I2 = size - BaseDivViewExtensionsKt.m121327I(56, getResources().getDisplayMetrics());
            }
            this.f136179o = iM121327I2;
        }
        super.onMeasure(i3, i4);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            if (this.f136189y != 1) {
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
    protected void onOverScrolled(int i3, int i4, boolean z2, boolean z3) {
        super.onOverScrolled(i3, i4, z2, z3);
        this.f136186v.m123545a(z2);
    }

    @Override // android.view.View
    protected void onScrollChanged(int i3, int i4, int i5, int i6) {
        super.onScrollChanged(i3, i4, i5, i6);
        this.f136186v.m123546b();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    protected void onSizeChanged(int i3, int i4, int i5, int i6) {
        super.onSizeChanged(i3, i4, i5, i6);
        if (i5 == 0 || i5 == i3) {
            return;
        }
        m124015N();
    }

    /* JADX INFO: renamed from: r */
    public void m124046r(DivTypefaceProvider divTypefaceProvider) {
        this.f136176l = divTypefaceProvider;
    }

    public void setAnimationDuration(long j3) {
        this.f136174j = j3;
    }

    public void setAnimationType(AnimationType animationType) {
        this.f136169d.m124077r(animationType);
    }

    public void setFocusTracker(InputFocusTracker inputFocusTracker) {
        this.f136165G = inputFocusTracker;
    }

    public void setOnTabSelectedListener(OnTabSelectedListener onTabSelectedListener) {
        this.f136190z = onTabSelectedListener;
    }

    public void setSelectedTabIndicatorColor(@ColorInt int i3) {
        this.f136169d.m124083y(i3);
    }

    public void setTabBackgroundColor(@ColorInt int i3) {
        this.f136169d.m124079t(i3);
    }

    public void setTabIndicatorCornersRadii(@NonNull float[] fArr) {
        this.f136169d.m124080u(fArr);
    }

    public void setTabIndicatorHeight(int i3) {
        this.f136169d.m124081v(i3);
    }

    public void setTabItemSpacing(int i3) {
        this.f136169d.m124082w(i3);
    }

    public void setTabMode(int i3) {
        if (i3 != this.f136189y) {
            this.f136189y = i3;
            m124027q();
        }
    }

    public void setTabTextColors(@Nullable ColorStateList colorStateList) {
        if (this.f136177m != colorStateList) {
            this.f136177m = colorStateList;
            int size = this.f136167b.size();
            for (int i3 = 0; i3 < size; i3++) {
                TabView tabViewM124093g = ((Tab) this.f136167b.get(i3)).m124093g();
                if (tabViewM124093g != null) {
                    tabViewM124093g.setTextColorList(this.f136177m);
                }
            }
        }
    }

    public void setTabsEnabled(boolean z2) {
        for (int i3 = 0; i3 < this.f136167b.size(); i3++) {
            ((Tab) this.f136167b.get(i3)).f136226d.setEnabled(z2);
        }
    }

    public void setupWithViewPager(@Nullable ViewPager viewPager) {
        TabLayoutOnPageChangeListener tabLayoutOnPageChangeListener;
        ViewPager viewPager2 = this.f136160B;
        if (viewPager2 != null && (tabLayoutOnPageChangeListener = this.f136163E) != null) {
            viewPager2.mo41293K(tabLayoutOnPageChangeListener);
        }
        if (viewPager == null) {
            this.f136160B = null;
            setOnTabSelectedListener(null);
            m124013K(null, true);
            return;
        }
        PagerAdapter adapter = viewPager.getAdapter();
        if (adapter == null) {
            throw new IllegalArgumentException("ViewPager does not have a PagerAdapter set");
        }
        this.f136160B = viewPager;
        if (this.f136163E == null) {
            this.f136163E = new TabLayoutOnPageChangeListener(this);
        }
        this.f136163E.m124098a();
        viewPager.mo41303c(this.f136163E);
        setOnTabSelectedListener(new ViewPagerOnTabSelectedListener(viewPager));
        m124013K(adapter, true);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    /* JADX INFO: renamed from: x */
    protected TabView mo124047x(Context context) {
        return new TabView(context);
    }

    /* JADX INFO: renamed from: y */
    public Tab m124048y(int i3) {
        return (Tab) this.f136167b.get(i3);
    }
}
