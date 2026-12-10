package com.google.android.exoplayer2.upstream.experimental;

import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public class CombinedParallelSampleBandwidthEstimator implements BandwidthEstimator {

    /* JADX INFO: renamed from: a */
    private final BandwidthStatistic f80359a;

    /* JADX INFO: renamed from: b */
    private final int f80360b;

    /* JADX INFO: renamed from: c */
    private final long f80361c;

    /* JADX INFO: renamed from: d */
    private final BandwidthMeter.EventListener.EventDispatcher f80362d;

    /* JADX INFO: renamed from: e */
    private final Clock f80363e;

    /* JADX INFO: renamed from: f */
    private int f80364f;

    /* JADX INFO: renamed from: g */
    private long f80365g;

    /* JADX INFO: renamed from: h */
    private long f80366h;

    /* JADX INFO: renamed from: i */
    private long f80367i;

    /* JADX INFO: renamed from: j */
    private long f80368j;

    /* JADX INFO: renamed from: k */
    private int f80369k;

    /* JADX INFO: renamed from: l */
    private long f80370l;

    /* JADX INFO: loaded from: classes5.dex */
    public static class Builder {
    }

    /* JADX INFO: renamed from: f */
    private void m73573f(int i3, long j3, long j4) {
        if (j4 != Long.MIN_VALUE) {
            if (i3 == 0 && j3 == 0 && j4 == this.f80368j) {
                return;
            }
            this.f80368j = j4;
            this.f80362d.m73209b(i3, j3, j4);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: a */
    public long mo73566a() {
        return this.f80367i;
    }

    @Override // com.google.android.exoplayer2.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: b */
    public void mo73567b(DataSource dataSource) {
        Assertions.m73588g(this.f80364f > 0);
        int i3 = this.f80364f - 1;
        this.f80364f = i3;
        if (i3 > 0) {
            return;
        }
        long jElapsedRealtime = (int) (this.f80363e.elapsedRealtime() - this.f80365g);
        if (jElapsedRealtime > 0) {
            this.f80359a.mo73572b(this.f80366h, 1000 * jElapsedRealtime);
            int i4 = this.f80369k + 1;
            this.f80369k = i4;
            if (i4 > this.f80360b && this.f80370l > this.f80361c) {
                this.f80367i = this.f80359a.mo73571a();
            }
            m73573f((int) jElapsedRealtime, this.f80366h, this.f80367i);
            this.f80366h = 0L;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: c */
    public void mo73568c(DataSource dataSource, int i3) {
        long j3 = i3;
        this.f80366h += j3;
        this.f80370l += j3;
    }

    @Override // com.google.android.exoplayer2.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: d */
    public void mo73569d(DataSource dataSource) {
    }

    @Override // com.google.android.exoplayer2.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: e */
    public void mo73570e(DataSource dataSource) {
        if (this.f80364f == 0) {
            this.f80365g = this.f80363e.elapsedRealtime();
        }
        this.f80364f++;
    }
}
