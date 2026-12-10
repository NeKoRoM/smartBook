package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AutoScrollHelper implements View.OnTouchListener {

    /* JADX INFO: renamed from: t */
    private static final int f36189t = ViewConfiguration.getTapTimeout();

    /* JADX INFO: renamed from: d */
    final View f36192d;

    /* JADX INFO: renamed from: f */
    private Runnable f36193f;

    /* JADX INFO: renamed from: i */
    private int f36196i;

    /* JADX INFO: renamed from: j */
    private int f36197j;

    /* JADX INFO: renamed from: n */
    private boolean f36201n;

    /* JADX INFO: renamed from: o */
    boolean f36202o;

    /* JADX INFO: renamed from: p */
    boolean f36203p;

    /* JADX INFO: renamed from: q */
    boolean f36204q;

    /* JADX INFO: renamed from: r */
    private boolean f36205r;

    /* JADX INFO: renamed from: s */
    private boolean f36206s;

    /* JADX INFO: renamed from: b */
    final ClampedScroller f36190b = new ClampedScroller();

    /* JADX INFO: renamed from: c */
    private final Interpolator f36191c = new AccelerateInterpolator();

    /* JADX INFO: renamed from: g */
    private float[] f36194g = {0.0f, 0.0f};

    /* JADX INFO: renamed from: h */
    private float[] f36195h = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: renamed from: k */
    private float[] f36198k = {0.0f, 0.0f};

    /* JADX INFO: renamed from: l */
    private float[] f36199l = {0.0f, 0.0f};

    /* JADX INFO: renamed from: m */
    private float[] f36200m = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: loaded from: classes2.dex */
    private static class ClampedScroller {

        /* JADX INFO: renamed from: a */
        private int f36207a;

        /* JADX INFO: renamed from: b */
        private int f36208b;

        /* JADX INFO: renamed from: c */
        private float f36209c;

        /* JADX INFO: renamed from: d */
        private float f36210d;

        /* JADX INFO: renamed from: j */
        private float f36216j;

        /* JADX INFO: renamed from: k */
        private int f36217k;

        /* JADX INFO: renamed from: e */
        private long f36211e = Long.MIN_VALUE;

        /* JADX INFO: renamed from: i */
        private long f36215i = -1;

        /* JADX INFO: renamed from: f */
        private long f36212f = 0;

        /* JADX INFO: renamed from: g */
        private int f36213g = 0;

        /* JADX INFO: renamed from: h */
        private int f36214h = 0;

        ClampedScroller() {
        }

        /* JADX INFO: renamed from: e */
        private float m28635e(long j3) {
            long j4 = this.f36211e;
            if (j3 < j4) {
                return 0.0f;
            }
            long j5 = this.f36215i;
            if (j5 < 0 || j3 < j5) {
                return AutoScrollHelper.m28614e((j3 - j4) / this.f36207a, 0.0f, 1.0f) * 0.5f;
            }
            float f3 = this.f36216j;
            return (1.0f - f3) + (f3 * AutoScrollHelper.m28614e((j3 - j5) / this.f36217k, 0.0f, 1.0f));
        }

        /* JADX INFO: renamed from: g */
        private float m28636g(float f3) {
            return ((-4.0f) * f3 * f3) + (f3 * 4.0f);
        }

        /* JADX INFO: renamed from: a */
        public void m28637a() {
            if (this.f36212f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float fM28636g = m28636g(m28635e(jCurrentAnimationTimeMillis));
            long j3 = jCurrentAnimationTimeMillis - this.f36212f;
            this.f36212f = jCurrentAnimationTimeMillis;
            float f3 = j3 * fM28636g;
            this.f36213g = (int) (this.f36209c * f3);
            this.f36214h = (int) (f3 * this.f36210d);
        }

        /* JADX INFO: renamed from: b */
        public int m28638b() {
            return this.f36213g;
        }

        /* JADX INFO: renamed from: c */
        public int m28639c() {
            return this.f36214h;
        }

        /* JADX INFO: renamed from: d */
        public int m28640d() {
            float f3 = this.f36209c;
            return (int) (f3 / Math.abs(f3));
        }

        /* JADX INFO: renamed from: f */
        public int m28641f() {
            float f3 = this.f36210d;
            return (int) (f3 / Math.abs(f3));
        }

        /* JADX INFO: renamed from: h */
        public boolean m28642h() {
            return this.f36215i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f36215i + ((long) this.f36217k);
        }

        /* JADX INFO: renamed from: i */
        public void m28643i() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f36217k = AutoScrollHelper.m28615f((int) (jCurrentAnimationTimeMillis - this.f36211e), 0, this.f36208b);
            this.f36216j = m28635e(jCurrentAnimationTimeMillis);
            this.f36215i = jCurrentAnimationTimeMillis;
        }

        /* JADX INFO: renamed from: j */
        public void m28644j(int i3) {
            this.f36208b = i3;
        }

        /* JADX INFO: renamed from: k */
        public void m28645k(int i3) {
            this.f36207a = i3;
        }

        /* JADX INFO: renamed from: l */
        public void m28646l(float f3, float f4) {
            this.f36209c = f3;
            this.f36210d = f4;
        }

        /* JADX INFO: renamed from: m */
        public void m28647m() {
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f36211e = jCurrentAnimationTimeMillis;
            this.f36215i = -1L;
            this.f36212f = jCurrentAnimationTimeMillis;
            this.f36216j = 0.5f;
            this.f36213g = 0;
            this.f36214h = 0;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private class ScrollAnimationRunnable implements Runnable {
        ScrollAnimationRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AutoScrollHelper autoScrollHelper = AutoScrollHelper.this;
            if (autoScrollHelper.f36204q) {
                if (autoScrollHelper.f36202o) {
                    autoScrollHelper.f36202o = false;
                    autoScrollHelper.f36190b.m28647m();
                }
                ClampedScroller clampedScroller = AutoScrollHelper.this.f36190b;
                if (clampedScroller.m28642h() || !AutoScrollHelper.this.m28634u()) {
                    AutoScrollHelper.this.f36204q = false;
                    return;
                }
                AutoScrollHelper autoScrollHelper2 = AutoScrollHelper.this;
                if (autoScrollHelper2.f36203p) {
                    autoScrollHelper2.f36203p = false;
                    autoScrollHelper2.m28622c();
                }
                clampedScroller.m28637a();
                AutoScrollHelper.this.mo28623j(clampedScroller.m28638b(), clampedScroller.m28639c());
                ViewCompat.m27940n0(AutoScrollHelper.this.f36192d, this);
            }
        }
    }

    public AutoScrollHelper(View view) {
        this.f36192d = view;
        float f3 = Resources.getSystem().getDisplayMetrics().density;
        float f4 = (int) ((1575.0f * f3) + 0.5f);
        m28628o(f4, f4);
        float f5 = (int) ((f3 * 315.0f) + 0.5f);
        m28629p(f5, f5);
        m28625l(1);
        m28627n(Float.MAX_VALUE, Float.MAX_VALUE);
        m28632s(0.2f, 0.2f);
        m28633t(1.0f, 1.0f);
        m28624k(f36189t);
        m28631r(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
        m28630q(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
    }

    /* JADX INFO: renamed from: d */
    private float m28613d(int i3, float f3, float f4, float f5) {
        float fM28617h = m28617h(this.f36194g[i3], f4, this.f36195h[i3], f3);
        if (fM28617h == 0.0f) {
            return 0.0f;
        }
        float f6 = this.f36198k[i3];
        float f7 = this.f36199l[i3];
        float f8 = this.f36200m[i3];
        float f9 = f6 * f5;
        return fM28617h > 0.0f ? m28614e(fM28617h * f9, f7, f8) : -m28614e((-fM28617h) * f9, f7, f8);
    }

    /* JADX INFO: renamed from: e */
    static float m28614e(float f3, float f4, float f5) {
        if (f3 > f5) {
            return f5;
        }
        return f3 < f4 ? f4 : f3;
    }

    /* JADX INFO: renamed from: f */
    static int m28615f(int i3, int i4, int i5) {
        if (i3 > i5) {
            return i5;
        }
        return i3 < i4 ? i4 : i3;
    }

    /* JADX INFO: renamed from: g */
    private float m28616g(float f3, float f4) {
        if (f4 == 0.0f) {
            return 0.0f;
        }
        int i3 = this.f36196i;
        if (i3 == 0 || i3 == 1) {
            if (f3 < f4) {
                if (f3 >= 0.0f) {
                    return 1.0f - (f3 / f4);
                }
                if (this.f36204q && i3 == 1) {
                    return 1.0f;
                }
            }
        } else if (i3 == 2 && f3 < 0.0f) {
            return f3 / (-f4);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: h */
    private float m28617h(float f3, float f4, float f5, float f6) {
        float interpolation;
        float fM28614e = m28614e(f3 * f4, 0.0f, f5);
        float fM28616g = m28616g(f4 - f6, fM28614e) - m28616g(f6, fM28614e);
        if (fM28616g < 0.0f) {
            interpolation = -this.f36191c.getInterpolation(-fM28616g);
        } else {
            if (fM28616g <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f36191c.getInterpolation(fM28616g);
        }
        return m28614e(interpolation, -1.0f, 1.0f);
    }

    /* JADX INFO: renamed from: i */
    private void m28618i() {
        if (this.f36202o) {
            this.f36204q = false;
        } else {
            this.f36190b.m28643i();
        }
    }

    /* JADX INFO: renamed from: v */
    private void m28619v() {
        int i3;
        if (this.f36193f == null) {
            this.f36193f = new ScrollAnimationRunnable();
        }
        this.f36204q = true;
        this.f36202o = true;
        if (this.f36201n || (i3 = this.f36197j) <= 0) {
            this.f36193f.run();
        } else {
            ViewCompat.m27942o0(this.f36192d, this.f36193f, i3);
        }
        this.f36201n = true;
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo28620a(int i3);

    /* JADX INFO: renamed from: b */
    public abstract boolean mo28621b(int i3);

    /* JADX INFO: renamed from: c */
    void m28622c() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f36192d.onTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
    }

    /* JADX INFO: renamed from: j */
    public abstract void mo28623j(int i3, int i4);

    /* JADX INFO: renamed from: k */
    public AutoScrollHelper m28624k(int i3) {
        this.f36197j = i3;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public AutoScrollHelper m28625l(int i3) {
        this.f36196i = i3;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public AutoScrollHelper m28626m(boolean z2) {
        if (this.f36205r && !z2) {
            m28618i();
        }
        this.f36205r = z2;
        return this;
    }

    /* JADX INFO: renamed from: n */
    public AutoScrollHelper m28627n(float f3, float f4) {
        float[] fArr = this.f36195h;
        fArr[0] = f3;
        fArr[1] = f4;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public AutoScrollHelper m28628o(float f3, float f4) {
        float[] fArr = this.f36200m;
        fArr[0] = f3 / 1000.0f;
        fArr[1] = f4 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f36205r) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                m28618i();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                    m28618i();
                }
            }
            return this.f36206s && this.f36204q;
        }
        this.f36203p = true;
        this.f36201n = false;
        this.f36190b.m28646l(m28613d(0, motionEvent.getX(), view.getWidth(), this.f36192d.getWidth()), m28613d(1, motionEvent.getY(), view.getHeight(), this.f36192d.getHeight()));
        if (!this.f36204q && m28634u()) {
            m28619v();
        }
        if (this.f36206s) {
            return false;
        }
    }

    /* JADX INFO: renamed from: p */
    public AutoScrollHelper m28629p(float f3, float f4) {
        float[] fArr = this.f36199l;
        fArr[0] = f3 / 1000.0f;
        fArr[1] = f4 / 1000.0f;
        return this;
    }

    /* JADX INFO: renamed from: q */
    public AutoScrollHelper m28630q(int i3) {
        this.f36190b.m28644j(i3);
        return this;
    }

    /* JADX INFO: renamed from: r */
    public AutoScrollHelper m28631r(int i3) {
        this.f36190b.m28645k(i3);
        return this;
    }

    /* JADX INFO: renamed from: s */
    public AutoScrollHelper m28632s(float f3, float f4) {
        float[] fArr = this.f36194g;
        fArr[0] = f3;
        fArr[1] = f4;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public AutoScrollHelper m28633t(float f3, float f4) {
        float[] fArr = this.f36198k;
        fArr[0] = f3 / 1000.0f;
        fArr[1] = f4 / 1000.0f;
        return this;
    }

    /* JADX INFO: renamed from: u */
    boolean m28634u() {
        ClampedScroller clampedScroller = this.f36190b;
        int iM28641f = clampedScroller.m28641f();
        int iM28640d = clampedScroller.m28640d();
        return (iM28641f != 0 && mo28621b(iM28641f)) || (iM28640d != 0 && mo28620a(iM28640d));
    }
}
