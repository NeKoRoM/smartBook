package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes14.dex */
abstract class HeaderBehavior<V extends View> extends ViewOffsetBehavior<V> {

    /* JADX INFO: renamed from: f */
    private Runnable f82254f;

    /* JADX INFO: renamed from: g */
    OverScroller f82255g;

    /* JADX INFO: renamed from: h */
    private boolean f82256h;

    /* JADX INFO: renamed from: i */
    private int f82257i;

    /* JADX INFO: renamed from: j */
    private int f82258j;

    /* JADX INFO: renamed from: k */
    private int f82259k;

    /* JADX INFO: renamed from: l */
    private VelocityTracker f82260l;

    /* JADX INFO: loaded from: classes3.dex */
    private class FlingRunnable implements Runnable {

        /* JADX INFO: renamed from: b */
        private final CoordinatorLayout f82261b;

        /* JADX INFO: renamed from: c */
        private final View f82262c;

        FlingRunnable(CoordinatorLayout coordinatorLayout, View view) {
            this.f82261b = coordinatorLayout;
            this.f82262c = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f82262c == null || (overScroller = HeaderBehavior.this.f82255g) == null) {
                return;
            }
            if (!overScroller.computeScrollOffset()) {
                HeaderBehavior.this.mo74799T(this.f82261b, this.f82262c);
                return;
            }
            HeaderBehavior headerBehavior = HeaderBehavior.this;
            headerBehavior.m74866V(this.f82261b, this.f82262c, headerBehavior.f82255g.getCurrY());
            ViewCompat.m27940n0(this.f82262c, this);
        }
    }

    public HeaderBehavior() {
        this.f82257i = -1;
        this.f82259k = -1;
    }

    public HeaderBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f82257i = -1;
        this.f82259k = -1;
    }

    /* JADX INFO: renamed from: O */
    private void m74863O() {
        if (this.f82260l == null) {
            this.f82260l = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:33:0x008c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:37:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: J */
    public boolean mo26275J(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z2;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker3 = this.f82260l;
            if (velocityTracker3 != null) {
                velocityTracker3.addMovement(motionEvent);
                this.f82260l.computeCurrentVelocity(1000);
                m74864P(coordinatorLayout, view, -mo74797R(view), 0, this.f82260l.getYVelocity(this.f82257i));
                z2 = true;
            }
            this.f82256h = false;
            this.f82257i = -1;
            velocityTracker = this.f82260l;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f82260l = null;
            }
            velocityTracker2 = this.f82260l;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (this.f82256h) {
                return true;
            }
        }
        if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f82257i);
            if (iFindPointerIndex == -1) {
                return false;
            }
            int y2 = (int) motionEvent.getY(iFindPointerIndex);
            int i3 = this.f82258j - y2;
            this.f82258j = y2;
            m74865U(coordinatorLayout, view, i3, mo74796Q(view), 0);
        } else if (actionMasked != 3) {
            if (actionMasked == 6) {
                int i4 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                this.f82257i = motionEvent.getPointerId(i4);
                this.f82258j = (int) (motionEvent.getY(i4) + 0.5f);
            }
        }
        z2 = false;
        velocityTracker2 = this.f82260l;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        return !this.f82256h || z2;
        z2 = false;
        this.f82256h = false;
        this.f82257i = -1;
        velocityTracker = this.f82260l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f82260l = null;
        }
        velocityTracker2 = this.f82260l;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f82256h) {
            return true;
        }
    }

    /* JADX INFO: renamed from: N */
    boolean mo74795N(View view) {
        return false;
    }

    /* JADX INFO: renamed from: P */
    final boolean m74864P(CoordinatorLayout coordinatorLayout, View view, int i3, int i4, float f3) {
        Runnable runnable = this.f82254f;
        if (runnable != null) {
            view.removeCallbacks(runnable);
            this.f82254f = null;
        }
        if (this.f82255g == null) {
            this.f82255g = new OverScroller(view.getContext());
        }
        this.f82255g.fling(0, mo74820K(), 0, Math.round(f3), 0, 0, i3, i4);
        if (!this.f82255g.computeScrollOffset()) {
            mo74799T(coordinatorLayout, view);
            return false;
        }
        FlingRunnable flingRunnable = new FlingRunnable(coordinatorLayout, view);
        this.f82254f = flingRunnable;
        ViewCompat.m27940n0(view, flingRunnable);
        return true;
    }

    /* JADX INFO: renamed from: Q */
    int mo74796Q(View view) {
        return -view.getHeight();
    }

    /* JADX INFO: renamed from: R */
    int mo74797R(View view) {
        return view.getHeight();
    }

    /* JADX INFO: renamed from: S */
    int mo74798S() {
        return mo74820K();
    }

    /* JADX INFO: renamed from: T */
    void mo74799T(CoordinatorLayout coordinatorLayout, View view) {
    }

    /* JADX INFO: renamed from: U */
    final int m74865U(CoordinatorLayout coordinatorLayout, View view, int i3, int i4, int i5) {
        return mo74800W(coordinatorLayout, view, mo74798S() - i3, i4, i5);
    }

    /* JADX INFO: renamed from: V */
    int m74866V(CoordinatorLayout coordinatorLayout, View view, int i3) {
        return mo74800W(coordinatorLayout, view, i3, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: W */
    int mo74800W(CoordinatorLayout coordinatorLayout, View view, int i3, int i4, int i5) {
        int iM27402b;
        int iMo74820K = mo74820K();
        if (i4 == 0 || iMo74820K < i4 || iMo74820K > i5 || iMo74820K == (iM27402b = MathUtils.m27402b(i3, i4, i5))) {
            return 0;
        }
        mo74821M(iM27402b);
        return iMo74820K - iM27402b;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: q */
    public boolean mo26286q(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f82259k < 0) {
            this.f82259k = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f82256h) {
            int i3 = this.f82257i;
            if (i3 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i3)) == -1) {
                return false;
            }
            int y2 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y2 - this.f82258j) > this.f82259k) {
                this.f82258j = y2;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f82257i = -1;
            int x2 = (int) motionEvent.getX();
            int y3 = (int) motionEvent.getY();
            boolean z2 = mo74795N(view) && coordinatorLayout.m26247F(view, x2, y3);
            this.f82256h = z2;
            if (z2) {
                this.f82258j = y3;
                this.f82257i = motionEvent.getPointerId(0);
                m74863O();
                OverScroller overScroller = this.f82255g;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f82255g.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f82260l;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }
}
