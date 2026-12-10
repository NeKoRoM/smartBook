package androidx.media3.exoplayer.upstream.experimental;

import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSource;
import androidx.media3.exoplayer.upstream.BandwidthMeter;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public class SplitParallelSampleBandwidthEstimator implements BandwidthEstimator {

    /* JADX INFO: renamed from: a */
    private final BandwidthStatistic f43576a;

    /* JADX INFO: renamed from: b */
    private final int f43577b;

    /* JADX INFO: renamed from: c */
    private final long f43578c;

    /* JADX INFO: renamed from: d */
    private final Clock f43579d;

    /* JADX INFO: renamed from: e */
    private final BandwidthMeter.EventListener.EventDispatcher f43580e;

    /* JADX INFO: renamed from: f */
    private int f43581f;

    /* JADX INFO: renamed from: g */
    private long f43582g;

    /* JADX INFO: renamed from: h */
    private long f43583h;

    /* JADX INFO: renamed from: i */
    private long f43584i;

    /* JADX INFO: renamed from: j */
    private long f43585j;

    /* JADX INFO: renamed from: k */
    private int f43586k;

    /* JADX INFO: renamed from: l */
    private long f43587l;

    /* JADX INFO: loaded from: classes9.dex */
    public static class Builder {
    }

    /* JADX INFO: renamed from: h */
    private void m36836h(int i3, long j3, long j4) {
        if (j4 != Long.MIN_VALUE) {
            if (i3 == 0 && j3 == 0 && j4 == this.f43585j) {
                return;
            }
            this.f43585j = j4;
            this.f43580e.m36667c(i3, j3, j4);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: a */
    public long mo36820a() {
        return this.f43584i;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: b */
    public void mo36821b(BandwidthMeter.EventListener eventListener) {
        this.f43580e.m36668e(eventListener);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: c */
    public void mo36822c(Handler handler, BandwidthMeter.EventListener eventListener) {
        this.f43580e.m36666b(handler, eventListener);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: d */
    public void mo36823d(DataSource dataSource) {
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: e */
    public void mo36824e(DataSource dataSource) {
        Assertions.m32646g(this.f43581f > 0);
        long jElapsedRealtime = this.f43579d.elapsedRealtime();
        long j3 = (int) (jElapsedRealtime - this.f43582g);
        if (j3 > 0) {
            this.f43576a.mo36828b(this.f43583h, 1000 * j3);
            int i3 = this.f43586k + 1;
            this.f43586k = i3;
            if (i3 > this.f43577b && this.f43587l > this.f43578c) {
                this.f43584i = this.f43576a.mo36827a();
            }
            m36836h((int) j3, this.f43583h, this.f43584i);
            this.f43582g = jElapsedRealtime;
            this.f43583h = 0L;
        }
        this.f43581f--;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: f */
    public void mo36825f(DataSource dataSource, int i3) {
        long j3 = i3;
        this.f43583h += j3;
        this.f43587l += j3;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: g */
    public void mo36826g(DataSource dataSource) {
        if (this.f43581f == 0) {
            this.f43582g = this.f43579d.elapsedRealtime();
        }
        this.f43581f++;
    }
}
