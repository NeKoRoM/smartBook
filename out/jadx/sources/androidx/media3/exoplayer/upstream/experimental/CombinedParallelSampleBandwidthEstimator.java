package androidx.media3.exoplayer.upstream.experimental;

import android.os.Handler;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSource;
import androidx.media3.exoplayer.upstream.BandwidthMeter;

/* JADX INFO: loaded from: classes14.dex */
@UnstableApi
public class CombinedParallelSampleBandwidthEstimator implements BandwidthEstimator {

    /* JADX INFO: renamed from: a */
    private final BandwidthStatistic f43526a;

    /* JADX INFO: renamed from: b */
    private final int f43527b;

    /* JADX INFO: renamed from: c */
    private final long f43528c;

    /* JADX INFO: renamed from: d */
    private final BandwidthMeter.EventListener.EventDispatcher f43529d;

    /* JADX INFO: renamed from: e */
    private final Clock f43530e;

    /* JADX INFO: renamed from: f */
    private int f43531f;

    /* JADX INFO: renamed from: g */
    private long f43532g;

    /* JADX INFO: renamed from: h */
    private long f43533h;

    /* JADX INFO: renamed from: i */
    private long f43534i;

    /* JADX INFO: renamed from: j */
    private long f43535j;

    /* JADX INFO: renamed from: k */
    private int f43536k;

    /* JADX INFO: renamed from: l */
    private long f43537l;

    /* JADX INFO: loaded from: classes10.dex */
    public static class Builder {
    }

    /* JADX INFO: renamed from: h */
    private void m36829h(int i3, long j3, long j4) {
        if (j4 != Long.MIN_VALUE) {
            if (i3 == 0 && j3 == 0 && j4 == this.f43535j) {
                return;
            }
            this.f43535j = j4;
            this.f43529d.m36667c(i3, j3, j4);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: a */
    public long mo36820a() {
        return this.f43534i;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: b */
    public void mo36821b(BandwidthMeter.EventListener eventListener) {
        this.f43529d.m36668e(eventListener);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: c */
    public void mo36822c(Handler handler, BandwidthMeter.EventListener eventListener) {
        this.f43529d.m36666b(handler, eventListener);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: d */
    public void mo36823d(DataSource dataSource) {
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: e */
    public void mo36824e(DataSource dataSource) {
        Assertions.m32646g(this.f43531f > 0);
        int i3 = this.f43531f - 1;
        this.f43531f = i3;
        if (i3 > 0) {
            return;
        }
        long jElapsedRealtime = (int) (this.f43530e.elapsedRealtime() - this.f43532g);
        if (jElapsedRealtime > 0) {
            this.f43526a.mo36828b(this.f43533h, 1000 * jElapsedRealtime);
            int i4 = this.f43536k + 1;
            this.f43536k = i4;
            if (i4 > this.f43527b && this.f43537l > this.f43528c) {
                this.f43534i = this.f43526a.mo36827a();
            }
            m36829h((int) jElapsedRealtime, this.f43533h, this.f43534i);
            this.f43533h = 0L;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: f */
    public void mo36825f(DataSource dataSource, int i3) {
        long j3 = i3;
        this.f43533h += j3;
        this.f43537l += j3;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: g */
    public void mo36826g(DataSource dataSource) {
        if (this.f43531f == 0) {
            this.f43532g = this.f43530e.elapsedRealtime();
        }
        this.f43531f++;
    }
}
