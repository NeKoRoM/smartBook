package lecho.lib.hellocharts.animation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.view.Chart;

/* JADX INFO: loaded from: classes13.dex */
@SuppressLint({"NewApi"})
public class ChartViewportAnimatorV14 implements ChartViewportAnimator, Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    private final Chart f183080a;

    /* JADX INFO: renamed from: b */
    private ValueAnimator f183081b;

    /* JADX INFO: renamed from: c */
    private Viewport f183082c = new Viewport();

    /* JADX INFO: renamed from: d */
    private Viewport f183083d = new Viewport();

    /* JADX INFO: renamed from: e */
    private Viewport f183084e = new Viewport();

    /* JADX INFO: renamed from: f */
    private ChartAnimationListener f183085f = new DummyChartAnimationListener();

    public ChartViewportAnimatorV14(Chart chart) {
        this.f183080a = chart;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f183081b = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addListener(this);
        this.f183081b.addUpdateListener(this);
        this.f183081b.setDuration(300L);
    }

    @Override // lecho.lib.hellocharts.animation.ChartViewportAnimator
    /* JADX INFO: renamed from: a */
    public void mo160784a(ChartAnimationListener chartAnimationListener) {
        if (chartAnimationListener == null) {
            this.f183085f = new DummyChartAnimationListener();
        } else {
            this.f183085f = chartAnimationListener;
        }
    }

    @Override // lecho.lib.hellocharts.animation.ChartViewportAnimator
    /* JADX INFO: renamed from: b */
    public void mo160785b() {
        this.f183081b.cancel();
    }

    @Override // lecho.lib.hellocharts.animation.ChartViewportAnimator
    /* JADX INFO: renamed from: c */
    public void mo160786c(Viewport viewport, Viewport viewport2) {
        this.f183082c.m161037g(viewport);
        this.f183083d.m161037g(viewport2);
        this.f183081b.setDuration(300L);
        this.f183081b.start();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f183080a.setCurrentViewport(this.f183083d);
        this.f183085f.mo160781b();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f183085f.mo160780a();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        Viewport viewport = this.f183083d;
        float f3 = viewport.f183303b;
        Viewport viewport2 = this.f183082c;
        float f4 = viewport2.f183303b;
        float f5 = viewport.f183304c;
        float f6 = viewport2.f183304c;
        float f7 = viewport.f183305d;
        float f8 = viewport2.f183305d;
        float f9 = viewport.f183306f;
        float f10 = viewport2.f183306f;
        this.f183084e.m161036f(f4 + ((f3 - f4) * animatedFraction), f6 + ((f5 - f6) * animatedFraction), f8 + ((f7 - f8) * animatedFraction), f10 + ((f9 - f10) * animatedFraction));
        this.f183080a.setCurrentViewport(this.f183084e);
    }
}
