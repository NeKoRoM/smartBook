package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: loaded from: classes9.dex */
@VisibleForTesting
class FastScroller extends RecyclerView.ItemDecoration implements RecyclerView.OnItemTouchListener {

    /* JADX INFO: renamed from: D */
    private static final int[] f46581D = {R.attr.state_pressed};

    /* JADX INFO: renamed from: E */
    private static final int[] f46582E = new int[0];

    /* JADX INFO: renamed from: A */
    int f46583A;

    /* JADX INFO: renamed from: B */
    private final Runnable f46584B;

    /* JADX INFO: renamed from: C */
    private final RecyclerView.OnScrollListener f46585C;

    /* JADX INFO: renamed from: a */
    private final int f46586a;

    /* JADX INFO: renamed from: b */
    private final int f46587b;

    /* JADX INFO: renamed from: c */
    final StateListDrawable f46588c;

    /* JADX INFO: renamed from: d */
    final Drawable f46589d;

    /* JADX INFO: renamed from: e */
    private final int f46590e;

    /* JADX INFO: renamed from: f */
    private final int f46591f;

    /* JADX INFO: renamed from: g */
    private final StateListDrawable f46592g;

    /* JADX INFO: renamed from: h */
    private final Drawable f46593h;

    /* JADX INFO: renamed from: i */
    private final int f46594i;

    /* JADX INFO: renamed from: j */
    private final int f46595j;

    /* JADX INFO: renamed from: k */
    int f46596k;

    /* JADX INFO: renamed from: l */
    int f46597l;

    /* JADX INFO: renamed from: m */
    float f46598m;

    /* JADX INFO: renamed from: n */
    int f46599n;

    /* JADX INFO: renamed from: o */
    int f46600o;

    /* JADX INFO: renamed from: p */
    float f46601p;

    /* JADX INFO: renamed from: s */
    private RecyclerView f46604s;

    /* JADX INFO: renamed from: z */
    final ValueAnimator f46611z;

    /* JADX INFO: renamed from: q */
    private int f46602q = 0;

    /* JADX INFO: renamed from: r */
    private int f46603r = 0;

    /* JADX INFO: renamed from: t */
    private boolean f46605t = false;

    /* JADX INFO: renamed from: u */
    private boolean f46606u = false;

    /* JADX INFO: renamed from: v */
    private int f46607v = 0;

    /* JADX INFO: renamed from: w */
    private int f46608w = 0;

    /* JADX INFO: renamed from: x */
    private final int[] f46609x = new int[2];

    /* JADX INFO: renamed from: y */
    private final int[] f46610y = new int[2];

    /* JADX INFO: loaded from: classes12.dex */
    private class AnimatorListener extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        private boolean f46614a = false;

        AnimatorListener() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f46614a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f46614a) {
                this.f46614a = false;
                return;
            }
            if (((Float) FastScroller.this.f46611z.getAnimatedValue()).floatValue() == 0.0f) {
                FastScroller fastScroller = FastScroller.this;
                fastScroller.f46583A = 0;
                fastScroller.m39782p(0);
            } else {
                FastScroller fastScroller2 = FastScroller.this;
                fastScroller2.f46583A = 2;
                fastScroller2.m39781m();
            }
        }
    }

    private class AnimatorUpdater implements ValueAnimator.AnimatorUpdateListener {
        AnimatorUpdater() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            FastScroller.this.f46588c.setAlpha(iFloatValue);
            FastScroller.this.f46589d.setAlpha(iFloatValue);
            FastScroller.this.m39781m();
        }
    }

    FastScroller(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i3, int i4, int i5) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f46611z = valueAnimatorOfFloat;
        this.f46583A = 0;
        this.f46584B = new Runnable() { // from class: androidx.recyclerview.widget.FastScroller.1
            @Override // java.lang.Runnable
            public void run() {
                FastScroller.this.m39778h(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
            }
        };
        this.f46585C = new RecyclerView.OnScrollListener() { // from class: androidx.recyclerview.widget.FastScroller.2
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int i6, int i7) {
                FastScroller.this.m39784s(recyclerView2.computeHorizontalScrollOffset(), recyclerView2.computeVerticalScrollOffset());
            }
        };
        this.f46588c = stateListDrawable;
        this.f46589d = drawable;
        this.f46592g = stateListDrawable2;
        this.f46593h = drawable2;
        this.f46590e = Math.max(i3, stateListDrawable.getIntrinsicWidth());
        this.f46591f = Math.max(i3, drawable.getIntrinsicWidth());
        this.f46594i = Math.max(i3, stateListDrawable2.getIntrinsicWidth());
        this.f46595j = Math.max(i3, drawable2.getIntrinsicWidth());
        this.f46586a = i4;
        this.f46587b = i5;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new AnimatorListener());
        valueAnimatorOfFloat.addUpdateListener(new AnimatorUpdater());
        m39777a(recyclerView);
    }

    /* JADX INFO: renamed from: b */
    private void m39765b() {
        this.f46604s.removeCallbacks(this.f46584B);
    }

    /* JADX INFO: renamed from: c */
    private void m39766c() {
        this.f46604s.removeItemDecoration(this);
        this.f46604s.removeOnItemTouchListener(this);
        this.f46604s.removeOnScrollListener(this.f46585C);
        m39765b();
    }

    /* JADX INFO: renamed from: d */
    private void m39767d(Canvas canvas) {
        int i3 = this.f46603r;
        int i4 = this.f46594i;
        int i5 = i3 - i4;
        int i6 = this.f46600o;
        int i7 = this.f46599n;
        int i8 = i6 - (i7 / 2);
        this.f46592g.setBounds(0, 0, i7, i4);
        this.f46593h.setBounds(0, 0, this.f46602q, this.f46595j);
        canvas.translate(0.0f, i5);
        this.f46593h.draw(canvas);
        canvas.translate(i8, 0.0f);
        this.f46592g.draw(canvas);
        canvas.translate(-i8, -i5);
    }

    /* JADX INFO: renamed from: e */
    private void m39768e(Canvas canvas) {
        int i3 = this.f46602q;
        int i4 = this.f46590e;
        int i5 = i3 - i4;
        int i6 = this.f46597l;
        int i7 = this.f46596k;
        int i8 = i6 - (i7 / 2);
        this.f46588c.setBounds(0, 0, i4, i7);
        this.f46589d.setBounds(0, 0, this.f46591f, this.f46603r);
        if (!m39772j()) {
            canvas.translate(i5, 0.0f);
            this.f46589d.draw(canvas);
            canvas.translate(0.0f, i8);
            this.f46588c.draw(canvas);
            canvas.translate(-i5, -i8);
            return;
        }
        this.f46589d.draw(canvas);
        canvas.translate(this.f46590e, i8);
        canvas.scale(-1.0f, 1.0f);
        this.f46588c.draw(canvas);
        canvas.scale(-1.0f, 1.0f);
        canvas.translate(-this.f46590e, -i8);
    }

    /* JADX INFO: renamed from: f */
    private int[] m39769f() {
        int[] iArr = this.f46610y;
        int i3 = this.f46587b;
        iArr[0] = i3;
        iArr[1] = this.f46602q - i3;
        return iArr;
    }

    /* JADX INFO: renamed from: g */
    private int[] m39770g() {
        int[] iArr = this.f46609x;
        int i3 = this.f46587b;
        iArr[0] = i3;
        iArr[1] = this.f46603r - i3;
        return iArr;
    }

    /* JADX INFO: renamed from: i */
    private void m39771i(float f3) {
        int[] iArrM39769f = m39769f();
        float fMax = Math.max(iArrM39769f[0], Math.min(iArrM39769f[1], f3));
        if (Math.abs(this.f46600o - fMax) < 2.0f) {
            return;
        }
        int iM39774o = m39774o(this.f46601p, fMax, iArrM39769f, this.f46604s.computeHorizontalScrollRange(), this.f46604s.computeHorizontalScrollOffset(), this.f46602q);
        if (iM39774o != 0) {
            this.f46604s.scrollBy(iM39774o, 0);
        }
        this.f46601p = fMax;
    }

    /* JADX INFO: renamed from: j */
    private boolean m39772j() {
        return ViewCompat.m27870F(this.f46604s) == 1;
    }

    /* JADX INFO: renamed from: n */
    private void m39773n(int i3) {
        m39765b();
        this.f46604s.postDelayed(this.f46584B, i3);
    }

    /* JADX INFO: renamed from: o */
    private int m39774o(float f3, float f4, int[] iArr, int i3, int i4, int i5) {
        int i6 = iArr[1] - iArr[0];
        if (i6 == 0) {
            return 0;
        }
        int i7 = i3 - i5;
        int i8 = (int) (((f4 - f3) / i6) * i7);
        int i9 = i4 + i8;
        if (i9 >= i7 || i9 < 0) {
            return 0;
        }
        return i8;
    }

    /* JADX INFO: renamed from: q */
    private void m39775q() {
        this.f46604s.addItemDecoration(this);
        this.f46604s.addOnItemTouchListener(this);
        this.f46604s.addOnScrollListener(this.f46585C);
    }

    /* JADX INFO: renamed from: t */
    private void m39776t(float f3) {
        int[] iArrM39770g = m39770g();
        float fMax = Math.max(iArrM39770g[0], Math.min(iArrM39770g[1], f3));
        if (Math.abs(this.f46597l - fMax) < 2.0f) {
            return;
        }
        int iM39774o = m39774o(this.f46598m, fMax, iArrM39770g, this.f46604s.computeVerticalScrollRange(), this.f46604s.computeVerticalScrollOffset(), this.f46603r);
        if (iM39774o != 0) {
            this.f46604s.scrollBy(0, iM39774o);
        }
        this.f46598m = fMax;
    }

    /* JADX INFO: renamed from: a */
    public void m39777a(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f46604s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m39766c();
        }
        this.f46604s = recyclerView;
        if (recyclerView != null) {
            m39775q();
        }
    }

    /* JADX INFO: renamed from: h */
    void m39778h(int i3) {
        int i4 = this.f46583A;
        if (i4 == 1) {
            this.f46611z.cancel();
        } else if (i4 != 2) {
            return;
        }
        this.f46583A = 3;
        ValueAnimator valueAnimator = this.f46611z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f46611z.setDuration(i3);
        this.f46611z.start();
    }

    /* JADX INFO: renamed from: k */
    boolean m39779k(float f3, float f4) {
        if (f4 >= this.f46603r - this.f46594i) {
            int i3 = this.f46600o;
            int i4 = this.f46599n;
            if (f3 >= i3 - (i4 / 2) && f3 <= i3 + (i4 / 2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    boolean m39780l(float f3, float f4) {
        if (!m39772j() ? f3 >= this.f46602q - this.f46590e : f3 <= this.f46590e) {
            int i3 = this.f46597l;
            int i4 = this.f46596k;
            if (f4 >= i3 - (i4 / 2) && f4 <= i3 + (i4 / 2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    void m39781m() {
        this.f46604s.invalidate();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        if (this.f46602q != this.f46604s.getWidth() || this.f46603r != this.f46604s.getHeight()) {
            this.f46602q = this.f46604s.getWidth();
            this.f46603r = this.f46604s.getHeight();
            m39782p(0);
        } else if (this.f46583A != 0) {
            if (this.f46605t) {
                m39768e(canvas);
            }
            if (this.f46606u) {
                m39767d(canvas);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i3 = this.f46607v;
        if (i3 == 1) {
            boolean zM39780l = m39780l(motionEvent.getX(), motionEvent.getY());
            boolean zM39779k = m39779k(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!zM39780l && !zM39779k) {
                return false;
            }
            if (zM39779k) {
                this.f46608w = 1;
                this.f46601p = (int) motionEvent.getX();
            } else if (zM39780l) {
                this.f46608w = 2;
                this.f46598m = (int) motionEvent.getY();
            }
            m39782p(2);
        } else if (i3 != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z2) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f46607v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zM39780l = m39780l(motionEvent.getX(), motionEvent.getY());
            boolean zM39779k = m39779k(motionEvent.getX(), motionEvent.getY());
            if (zM39780l || zM39779k) {
                if (zM39779k) {
                    this.f46608w = 1;
                    this.f46601p = (int) motionEvent.getX();
                } else if (zM39780l) {
                    this.f46608w = 2;
                    this.f46598m = (int) motionEvent.getY();
                }
                m39782p(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f46607v == 2) {
            this.f46598m = 0.0f;
            this.f46601p = 0.0f;
            m39782p(1);
            this.f46608w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f46607v == 2) {
            m39783r();
            if (this.f46608w == 1) {
                m39771i(motionEvent.getX());
            }
            if (this.f46608w == 2) {
                m39776t(motionEvent.getY());
            }
        }
    }

    /* JADX INFO: renamed from: p */
    void m39782p(int i3) {
        if (i3 == 2 && this.f46607v != 2) {
            this.f46588c.setState(f46581D);
            m39765b();
        }
        if (i3 == 0) {
            m39781m();
        } else {
            m39783r();
        }
        if (this.f46607v == 2 && i3 != 2) {
            this.f46588c.setState(f46582E);
            m39773n(1200);
        } else if (i3 == 1) {
            m39773n(1500);
        }
        this.f46607v = i3;
    }

    /* JADX INFO: renamed from: r */
    public void m39783r() {
        int i3 = this.f46583A;
        if (i3 != 0) {
            if (i3 != 3) {
                return;
            } else {
                this.f46611z.cancel();
            }
        }
        this.f46583A = 1;
        ValueAnimator valueAnimator = this.f46611z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f46611z.setDuration(500L);
        this.f46611z.setStartDelay(0L);
        this.f46611z.start();
    }

    /* JADX INFO: renamed from: s */
    void m39784s(int i3, int i4) {
        int iComputeVerticalScrollRange = this.f46604s.computeVerticalScrollRange();
        int i5 = this.f46603r;
        this.f46605t = iComputeVerticalScrollRange - i5 > 0 && i5 >= this.f46586a;
        int iComputeHorizontalScrollRange = this.f46604s.computeHorizontalScrollRange();
        int i6 = this.f46602q;
        boolean z2 = iComputeHorizontalScrollRange - i6 > 0 && i6 >= this.f46586a;
        this.f46606u = z2;
        boolean z3 = this.f46605t;
        if (!z3 && !z2) {
            if (this.f46607v != 0) {
                m39782p(0);
                return;
            }
            return;
        }
        if (z3) {
            float f3 = i5;
            this.f46597l = (int) ((f3 * (i4 + (f3 / 2.0f))) / iComputeVerticalScrollRange);
            this.f46596k = Math.min(i5, (i5 * i5) / iComputeVerticalScrollRange);
        }
        if (this.f46606u) {
            float f4 = i6;
            this.f46600o = (int) ((f4 * (i3 + (f4 / 2.0f))) / iComputeHorizontalScrollRange);
            this.f46599n = Math.min(i6, (i6 * i6) / iComputeHorizontalScrollRange);
        }
        int i7 = this.f46607v;
        if (i7 == 0 || i7 == 1) {
            m39782p(1);
        }
    }
}
