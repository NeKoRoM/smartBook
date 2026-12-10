package lecho.lib.hellocharts.animation;

import android.os.Handler;
import android.os.SystemClock;
import android.view.animation.Interpolator;
import lecho.lib.hellocharts.view.Chart;

/* JADX INFO: loaded from: classes10.dex */
public class ChartDataAnimatorV8 implements ChartDataAnimator {

    /* JADX INFO: renamed from: a */
    final Chart f183071a;

    /* JADX INFO: renamed from: b */
    final Handler f183072b;

    /* JADX INFO: renamed from: c */
    final Interpolator f183073c;

    /* JADX INFO: renamed from: d */
    long f183074d;

    /* JADX INFO: renamed from: e */
    boolean f183075e;

    /* JADX INFO: renamed from: f */
    long f183076f;

    /* JADX INFO: renamed from: g */
    private final Runnable f183077g;

    /* JADX INFO: renamed from: h */
    private ChartAnimationListener f183078h;

    /* JADX INFO: renamed from: lecho.lib.hellocharts.animation.ChartDataAnimatorV8$1 */
    /* JADX INFO: loaded from: classes6.dex */
    class RunnableC253031 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ChartDataAnimatorV8 f183079b;

        @Override // java.lang.Runnable
        public void run() {
            long jUptimeMillis = SystemClock.uptimeMillis();
            ChartDataAnimatorV8 chartDataAnimatorV8 = this.f183079b;
            long j3 = jUptimeMillis - chartDataAnimatorV8.f183074d;
            long j4 = chartDataAnimatorV8.f183076f;
            if (j3 > j4) {
                chartDataAnimatorV8.f183075e = false;
                chartDataAnimatorV8.f183072b.removeCallbacks(chartDataAnimatorV8.f183077g);
                this.f183079b.f183071a.mo161148a();
            } else {
                this.f183079b.f183071a.mo161149c(Math.min(chartDataAnimatorV8.f183073c.getInterpolation(j3 / j4), 1.0f));
                this.f183079b.f183072b.postDelayed(this, 16L);
            }
        }
    }

    @Override // lecho.lib.hellocharts.animation.ChartDataAnimator
    /* JADX INFO: renamed from: a */
    public void mo160782a(ChartAnimationListener chartAnimationListener) {
        if (chartAnimationListener == null) {
            this.f183078h = new DummyChartAnimationListener();
        } else {
            this.f183078h = chartAnimationListener;
        }
    }
}
