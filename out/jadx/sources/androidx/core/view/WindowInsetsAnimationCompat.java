package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.R;
import androidx.core.graphics.Insets;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public final class WindowInsetsAnimationCompat {

    /* JADX INFO: renamed from: a */
    private Impl f36020a;

    /* JADX INFO: loaded from: classes11.dex */
    public static final class BoundsCompat {

        /* JADX INFO: renamed from: a */
        private final Insets f36021a;

        /* JADX INFO: renamed from: b */
        private final Insets f36022b;

        private BoundsCompat(WindowInsetsAnimation.Bounds bounds) {
            this.f36021a = Impl30.m28176g(bounds);
            this.f36022b = Impl30.m28175f(bounds);
        }

        public BoundsCompat(Insets insets, Insets insets2) {
            this.f36021a = insets;
            this.f36022b = insets2;
        }

        /* JADX INFO: renamed from: d */
        public static BoundsCompat m28153d(WindowInsetsAnimation.Bounds bounds) {
            return new BoundsCompat(bounds);
        }

        /* JADX INFO: renamed from: a */
        public Insets m28154a() {
            return this.f36021a;
        }

        /* JADX INFO: renamed from: b */
        public Insets m28155b() {
            return this.f36022b;
        }

        /* JADX INFO: renamed from: c */
        public WindowInsetsAnimation.Bounds m28156c() {
            return Impl30.m28174e(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f36021a + " upper=" + this.f36022b + "}";
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static abstract class Callback {

        /* JADX INFO: renamed from: b */
        WindowInsets f36023b;

        /* JADX INFO: renamed from: c */
        private final int f36024c;

        /* JADX INFO: loaded from: classes4.dex */
        @Retention(RetentionPolicy.SOURCE)
        @RestrictTo
        public @interface DispatchMode {
        }

        public Callback(int i3) {
            this.f36024c = i3;
        }

        /* JADX INFO: renamed from: b */
        public final int m28157b() {
            return this.f36024c;
        }

        /* JADX INFO: renamed from: c */
        public void mo5297c(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        }

        /* JADX INFO: renamed from: d */
        public void mo5298d(WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
        }

        /* JADX INFO: renamed from: e */
        public abstract WindowInsetsCompat mo5299e(WindowInsetsCompat windowInsetsCompat, List list);

        /* JADX INFO: renamed from: f */
        public BoundsCompat mo5300f(WindowInsetsAnimationCompat windowInsetsAnimationCompat, BoundsCompat boundsCompat) {
            return boundsCompat;
        }
    }

    private static class Impl {

        /* JADX INFO: renamed from: a */
        private final int f36025a;

        /* JADX INFO: renamed from: b */
        private float f36026b;

        /* JADX INFO: renamed from: c */
        private final Interpolator f36027c;

        /* JADX INFO: renamed from: d */
        private final long f36028d;

        Impl(int i3, Interpolator interpolator, long j3) {
            this.f36025a = i3;
            this.f36027c = interpolator;
            this.f36028d = j3;
        }

        /* JADX INFO: renamed from: a */
        public long mo28158a() {
            return this.f36028d;
        }

        /* JADX INFO: renamed from: b */
        public float mo28159b() {
            Interpolator interpolator = this.f36027c;
            return interpolator != null ? interpolator.getInterpolation(this.f36026b) : this.f36026b;
        }

        /* JADX INFO: renamed from: c */
        public int mo28160c() {
            return this.f36025a;
        }

        /* JADX INFO: renamed from: d */
        public void mo28161d(float f3) {
            this.f36026b = f3;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    private static class Impl21 extends Impl {

        /* JADX INFO: renamed from: e */
        private static final Interpolator f36029e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* JADX INFO: renamed from: f */
        private static final Interpolator f36030f = new FastOutLinearInInterpolator();

        /* JADX INFO: renamed from: g */
        private static final Interpolator f36031g = new DecelerateInterpolator();

        /* JADX INFO: loaded from: classes2.dex */
        @RequiresApi
        private static class Impl21OnApplyWindowInsetsListener implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a */
            final Callback f36032a;

            /* JADX INFO: renamed from: b */
            private WindowInsetsCompat f36033b;

            Impl21OnApplyWindowInsetsListener(View view, Callback callback) {
                this.f36032a = callback;
                WindowInsetsCompat windowInsetsCompatM27884M = ViewCompat.m27884M(view);
                this.f36033b = windowInsetsCompatM27884M != null ? new WindowInsetsCompat.Builder(windowInsetsCompatM27884M).m28209a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(final View view, WindowInsets windowInsets) {
                final int iM28162e;
                if (!view.isLaidOut()) {
                    this.f36033b = WindowInsetsCompat.m28184z(windowInsets, view);
                    return Impl21.m28170m(view, windowInsets);
                }
                final WindowInsetsCompat windowInsetsCompatM28184z = WindowInsetsCompat.m28184z(windowInsets, view);
                if (this.f36033b == null) {
                    this.f36033b = ViewCompat.m27884M(view);
                }
                if (this.f36033b == null) {
                    this.f36033b = windowInsetsCompatM28184z;
                    return Impl21.m28170m(view, windowInsets);
                }
                Callback callbackM28171n = Impl21.m28171n(view);
                if ((callbackM28171n == null || !Objects.equals(callbackM28171n.f36023b, windowInsets)) && (iM28162e = Impl21.m28162e(windowInsetsCompatM28184z, this.f36033b)) != 0) {
                    final WindowInsetsCompat windowInsetsCompat = this.f36033b;
                    final WindowInsetsAnimationCompat windowInsetsAnimationCompat = new WindowInsetsAnimationCompat(iM28162e, Impl21.m28164g(iM28162e, windowInsetsCompatM28184z, windowInsetsCompat), 160L);
                    windowInsetsAnimationCompat.m28152e(0.0f);
                    final ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(windowInsetsAnimationCompat.m28149a());
                    final BoundsCompat boundsCompatM28163f = Impl21.m28163f(windowInsetsCompatM28184z, windowInsetsCompat, iM28162e);
                    Impl21.m28167j(view, windowInsetsAnimationCompat, windowInsets, false);
                    duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            windowInsetsAnimationCompat.m28152e(valueAnimator.getAnimatedFraction());
                            Impl21.m28168k(view, Impl21.m28172o(windowInsetsCompatM28184z, windowInsetsCompat, windowInsetsAnimationCompat.m28150b(), iM28162e), Collections.singletonList(windowInsetsAnimationCompat));
                        }
                    });
                    duration.addListener(new AnimatorListenerAdapter() { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.2
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            windowInsetsAnimationCompat.m28152e(1.0f);
                            Impl21.m28166i(view, windowInsetsAnimationCompat);
                        }
                    });
                    OneShotPreDrawListener.m27830a(view, new Runnable() { // from class: androidx.core.view.WindowInsetsAnimationCompat.Impl21.Impl21OnApplyWindowInsetsListener.3
                        @Override // java.lang.Runnable
                        public void run() {
                            Impl21.m28169l(view, windowInsetsAnimationCompat, boundsCompatM28163f);
                            duration.start();
                        }
                    });
                    this.f36033b = windowInsetsCompatM28184z;
                    return Impl21.m28170m(view, windowInsets);
                }
                return Impl21.m28170m(view, windowInsets);
            }
        }

        Impl21(int i3, Interpolator interpolator, long j3) {
            super(i3, interpolator, j3);
        }

        /* JADX INFO: renamed from: e */
        static int m28162e(WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2) {
            int i3 = 0;
            for (int i4 = 1; i4 <= 256; i4 <<= 1) {
                if (!windowInsetsCompat.m28190f(i4).equals(windowInsetsCompat2.m28190f(i4))) {
                    i3 |= i4;
                }
            }
            return i3;
        }

        /* JADX INFO: renamed from: f */
        static BoundsCompat m28163f(WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2, int i3) {
            Insets insetsM28190f = windowInsetsCompat.m28190f(i3);
            Insets insetsM28190f2 = windowInsetsCompat2.m28190f(i3);
            return new BoundsCompat(Insets.m27091b(Math.min(insetsM28190f.f35484a, insetsM28190f2.f35484a), Math.min(insetsM28190f.f35485b, insetsM28190f2.f35485b), Math.min(insetsM28190f.f35486c, insetsM28190f2.f35486c), Math.min(insetsM28190f.f35487d, insetsM28190f2.f35487d)), Insets.m27091b(Math.max(insetsM28190f.f35484a, insetsM28190f2.f35484a), Math.max(insetsM28190f.f35485b, insetsM28190f2.f35485b), Math.max(insetsM28190f.f35486c, insetsM28190f2.f35486c), Math.max(insetsM28190f.f35487d, insetsM28190f2.f35487d)));
        }

        /* JADX INFO: renamed from: g */
        static Interpolator m28164g(int i3, WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2) {
            if ((i3 & 8) != 0) {
                return windowInsetsCompat.m28190f(WindowInsetsCompat.Type.m28251c()).f35487d > windowInsetsCompat2.m28190f(WindowInsetsCompat.Type.m28251c()).f35487d ? f36029e : f36030f;
            }
            return f36031g;
        }

        /* JADX INFO: renamed from: h */
        private static View.OnApplyWindowInsetsListener m28165h(View view, Callback callback) {
            return new Impl21OnApplyWindowInsetsListener(view, callback);
        }

        /* JADX INFO: renamed from: i */
        static void m28166i(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat) {
            Callback callbackM28171n = m28171n(view);
            if (callbackM28171n != null) {
                callbackM28171n.mo5297c(windowInsetsAnimationCompat);
                if (callbackM28171n.m28157b() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                    m28166i(viewGroup.getChildAt(i3), windowInsetsAnimationCompat);
                }
            }
        }

        /* JADX INFO: renamed from: j */
        static void m28167j(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsets windowInsets, boolean z2) {
            Callback callbackM28171n = m28171n(view);
            if (callbackM28171n != null) {
                callbackM28171n.f36023b = windowInsets;
                if (!z2) {
                    callbackM28171n.mo5298d(windowInsetsAnimationCompat);
                    z2 = callbackM28171n.m28157b() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                    m28167j(viewGroup.getChildAt(i3), windowInsetsAnimationCompat, windowInsets, z2);
                }
            }
        }

        /* JADX INFO: renamed from: k */
        static void m28168k(View view, WindowInsetsCompat windowInsetsCompat, List list) {
            Callback callbackM28171n = m28171n(view);
            if (callbackM28171n != null) {
                windowInsetsCompat = callbackM28171n.mo5299e(windowInsetsCompat, list);
                if (callbackM28171n.m28157b() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                    m28168k(viewGroup.getChildAt(i3), windowInsetsCompat, list);
                }
            }
        }

        /* JADX INFO: renamed from: l */
        static void m28169l(View view, WindowInsetsAnimationCompat windowInsetsAnimationCompat, BoundsCompat boundsCompat) {
            Callback callbackM28171n = m28171n(view);
            if (callbackM28171n != null) {
                callbackM28171n.mo5300f(windowInsetsAnimationCompat, boundsCompat);
                if (callbackM28171n.m28157b() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                    m28169l(viewGroup.getChildAt(i3), windowInsetsAnimationCompat, boundsCompat);
                }
            }
        }

        /* JADX INFO: renamed from: m */
        static WindowInsets m28170m(View view, WindowInsets windowInsets) {
            return view.getTag(R.id.f34995Z) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        /* JADX INFO: renamed from: n */
        static Callback m28171n(View view) {
            Object tag = view.getTag(R.id.f35009g0);
            if (tag instanceof Impl21OnApplyWindowInsetsListener) {
                return ((Impl21OnApplyWindowInsetsListener) tag).f36032a;
            }
            return null;
        }

        /* JADX INFO: renamed from: o */
        static WindowInsetsCompat m28172o(WindowInsetsCompat windowInsetsCompat, WindowInsetsCompat windowInsetsCompat2, float f3, int i3) {
            WindowInsetsCompat.Builder builder = new WindowInsetsCompat.Builder(windowInsetsCompat);
            for (int i4 = 1; i4 <= 256; i4 <<= 1) {
                if ((i3 & i4) == 0) {
                    builder.m28210b(i4, windowInsetsCompat.m28190f(i4));
                } else {
                    Insets insetsM28190f = windowInsetsCompat.m28190f(i4);
                    Insets insetsM28190f2 = windowInsetsCompat2.m28190f(i4);
                    float f4 = 1.0f - f3;
                    builder.m28210b(i4, WindowInsetsCompat.m28182p(insetsM28190f, (int) (((double) ((insetsM28190f.f35484a - insetsM28190f2.f35484a) * f4)) + 0.5d), (int) (((double) ((insetsM28190f.f35485b - insetsM28190f2.f35485b) * f4)) + 0.5d), (int) (((double) ((insetsM28190f.f35486c - insetsM28190f2.f35486c) * f4)) + 0.5d), (int) (((double) ((insetsM28190f.f35487d - insetsM28190f2.f35487d) * f4)) + 0.5d)));
                }
            }
            return builder.m28209a();
        }

        /* JADX INFO: renamed from: p */
        static void m28173p(View view, Callback callback) {
            Object tag = view.getTag(R.id.f34995Z);
            if (callback == null) {
                view.setTag(R.id.f35009g0, null);
                if (tag == null) {
                    view.setOnApplyWindowInsetsListener(null);
                    return;
                }
                return;
            }
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListenerM28165h = m28165h(view, callback);
            view.setTag(R.id.f35009g0, onApplyWindowInsetsListenerM28165h);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListenerM28165h);
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    private static class Impl30 extends Impl {

        /* JADX INFO: renamed from: e */
        private final WindowInsetsAnimation f36048e;

        /* JADX INFO: loaded from: classes14.dex */
        @RequiresApi
        private static class ProxyCallback extends WindowInsetsAnimation.Callback {

            /* JADX INFO: renamed from: a */
            private final Callback f36049a;

            /* JADX INFO: renamed from: b */
            private List f36050b;

            /* JADX INFO: renamed from: c */
            private ArrayList f36051c;

            /* JADX INFO: renamed from: d */
            private final HashMap f36052d;

            ProxyCallback(Callback callback) {
                super(callback.m28157b());
                this.f36052d = new HashMap();
                this.f36049a = callback;
            }

            /* JADX INFO: renamed from: a */
            private WindowInsetsAnimationCompat m28178a(WindowInsetsAnimation windowInsetsAnimation) {
                WindowInsetsAnimationCompat windowInsetsAnimationCompat = (WindowInsetsAnimationCompat) this.f36052d.get(windowInsetsAnimation);
                if (windowInsetsAnimationCompat != null) {
                    return windowInsetsAnimationCompat;
                }
                WindowInsetsAnimationCompat windowInsetsAnimationCompatM28148f = WindowInsetsAnimationCompat.m28148f(windowInsetsAnimation);
                this.f36052d.put(windowInsetsAnimation, windowInsetsAnimationCompatM28148f);
                return windowInsetsAnimationCompatM28148f;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f36049a.mo5297c(m28178a(windowInsetsAnimation));
                this.f36052d.remove(windowInsetsAnimation);
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f36049a.mo5298d(m28178a(windowInsetsAnimation));
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public WindowInsets onProgress(WindowInsets windowInsets, List list) {
                ArrayList arrayList = this.f36051c;
                if (arrayList == null) {
                    ArrayList arrayList2 = new ArrayList(list.size());
                    this.f36051c = arrayList2;
                    this.f36050b = Collections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation windowInsetsAnimationM28587a = AbstractC2123m0.m28587a(list.get(size));
                    WindowInsetsAnimationCompat windowInsetsAnimationCompatM28178a = m28178a(windowInsetsAnimationM28587a);
                    windowInsetsAnimationCompatM28178a.m28152e(windowInsetsAnimationM28587a.getFraction());
                    this.f36051c.add(windowInsetsAnimationCompatM28178a);
                }
                return this.f36049a.mo5299e(WindowInsetsCompat.m28183y(windowInsets), this.f36050b).m28207x();
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f36049a.mo5300f(m28178a(windowInsetsAnimation), BoundsCompat.m28153d(bounds)).m28156c();
            }
        }

        Impl30(int i3, Interpolator interpolator, long j3) {
            this(AbstractC2114j0.m28580a(i3, interpolator, j3));
        }

        Impl30(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f36048e = windowInsetsAnimation;
        }

        /* JADX INFO: renamed from: e */
        public static WindowInsetsAnimation.Bounds m28174e(BoundsCompat boundsCompat) {
            AbstractC2120l0.m28584a();
            return AbstractC2117k0.m28582a(boundsCompat.m28154a().m27094e(), boundsCompat.m28155b().m27094e());
        }

        /* JADX INFO: renamed from: f */
        public static Insets m28175f(WindowInsetsAnimation.Bounds bounds) {
            return Insets.m27093d(bounds.getUpperBound());
        }

        /* JADX INFO: renamed from: g */
        public static Insets m28176g(WindowInsetsAnimation.Bounds bounds) {
            return Insets.m27093d(bounds.getLowerBound());
        }

        /* JADX INFO: renamed from: h */
        public static void m28177h(View view, Callback callback) {
            view.setWindowInsetsAnimationCallback(callback != null ? new ProxyCallback(callback) : null);
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        /* JADX INFO: renamed from: a */
        public long mo28158a() {
            return this.f36048e.getDurationMillis();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        /* JADX INFO: renamed from: b */
        public float mo28159b() {
            return this.f36048e.getInterpolatedFraction();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        /* JADX INFO: renamed from: c */
        public int mo28160c() {
            return this.f36048e.getTypeMask();
        }

        @Override // androidx.core.view.WindowInsetsAnimationCompat.Impl
        /* JADX INFO: renamed from: d */
        public void mo28161d(float f3) {
            this.f36048e.setFraction(f3);
        }
    }

    public WindowInsetsAnimationCompat(int i3, Interpolator interpolator, long j3) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f36020a = new Impl30(i3, interpolator, j3);
        } else {
            this.f36020a = new Impl21(i3, interpolator, j3);
        }
    }

    private WindowInsetsAnimationCompat(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f36020a = new Impl30(windowInsetsAnimation);
        }
    }

    /* JADX INFO: renamed from: d */
    static void m28147d(View view, Callback callback) {
        if (Build.VERSION.SDK_INT >= 30) {
            Impl30.m28177h(view, callback);
        } else {
            Impl21.m28173p(view, callback);
        }
    }

    /* JADX INFO: renamed from: f */
    static WindowInsetsAnimationCompat m28148f(WindowInsetsAnimation windowInsetsAnimation) {
        return new WindowInsetsAnimationCompat(windowInsetsAnimation);
    }

    /* JADX INFO: renamed from: a */
    public long m28149a() {
        return this.f36020a.mo28158a();
    }

    /* JADX INFO: renamed from: b */
    public float m28150b() {
        return this.f36020a.mo28159b();
    }

    /* JADX INFO: renamed from: c */
    public int m28151c() {
        return this.f36020a.mo28160c();
    }

    /* JADX INFO: renamed from: e */
    public void m28152e(float f3) {
        this.f36020a.mo28161d(f3);
    }
}
