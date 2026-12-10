package lecho.lib.hellocharts.animation;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import lecho.lib.hellocharts.view.PieChartView;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"NewApi"})
public class PieChartRotationAnimatorV14 implements PieChartRotationAnimator, Animator.AnimatorListener, ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    private final PieChartView f183098a;

    /* JADX INFO: renamed from: b */
    private ValueAnimator f183099b;

    /* JADX INFO: renamed from: c */
    private float f183100c;

    /* JADX INFO: renamed from: d */
    private float f183101d;

    /* JADX INFO: renamed from: e */
    private ChartAnimationListener f183102e;

    @Override // lecho.lib.hellocharts.animation.PieChartRotationAnimator
    /* JADX INFO: renamed from: a */
    public void mo160793a(float f3, float f4) {
        this.f183100c = ((f3 % 360.0f) + 360.0f) % 360.0f;
        this.f183101d = ((f4 % 360.0f) + 360.0f) % 360.0f;
        this.f183099b.start();
    }

    @Override // lecho.lib.hellocharts.animation.PieChartRotationAnimator
    /* JADX INFO: renamed from: b */
    public void mo160794b() {
        this.f183099b.cancel();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f183098a.m161153f((int) this.f183101d, false);
        this.f183102e.mo160781b();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.f183102e.mo160780a();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        float f3 = this.f183100c;
        this.f183098a.m161153f((int) ((((f3 + ((this.f183101d - f3) * animatedFraction)) % 360.0f) + 360.0f) % 360.0f), false);
    }
}
