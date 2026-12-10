package lecho.lib.hellocharts.animation;

import android.os.Handler;
import android.os.SystemClock;
import android.view.animation.Interpolator;
import lecho.lib.hellocharts.view.PieChartView;

/* JADX INFO: loaded from: classes8.dex */
public class PieChartRotationAnimatorV8 implements PieChartRotationAnimator {

    /* JADX INFO: renamed from: a */
    final PieChartView f183103a;

    /* JADX INFO: renamed from: b */
    final long f183104b;

    /* JADX INFO: renamed from: c */
    final Handler f183105c;

    /* JADX INFO: renamed from: d */
    final Interpolator f183106d;

    /* JADX INFO: renamed from: e */
    long f183107e;

    /* JADX INFO: renamed from: f */
    boolean f183108f;

    /* JADX INFO: renamed from: g */
    private float f183109g;

    /* JADX INFO: renamed from: h */
    private float f183110h;

    /* JADX INFO: renamed from: i */
    private ChartAnimationListener f183111i;

    /* JADX INFO: renamed from: j */
    private final Runnable f183112j;

    /* JADX INFO: renamed from: lecho.lib.hellocharts.animation.PieChartRotationAnimatorV8$1 */
    class RunnableC253051 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ PieChartRotationAnimatorV8 f183113b;

        @Override // java.lang.Runnable
        public void run() {
            long jUptimeMillis = SystemClock.uptimeMillis();
            PieChartRotationAnimatorV8 pieChartRotationAnimatorV8 = this.f183113b;
            long j3 = jUptimeMillis - pieChartRotationAnimatorV8.f183107e;
            long j4 = pieChartRotationAnimatorV8.f183104b;
            if (j3 <= j4) {
                this.f183113b.f183103a.m161153f((int) ((((this.f183113b.f183109g + ((this.f183113b.f183110h - this.f183113b.f183109g) * Math.min(pieChartRotationAnimatorV8.f183106d.getInterpolation(j3 / j4), 1.0f))) % 360.0f) + 360.0f) % 360.0f), false);
                this.f183113b.f183105c.postDelayed(this, 16L);
                return;
            }
            pieChartRotationAnimatorV8.f183108f = false;
            pieChartRotationAnimatorV8.f183105c.removeCallbacks(pieChartRotationAnimatorV8.f183112j);
            PieChartRotationAnimatorV8 pieChartRotationAnimatorV9 = this.f183113b;
            pieChartRotationAnimatorV9.f183103a.m161153f((int) pieChartRotationAnimatorV9.f183110h, false);
            this.f183113b.f183111i.mo160781b();
        }
    }

    @Override // lecho.lib.hellocharts.animation.PieChartRotationAnimator
    /* JADX INFO: renamed from: a */
    public void mo160793a(float f3, float f4) {
        this.f183109g = ((f3 % 360.0f) + 360.0f) % 360.0f;
        this.f183110h = ((f4 % 360.0f) + 360.0f) % 360.0f;
        this.f183108f = true;
        this.f183111i.mo160780a();
        this.f183107e = SystemClock.uptimeMillis();
        this.f183105c.post(this.f183112j);
    }

    @Override // lecho.lib.hellocharts.animation.PieChartRotationAnimator
    /* JADX INFO: renamed from: b */
    public void mo160794b() {
        this.f183108f = false;
        this.f183105c.removeCallbacks(this.f183112j);
        this.f183103a.m161153f((int) this.f183110h, false);
        this.f183111i.mo160781b();
    }
}
