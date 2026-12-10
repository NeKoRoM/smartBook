package com.google.android.exoplayer2.upstream;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class DefaultBandwidthMeter implements BandwidthMeter, TransferListener {

    /* JADX INFO: renamed from: k */
    public static final ImmutableList f80063k = ImmutableList.m80197D(4400000L, 3200000L, 2300000L, 1600000L, 810000L);

    /* JADX INFO: renamed from: l */
    public static final ImmutableList f80064l = ImmutableList.m80197D(1400000L, 990000L, 730000L, 510000L, 230000L);

    /* JADX INFO: renamed from: m */
    public static final ImmutableList f80065m = ImmutableList.m80197D(2100000L, 1400000L, 1000000L, 890000L, 640000L);

    /* JADX INFO: renamed from: n */
    public static final ImmutableList f80066n = ImmutableList.m80197D(2600000L, 1700000L, 1300000L, 1000000L, 700000L);

    /* JADX INFO: renamed from: o */
    public static final ImmutableList f80067o = ImmutableList.m80197D(5700000L, 3700000L, 2300000L, 1700000L, 990000L);

    /* JADX INFO: renamed from: p */
    public static final ImmutableList f80068p = ImmutableList.m80197D(2800000L, 1800000L, 1400000L, 1100000L, 870000L);

    /* JADX INFO: renamed from: a */
    private final BandwidthMeter.EventListener.EventDispatcher f80069a;

    /* JADX INFO: renamed from: b */
    private final SlidingPercentile f80070b;

    /* JADX INFO: renamed from: c */
    private final Clock f80071c;

    /* JADX INFO: renamed from: d */
    private int f80072d;

    /* JADX INFO: renamed from: e */
    private long f80073e;

    /* JADX INFO: renamed from: f */
    private long f80074f;

    /* JADX INFO: renamed from: g */
    private long f80075g;

    /* JADX INFO: renamed from: h */
    private long f80076h;

    /* JADX INFO: renamed from: i */
    private long f80077i;

    /* JADX INFO: renamed from: j */
    private long f80078j;

    /* JADX INFO: loaded from: classes5.dex */
    public static final class Builder {
    }

    /* JADX INFO: renamed from: g */
    private static boolean m73308g(DataSpec dataSpec, boolean z2) {
        return z2 && !dataSpec.m73291d(8);
    }

    /* JADX INFO: renamed from: h */
    private void m73309h(int i3, long j3, long j4) {
        if (i3 == 0 && j3 == 0 && j4 == this.f80078j) {
            return;
        }
        this.f80078j = j4;
        this.f80069a.m73209b(i3, j3, j4);
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    /* JADX INFO: renamed from: a */
    public /* synthetic */ long mo70472a() {
        return AbstractC10197a.m73407a(this);
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    /* JADX INFO: renamed from: b */
    public synchronized void mo73310b(DataSource dataSource, DataSpec dataSpec, boolean z2) {
        try {
            if (m73308g(dataSpec, z2)) {
                Assertions.m73588g(this.f80072d > 0);
                long jElapsedRealtime = this.f80071c.elapsedRealtime();
                int i3 = (int) (jElapsedRealtime - this.f80073e);
                this.f80075g += (long) i3;
                long j3 = this.f80076h;
                long j4 = this.f80074f;
                this.f80076h = j3 + j4;
                if (i3 > 0) {
                    this.f80070b.m73397c((int) Math.sqrt(j4), (j4 * 8000.0f) / i3);
                    if (this.f80075g >= 2000 || this.f80076h >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                        this.f80077i = (long) this.f80070b.m73398f(0.5f);
                    }
                    m73309h(i3, this.f80074f, this.f80077i);
                    this.f80073e = jElapsedRealtime;
                    this.f80074f = 0L;
                }
                this.f80072d--;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    /* JADX INFO: renamed from: c */
    public synchronized void mo73311c(DataSource dataSource, DataSpec dataSpec, boolean z2, int i3) {
        if (m73308g(dataSpec, z2)) {
            this.f80074f += (long) i3;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    /* JADX INFO: renamed from: d */
    public TransferListener mo70473d() {
        return this;
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    /* JADX INFO: renamed from: e */
    public synchronized void mo73312e(DataSource dataSource, DataSpec dataSpec, boolean z2) {
        try {
            if (m73308g(dataSpec, z2)) {
                if (this.f80072d == 0) {
                    this.f80073e = this.f80071c.elapsedRealtime();
                }
                this.f80072d++;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    /* JADX INFO: renamed from: f */
    public void mo73313f(DataSource dataSource, DataSpec dataSpec, boolean z2) {
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public synchronized long getBitrateEstimate() {
        return this.f80077i;
    }
}
