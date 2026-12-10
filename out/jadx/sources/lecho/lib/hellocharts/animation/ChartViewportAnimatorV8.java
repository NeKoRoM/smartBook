package lecho.lib.hellocharts.animation;

import android.os.Handler;
import android.os.SystemClock;
import android.view.animation.Interpolator;
import lecho.lib.hellocharts.model.Viewport;
import lecho.lib.hellocharts.view.Chart;

/* JADX INFO: loaded from: classes5.dex */
public class ChartViewportAnimatorV8 implements ChartViewportAnimator {

    /* JADX INFO: renamed from: a */
    final Chart f183086a;

    /* JADX INFO: renamed from: b */
    final Handler f183087b;

    /* JADX INFO: renamed from: c */
    final Interpolator f183088c;

    /* JADX INFO: renamed from: d */
    long f183089d;

    /* JADX INFO: renamed from: e */
    boolean f183090e;

    /* JADX INFO: renamed from: f */
    private Viewport f183091f;

    /* JADX INFO: renamed from: g */
    private Viewport f183092g;

    /* JADX INFO: renamed from: h */
    private Viewport f183093h;

    /* JADX INFO: renamed from: i */
    private long f183094i;

    /* JADX INFO: renamed from: j */
    private ChartAnimationListener f183095j;

    /* JADX INFO: renamed from: k */
    private final Runnable f183096k;

    /* JADX INFO: renamed from: lecho.lib.hellocharts.animation.ChartViewportAnimatorV8$1 */
    /* JADX INFO: loaded from: classes14.dex */
    class RunnableC253041 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ChartViewportAnimatorV8 f183097b;

        @Override // java.lang.Runnable
        public void run() {
            long jUptimeMillis = SystemClock.uptimeMillis();
            ChartViewportAnimatorV8 chartViewportAnimatorV8 = this.f183097b;
            long j3 = jUptimeMillis - chartViewportAnimatorV8.f183089d;
            if (j3 > chartViewportAnimatorV8.f183094i) {
                ChartViewportAnimatorV8 chartViewportAnimatorV9 = this.f183097b;
                chartViewportAnimatorV9.f183090e = false;
                chartViewportAnimatorV9.f183087b.removeCallbacks(chartViewportAnimatorV9.f183096k);
                ChartViewportAnimatorV8 chartViewportAnimatorV10 = this.f183097b;
                chartViewportAnimatorV10.f183086a.setCurrentViewport(chartViewportAnimatorV10.f183092g);
                this.f183097b.f183095j.mo160781b();
                return;
            }
            ChartViewportAnimatorV8 chartViewportAnimatorV11 = this.f183097b;
            float fMin = Math.min(chartViewportAnimatorV11.f183088c.getInterpolation(j3 / chartViewportAnimatorV11.f183094i), 1.0f);
            this.f183097b.f183093h.m161036f(this.f183097b.f183091f.f183303b + ((this.f183097b.f183092g.f183303b - this.f183097b.f183091f.f183303b) * fMin), this.f183097b.f183091f.f183304c + ((this.f183097b.f183092g.f183304c - this.f183097b.f183091f.f183304c) * fMin), this.f183097b.f183091f.f183305d + ((this.f183097b.f183092g.f183305d - this.f183097b.f183091f.f183305d) * fMin), this.f183097b.f183091f.f183306f + ((this.f183097b.f183092g.f183306f - this.f183097b.f183091f.f183306f) * fMin));
            ChartViewportAnimatorV8 chartViewportAnimatorV12 = this.f183097b;
            chartViewportAnimatorV12.f183086a.setCurrentViewport(chartViewportAnimatorV12.f183093h);
            this.f183097b.f183087b.postDelayed(this, 16L);
        }
    }

    @Override // lecho.lib.hellocharts.animation.ChartViewportAnimator
    /* JADX INFO: renamed from: a */
    public void mo160784a(ChartAnimationListener chartAnimationListener) {
        if (chartAnimationListener == null) {
            this.f183095j = new DummyChartAnimationListener();
        } else {
            this.f183095j = chartAnimationListener;
        }
    }

    @Override // lecho.lib.hellocharts.animation.ChartViewportAnimator
    /* JADX INFO: renamed from: b */
    public void mo160785b() {
        this.f183090e = false;
        this.f183087b.removeCallbacks(this.f183096k);
        this.f183086a.setCurrentViewport(this.f183092g);
        this.f183095j.mo160781b();
    }

    @Override // lecho.lib.hellocharts.animation.ChartViewportAnimator
    /* JADX INFO: renamed from: c */
    public void mo160786c(Viewport viewport, Viewport viewport2) {
        this.f183091f.m161037g(viewport);
        this.f183092g.m161037g(viewport2);
        this.f183094i = 300L;
        this.f183090e = true;
        this.f183095j.mo160780a();
        this.f183089d = SystemClock.uptimeMillis();
        this.f183087b.post(this.f183096k);
    }
}
