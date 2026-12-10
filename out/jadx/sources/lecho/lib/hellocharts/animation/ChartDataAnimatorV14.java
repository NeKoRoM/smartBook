package lecho.lib.hellocharts.animation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import lecho.lib.hellocharts.view.Chart;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"NewApi"})
public class ChartDataAnimatorV14 implements ChartDataAnimator, Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    private final Chart f183068a;

    /* JADX INFO: renamed from: b */
    private ValueAnimator f183069b;

    /* JADX INFO: renamed from: c */
    private ChartAnimationListener f183070c = new DummyChartAnimationListener();

    public ChartDataAnimatorV14(Chart chart) {
        this.f183068a = chart;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f183069b = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addListener(this);
        this.f183069b.addUpdateListener(this);
    }

    @Override // lecho.lib.hellocharts.animation.ChartDataAnimator
    /* JADX INFO: renamed from: a */
    public void mo160782a(ChartAnimationListener chartAnimationListener) {
        if (chartAnimationListener == null) {
            this.f183070c = new DummyChartAnimationListener();
        } else {
            this.f183070c = chartAnimationListener;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f183068a.mo161148a();
        this.f183070c.mo160781b();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f183070c.mo160780a();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f183068a.mo161149c(valueAnimator.getAnimatedFraction());
    }
}
