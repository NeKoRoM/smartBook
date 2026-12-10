package com.google.android.exoplayer2.upstream.experimental;

import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public class SplitParallelSampleBandwidthEstimator implements BandwidthEstimator {

    /* JADX INFO: renamed from: a */
    private final BandwidthStatistic f80409a;

    /* JADX INFO: renamed from: b */
    private final int f80410b;

    /* JADX INFO: renamed from: c */
    private final long f80411c;

    /* JADX INFO: renamed from: d */
    private final Clock f80412d;

    /* JADX INFO: renamed from: e */
    private final BandwidthMeter.EventListener.EventDispatcher f80413e;

    /* JADX INFO: renamed from: f */
    private int f80414f;

    /* JADX INFO: renamed from: g */
    private long f80415g;

    /* JADX INFO: renamed from: h */
    private long f80416h;

    /* JADX INFO: renamed from: i */
    private long f80417i;

    /* JADX INFO: renamed from: j */
    private long f80418j;

    /* JADX INFO: renamed from: k */
    private int f80419k;

    /* JADX INFO: renamed from: l */
    private long f80420l;

    /* JADX INFO: loaded from: classes2.dex */
    public static class Builder {
    }

    /* JADX INFO: renamed from: f */
    private void m73580f(int i3, long j3, long j4) {
        if (j4 != Long.MIN_VALUE) {
            if (i3 == 0 && j3 == 0 && j4 == this.f80418j) {
                return;
            }
            this.f80418j = j4;
            this.f80413e.m73209b(i3, j3, j4);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: a */
    public long mo73566a() {
        return this.f80417i;
    }

    @Override // com.google.android.exoplayer2.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: b */
    public void mo73567b(DataSource dataSource) {
        Assertions.m73588g(this.f80414f > 0);
        long jElapsedRealtime = this.f80412d.elapsedRealtime();
        long j3 = (int) (jElapsedRealtime - this.f80415g);
        if (j3 > 0) {
            this.f80409a.mo73572b(this.f80416h, 1000 * j3);
            int i3 = this.f80419k + 1;
            this.f80419k = i3;
            if (i3 > this.f80410b && this.f80420l > this.f80411c) {
                this.f80417i = this.f80409a.mo73571a();
            }
            m73580f((int) j3, this.f80416h, this.f80417i);
            this.f80415g = jElapsedRealtime;
            this.f80416h = 0L;
        }
        this.f80414f--;
    }

    @Override // com.google.android.exoplayer2.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: c */
    public void mo73568c(DataSource dataSource, int i3) {
        long j3 = i3;
        this.f80416h += j3;
        this.f80420l += j3;
    }

    @Override // com.google.android.exoplayer2.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: d */
    public void mo73569d(DataSource dataSource) {
    }

    @Override // com.google.android.exoplayer2.upstream.experimental.BandwidthEstimator
    /* JADX INFO: renamed from: e */
    public void mo73570e(DataSource dataSource) {
        if (this.f80414f == 0) {
            this.f80415g = this.f80412d.elapsedRealtime();
        }
        this.f80414f++;
    }
}
