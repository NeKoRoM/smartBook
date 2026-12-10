package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ViewPropertyAnimatorCompat {

    /* JADX INFO: renamed from: a */
    private final WeakReference f36016a;

    /* JADX INFO: loaded from: classes7.dex */
    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static ViewPropertyAnimator m28134a(ViewPropertyAnimator viewPropertyAnimator, float f3) {
            return viewPropertyAnimator.translationZ(f3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static ViewPropertyAnimator m28135b(ViewPropertyAnimator viewPropertyAnimator, float f3) {
            return viewPropertyAnimator.translationZBy(f3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static ViewPropertyAnimator m28136c(ViewPropertyAnimator viewPropertyAnimator, float f3) {
            return viewPropertyAnimator.z(f3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static ViewPropertyAnimator m28137d(ViewPropertyAnimator viewPropertyAnimator, float f3) {
            return viewPropertyAnimator.zBy(f3);
        }
    }

    ViewPropertyAnimatorCompat(View view) {
        this.f36016a = new WeakReference(view);
    }

    /* JADX INFO: renamed from: i */
    private void m28123i(final View view, final ViewPropertyAnimatorListener viewPropertyAnimatorListener) {
        if (viewPropertyAnimatorListener != null) {
            view.animate().setListener(new AnimatorListenerAdapter() { // from class: androidx.core.view.ViewPropertyAnimatorCompat.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                    viewPropertyAnimatorListener.mo1211a(view);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    viewPropertyAnimatorListener.mo724b(view);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    viewPropertyAnimatorListener.mo725c(view);
                }
            });
        } else {
            view.animate().setListener(null);
        }
    }

    /* JADX INFO: renamed from: b */
    public ViewPropertyAnimatorCompat m28124b(float f3) {
        View view = (View) this.f36016a.get();
        if (view != null) {
            view.animate().alpha(f3);
        }
        return this;
    }

    /* JADX INFO: renamed from: c */
    public void m28125c() {
        View view = (View) this.f36016a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    /* JADX INFO: renamed from: d */
    public long m28126d() {
        View view = (View) this.f36016a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: f */
    public ViewPropertyAnimatorCompat m28127f(long j3) {
        View view = (View) this.f36016a.get();
        if (view != null) {
            view.animate().setDuration(j3);
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public ViewPropertyAnimatorCompat m28128g(Interpolator interpolator) {
        View view = (View) this.f36016a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    /* JADX INFO: renamed from: h */
    public ViewPropertyAnimatorCompat m28129h(ViewPropertyAnimatorListener viewPropertyAnimatorListener) {
        View view = (View) this.f36016a.get();
        if (view != null) {
            m28123i(view, viewPropertyAnimatorListener);
        }
        return this;
    }

    /* JADX INFO: renamed from: j */
    public ViewPropertyAnimatorCompat m28130j(long j3) {
        View view = (View) this.f36016a.get();
        if (view != null) {
            view.animate().setStartDelay(j3);
        }
        return this;
    }

    /* JADX INFO: renamed from: k */
    public ViewPropertyAnimatorCompat m28131k(final ViewPropertyAnimatorUpdateListener viewPropertyAnimatorUpdateListener) {
        final View view = (View) this.f36016a.get();
        if (view != null) {
            view.animate().setUpdateListener(viewPropertyAnimatorUpdateListener != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.b0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    viewPropertyAnimatorUpdateListener.mo844a(view);
                }
            } : null);
        }
        return this;
    }

    /* JADX INFO: renamed from: l */
    public void m28132l() {
        View view = (View) this.f36016a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    /* JADX INFO: renamed from: m */
    public ViewPropertyAnimatorCompat m28133m(float f3) {
        View view = (View) this.f36016a.get();
        if (view != null) {
            view.animate().translationY(f3);
        }
        return this;
    }
}
