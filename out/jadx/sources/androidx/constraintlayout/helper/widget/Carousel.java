package androidx.constraintlayout.helper.widget;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.MotionScene;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes14.dex */
public class Carousel extends MotionHelper {

    /* JADX INFO: renamed from: A */
    private float f33303A;

    /* JADX INFO: renamed from: B */
    private int f33304B;

    /* JADX INFO: renamed from: C */
    private int f33305C;

    /* JADX INFO: renamed from: D */
    private int f33306D;

    /* JADX INFO: renamed from: E */
    private float f33307E;

    /* JADX INFO: renamed from: F */
    private int f33308F;

    /* JADX INFO: renamed from: G */
    private int f33309G;

    /* JADX INFO: renamed from: H */
    int f33310H;

    /* JADX INFO: renamed from: I */
    Runnable f33311I;

    /* JADX INFO: renamed from: p */
    private Adapter f33312p;

    /* JADX INFO: renamed from: q */
    private final ArrayList f33313q;

    /* JADX INFO: renamed from: r */
    private int f33314r;

    /* JADX INFO: renamed from: s */
    private int f33315s;

    /* JADX INFO: renamed from: t */
    private MotionLayout f33316t;

    /* JADX INFO: renamed from: u */
    private int f33317u;

    /* JADX INFO: renamed from: v */
    private boolean f33318v;

    /* JADX INFO: renamed from: w */
    private int f33319w;

    /* JADX INFO: renamed from: x */
    private int f33320x;

    /* JADX INFO: renamed from: y */
    private int f33321y;

    /* JADX INFO: renamed from: z */
    private int f33322z;

    /* JADX INFO: renamed from: androidx.constraintlayout.helper.widget.Carousel$1 */
    class RunnableC19131 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Carousel f33323b;

        @Override // java.lang.Runnable
        public void run() {
            this.f33323b.f33316t.setProgress(0.0f);
            this.f33323b.m25552Q();
            this.f33323b.f33312p.m25558b(this.f33323b.f33315s);
            float velocity = this.f33323b.f33316t.getVelocity();
            if (this.f33323b.f33306D != 2 || velocity <= this.f33323b.f33307E || this.f33323b.f33315s >= this.f33323b.f33312p.m25557a() - 1) {
                return;
            }
            final float f3 = velocity * this.f33323b.f33303A;
            if (this.f33323b.f33315s != 0 || this.f33323b.f33314r <= this.f33323b.f33315s) {
                if (this.f33323b.f33315s != this.f33323b.f33312p.m25557a() - 1 || this.f33323b.f33314r >= this.f33323b.f33315s) {
                    this.f33323b.f33316t.post(new Runnable() { // from class: androidx.constraintlayout.helper.widget.Carousel.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            RunnableC19131.this.f33323b.f33316t.m25858k0(5, 1.0f, f3);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public interface Adapter {
        /* JADX INFO: renamed from: a */
        int m25557a();

        /* JADX INFO: renamed from: b */
        void m25558b(int i3);

        /* JADX INFO: renamed from: c */
        void m25559c(View view, int i3);
    }

    /* JADX INFO: renamed from: O */
    private boolean m25550O(int i3, boolean z2) {
        MotionLayout motionLayout;
        MotionScene.Transition transitionM25850Y;
        if (i3 == -1 || (motionLayout = this.f33316t) == null || (transitionM25850Y = motionLayout.m25850Y(i3)) == null || z2 == transitionM25850Y.m26004C()) {
            return false;
        }
        transitionM25850Y.m26007F(z2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public /* synthetic */ void m25551P() {
        this.f33316t.setTransitionDuration(this.f33309G);
        if (this.f33308F < this.f33315s) {
            this.f33316t.m25863p0(this.f33321y, this.f33309G);
        } else {
            this.f33316t.m25863p0(this.f33322z, this.f33309G);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public void m25552Q() {
        Adapter adapter = this.f33312p;
        if (adapter == null || this.f33316t == null || adapter.m25557a() == 0) {
            return;
        }
        int size = this.f33313q.size();
        for (int i3 = 0; i3 < size; i3++) {
            View view = (View) this.f33313q.get(i3);
            int iM25557a = (this.f33315s + i3) - this.f33304B;
            if (this.f33318v) {
                if (iM25557a < 0) {
                    int i4 = this.f33305C;
                    if (i4 != 4) {
                        m25554S(view, i4);
                    } else {
                        m25554S(view, 0);
                    }
                    if (iM25557a % this.f33312p.m25557a() == 0) {
                        this.f33312p.m25559c(view, 0);
                    } else {
                        Adapter adapter2 = this.f33312p;
                        adapter2.m25559c(view, adapter2.m25557a() + (iM25557a % this.f33312p.m25557a()));
                    }
                } else if (iM25557a >= this.f33312p.m25557a()) {
                    if (iM25557a == this.f33312p.m25557a()) {
                        iM25557a = 0;
                    } else if (iM25557a > this.f33312p.m25557a()) {
                        iM25557a %= this.f33312p.m25557a();
                    }
                    int i5 = this.f33305C;
                    if (i5 != 4) {
                        m25554S(view, i5);
                    } else {
                        m25554S(view, 0);
                    }
                    this.f33312p.m25559c(view, iM25557a);
                } else {
                    m25554S(view, 0);
                    this.f33312p.m25559c(view, iM25557a);
                }
            } else if (iM25557a < 0) {
                m25554S(view, this.f33305C);
            } else if (iM25557a >= this.f33312p.m25557a()) {
                m25554S(view, this.f33305C);
            } else {
                m25554S(view, 0);
                this.f33312p.m25559c(view, iM25557a);
            }
        }
        int i6 = this.f33308F;
        if (i6 != -1 && i6 != this.f33315s) {
            this.f33316t.post(new Runnable() { // from class: androidx.constraintlayout.helper.widget.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f33366b.m25551P();
                }
            });
        } else if (i6 == this.f33315s) {
            this.f33308F = -1;
        }
        if (this.f33319w == -1 || this.f33320x == -1) {
            Log.w("Carousel", "No backward or forward transitions defined for Carousel!");
            return;
        }
        if (this.f33318v) {
            return;
        }
        int iM25557a2 = this.f33312p.m25557a();
        if (this.f33315s == 0) {
            m25550O(this.f33319w, false);
        } else {
            m25550O(this.f33319w, true);
            this.f33316t.setTransition(this.f33319w);
        }
        if (this.f33315s == iM25557a2 - 1) {
            m25550O(this.f33320x, false);
        } else {
            m25550O(this.f33320x, true);
            this.f33316t.setTransition(this.f33320x);
        }
    }

    /* JADX INFO: renamed from: R */
    private boolean m25553R(int i3, View view, int i4) {
        ConstraintSet.Constraint constraintM26184z;
        ConstraintSet constraintSetM25848W = this.f33316t.m25848W(i3);
        if (constraintSetM25848W == null || (constraintM26184z = constraintSetM25848W.m26184z(view.getId())) == null) {
            return false;
        }
        constraintM26184z.f34104c.f34209c = 1;
        view.setVisibility(i4);
        return true;
    }

    /* JADX INFO: renamed from: S */
    private boolean m25554S(View view, int i3) {
        MotionLayout motionLayout = this.f33316t;
        if (motionLayout == null) {
            return false;
        }
        boolean zM25553R = false;
        for (int i4 : motionLayout.getConstraintSetIds()) {
            zM25553R |= m25553R(i4, view, i3);
        }
        return zM25553R;
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
    /* JADX INFO: renamed from: a */
    public void mo25555a(MotionLayout motionLayout, int i3, int i4, float f3) {
        this.f33310H = i3;
    }

    @Override // androidx.constraintlayout.motion.widget.MotionHelper, androidx.constraintlayout.motion.widget.MotionLayout.TransitionListener
    /* JADX INFO: renamed from: b */
    public void mo25556b(MotionLayout motionLayout, int i3) {
        int i4 = this.f33315s;
        this.f33314r = i4;
        if (i3 == this.f33322z) {
            this.f33315s = i4 + 1;
        } else if (i3 == this.f33321y) {
            this.f33315s = i4 - 1;
        }
        if (this.f33318v) {
            if (this.f33315s >= this.f33312p.m25557a()) {
                this.f33315s = 0;
            }
            if (this.f33315s < 0) {
                this.f33315s = this.f33312p.m25557a() - 1;
            }
        } else {
            if (this.f33315s >= this.f33312p.m25557a()) {
                this.f33315s = this.f33312p.m25557a() - 1;
            }
            if (this.f33315s < 0) {
                this.f33315s = 0;
            }
        }
        if (this.f33314r != this.f33315s) {
            this.f33316t.post(this.f33311I);
        }
    }

    public int getCount() {
        Adapter adapter = this.f33312p;
        if (adapter != null) {
            return adapter.m25557a();
        }
        return 0;
    }

    public int getCurrentIndex() {
        return this.f33315s;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getParent() instanceof MotionLayout) {
            MotionLayout motionLayout = (MotionLayout) getParent();
            for (int i3 = 0; i3 < this.f33982c; i3++) {
                int i4 = this.f33981b[i3];
                View viewById = motionLayout.getViewById(i4);
                if (this.f33317u == i4) {
                    this.f33304B = i3;
                }
                this.f33313q.add(viewById);
            }
            this.f33316t = motionLayout;
            if (this.f33306D == 2) {
                MotionScene.Transition transitionM25850Y = motionLayout.m25850Y(this.f33320x);
                if (transitionM25850Y != null) {
                    transitionM25850Y.m26009H(5);
                }
                MotionScene.Transition transitionM25850Y2 = this.f33316t.m25850Y(this.f33319w);
                if (transitionM25850Y2 != null) {
                    transitionM25850Y2.m26009H(5);
                }
            }
            m25552Q();
        }
    }

    public void setAdapter(Adapter adapter) {
        this.f33312p = adapter;
    }
}
