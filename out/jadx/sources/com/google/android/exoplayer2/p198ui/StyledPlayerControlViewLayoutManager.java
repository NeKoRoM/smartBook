package com.google.android.exoplayer2.p198ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
final class StyledPlayerControlViewLayoutManager {

    /* JADX INFO: renamed from: a */
    private final StyledPlayerControlView f79805a;

    /* JADX INFO: renamed from: b */
    private final View f79806b;

    /* JADX INFO: renamed from: c */
    private final ViewGroup f79807c;

    /* JADX INFO: renamed from: d */
    private final ViewGroup f79808d;

    /* JADX INFO: renamed from: e */
    private final ViewGroup f79809e;

    /* JADX INFO: renamed from: f */
    private final ViewGroup f79810f;

    /* JADX INFO: renamed from: g */
    private final View f79811g;

    /* JADX INFO: renamed from: h */
    private final AnimatorSet f79812h;

    /* JADX INFO: renamed from: i */
    private final AnimatorSet f79813i;

    /* JADX INFO: renamed from: j */
    private final AnimatorSet f79814j;

    /* JADX INFO: renamed from: k */
    private final AnimatorSet f79815k;

    /* JADX INFO: renamed from: l */
    private final Runnable f79816l;

    /* JADX INFO: renamed from: m */
    private final Runnable f79817m;

    /* JADX INFO: renamed from: n */
    private final Runnable f79818n;

    /* JADX INFO: renamed from: o */
    private final Runnable f79819o;

    /* JADX INFO: renamed from: p */
    private final Runnable f79820p;

    /* JADX INFO: renamed from: q */
    private final View.OnLayoutChangeListener f79821q;

    /* JADX INFO: renamed from: r */
    private final List f79822r;

    /* JADX INFO: renamed from: s */
    private int f79823s;

    /* JADX INFO: renamed from: t */
    private boolean f79824t;

    /* JADX INFO: renamed from: u */
    private boolean f79825u;

    /* JADX INFO: renamed from: v */
    private boolean f79826v;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager$1 */
    class C101681 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ StyledPlayerControlViewLayoutManager f79827a;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f79827a.f79806b != null) {
                this.f79827a.f79806b.setVisibility(4);
            }
            if (this.f79827a.f79807c != null) {
                this.f79827a.f79807c.setVisibility(4);
            }
            if (this.f79827a.f79808d != null) {
                this.f79827a.f79808d.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (!(this.f79827a.f79811g instanceof DefaultTimeBar) || this.f79827a.f79824t) {
                return;
            }
            ((DefaultTimeBar) this.f79827a.f79811g).m72881d(250L);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager$2 */
    /* JADX INFO: loaded from: classes14.dex */
    class C101692 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ StyledPlayerControlViewLayoutManager f79828a;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f79828a.f79806b != null) {
                this.f79828a.f79806b.setVisibility(0);
            }
            if (this.f79828a.f79807c != null) {
                this.f79828a.f79807c.setVisibility(0);
            }
            if (this.f79828a.f79808d != null) {
                this.f79828a.f79808d.setVisibility(this.f79828a.f79824t ? 0 : 4);
            }
            if (!(this.f79828a.f79811g instanceof DefaultTimeBar) || this.f79828a.f79824t) {
                return;
            }
            ((DefaultTimeBar) this.f79828a.f79811g).m72882l(250L);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager$3 */
    /* JADX INFO: loaded from: classes2.dex */
    class C101703 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ StyledPlayerControlView f79829a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ StyledPlayerControlViewLayoutManager f79830b;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f79830b.m73114z(1);
            if (this.f79830b.f79825u) {
                this.f79829a.post(this.f79830b.f79816l);
                this.f79830b.f79825u = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f79830b.m73114z(3);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager$4 */
    /* JADX INFO: loaded from: classes2.dex */
    class C101714 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ StyledPlayerControlView f79831a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ StyledPlayerControlViewLayoutManager f79832b;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f79832b.m73114z(2);
            if (this.f79832b.f79825u) {
                this.f79831a.post(this.f79832b.f79816l);
                this.f79832b.f79825u = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f79832b.m73114z(3);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager$5 */
    /* JADX INFO: loaded from: classes2.dex */
    class C101725 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ StyledPlayerControlView f79833a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ StyledPlayerControlViewLayoutManager f79834b;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f79834b.m73114z(2);
            if (this.f79834b.f79825u) {
                this.f79833a.post(this.f79834b.f79816l);
                this.f79834b.f79825u = false;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f79834b.m73114z(3);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager$6 */
    /* JADX INFO: loaded from: classes14.dex */
    class C101736 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ StyledPlayerControlViewLayoutManager f79835a;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f79835a.m73114z(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f79835a.m73114z(4);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager$7 */
    class C101747 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ StyledPlayerControlViewLayoutManager f79836a;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f79836a.m73114z(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f79836a.m73114z(4);
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager$8 */
    /* JADX INFO: loaded from: classes.dex */
    class C101758 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ StyledPlayerControlViewLayoutManager f79837a;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f79837a.f79809e != null) {
                this.f79837a.f79809e.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f79837a.f79810f != null) {
                this.f79837a.f79810f.setVisibility(0);
                this.f79837a.f79810f.setTranslationX(this.f79837a.f79810f.getWidth());
                this.f79837a.f79810f.scrollTo(this.f79837a.f79810f.getWidth(), 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.ui.StyledPlayerControlViewLayoutManager$9 */
    /* JADX INFO: loaded from: classes14.dex */
    class C101769 extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ StyledPlayerControlViewLayoutManager f79838a;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f79838a.f79810f != null) {
                this.f79838a.f79810f.setVisibility(4);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f79838a.f79809e != null) {
                this.f79838a.f79809e.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: A */
    private boolean m73097A(View view) {
        int id = view.getId();
        return id == R.id.f79653a || id == R.id.f79660h || id == R.id.f79659g || id == R.id.f79661i || id == R.id.f79662j || id == R.id.f79655c || id == R.id.f79656d;
    }

    /* JADX INFO: renamed from: C */
    private void m73098C() {
        if (!this.f79826v) {
            m73114z(0);
            m73123w();
            return;
        }
        int i3 = this.f79823s;
        if (i3 == 1) {
            this.f79814j.start();
        } else if (i3 == 2) {
            this.f79815k.start();
        } else if (i3 == 3) {
            this.f79825u = true;
        } else if (i3 == 4) {
            return;
        }
        m73123w();
    }

    /* JADX INFO: renamed from: n */
    private void m73110n() {
        this.f79813i.start();
    }

    /* JADX INFO: renamed from: o */
    private void m73111o() {
        m73114z(2);
    }

    /* JADX INFO: renamed from: p */
    private void m73112p() {
        this.f79812h.start();
    }

    /* JADX INFO: renamed from: u */
    private void m73113u(Runnable runnable, long j3) {
        if (j3 >= 0) {
            this.f79805a.postDelayed(runnable, j3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public void m73114z(int i3) {
        int i4 = this.f79823s;
        this.f79823s = i3;
        if (i3 == 2) {
            this.f79805a.setVisibility(8);
        } else if (i4 == 2) {
            this.f79805a.setVisibility(0);
        }
        if (i4 != i3) {
            this.f79805a.m73059Q();
        }
    }

    /* JADX INFO: renamed from: B */
    public void m73115B() {
        if (!this.f79805a.m73058P()) {
            this.f79805a.setVisibility(0);
            this.f79805a.m73063X();
            this.f79805a.m73061T();
        }
        m73098C();
    }

    /* JADX INFO: renamed from: l */
    public boolean m73116l(View view) {
        return view != null && this.f79822r.contains(view);
    }

    /* JADX INFO: renamed from: m */
    public void m73117m() {
        int i3 = this.f79823s;
        if (i3 == 3 || i3 == 2) {
            return;
        }
        m73122v();
        if (!this.f79826v) {
            m73111o();
        } else if (this.f79823s == 1) {
            m73112p();
        } else {
            m73110n();
        }
    }

    /* JADX INFO: renamed from: q */
    public boolean m73118q() {
        return this.f79823s == 0 && this.f79805a.m73058P();
    }

    /* JADX INFO: renamed from: r */
    public void m73119r() {
        this.f79805a.addOnLayoutChangeListener(this.f79821q);
    }

    /* JADX INFO: renamed from: s */
    public void m73120s() {
        this.f79805a.removeOnLayoutChangeListener(this.f79821q);
    }

    /* JADX INFO: renamed from: t */
    public void m73121t(boolean z2, int i3, int i4, int i5, int i6) {
        View view = this.f79806b;
        if (view != null) {
            view.layout(0, 0, i5 - i3, i6 - i4);
        }
    }

    /* JADX INFO: renamed from: v */
    public void m73122v() {
        this.f79805a.removeCallbacks(this.f79820p);
        this.f79805a.removeCallbacks(this.f79817m);
        this.f79805a.removeCallbacks(this.f79819o);
        this.f79805a.removeCallbacks(this.f79818n);
    }

    /* JADX INFO: renamed from: w */
    public void m73123w() {
        if (this.f79823s == 3) {
            return;
        }
        m73122v();
        int showTimeoutMs = this.f79805a.getShowTimeoutMs();
        if (showTimeoutMs > 0) {
            if (!this.f79826v) {
                m73113u(this.f79820p, showTimeoutMs);
            } else if (this.f79823s == 1) {
                m73113u(this.f79818n, 2000L);
            } else {
                m73113u(this.f79819o, showTimeoutMs);
            }
        }
    }

    /* JADX INFO: renamed from: x */
    public void m73124x(boolean z2) {
        this.f79826v = z2;
    }

    /* JADX INFO: renamed from: y */
    public void m73125y(View view, boolean z2) {
        if (view == null) {
            return;
        }
        if (!z2) {
            view.setVisibility(8);
            this.f79822r.remove(view);
            return;
        }
        if (this.f79824t && m73097A(view)) {
            view.setVisibility(4);
        } else {
            view.setVisibility(0);
        }
        this.f79822r.add(view);
    }
}
