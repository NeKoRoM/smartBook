package com.google.android.exoplayer2.upstream.experimental;

import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TimeToFirstByteEstimator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class ExperimentalBandwidthMeter implements BandwidthMeter, TransferListener {

    /* JADX INFO: renamed from: d */
    public static final ImmutableList f80371d = ImmutableList.m80197D(4400000L, 3200000L, 2300000L, 1600000L, 810000L);

    /* JADX INFO: renamed from: e */
    public static final ImmutableList f80372e = ImmutableList.m80197D(1400000L, 990000L, 730000L, 510000L, 230000L);

    /* JADX INFO: renamed from: f */
    public static final ImmutableList f80373f = ImmutableList.m80197D(2100000L, 1400000L, 1000000L, 890000L, 640000L);

    /* JADX INFO: renamed from: g */
    public static final ImmutableList f80374g = ImmutableList.m80197D(2600000L, 1700000L, 1300000L, 1000000L, 700000L);

    /* JADX INFO: renamed from: h */
    public static final ImmutableList f80375h = ImmutableList.m80197D(5700000L, 3700000L, 2300000L, 1700000L, 990000L);

    /* JADX INFO: renamed from: i */
    public static final ImmutableList f80376i = ImmutableList.m80197D(2800000L, 1800000L, 1400000L, 1100000L, 870000L);

    /* JADX INFO: renamed from: a */
    private final TimeToFirstByteEstimator f80377a;

    /* JADX INFO: renamed from: b */
    private final BandwidthEstimator f80378b;

    /* JADX INFO: renamed from: c */
    private long f80379c;

    /* JADX INFO: loaded from: classes5.dex */
    public static final class Builder {
    }

    /* JADX INFO: renamed from: g */
    private static boolean m73574g(DataSpec dataSpec, boolean z2) {
        return z2 && !dataSpec.m73291d(8);
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    /* JADX INFO: renamed from: a */
    public long mo70472a() {
        return this.f80377a.mo73403a();
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    /* JADX INFO: renamed from: b */
    public synchronized void mo73310b(DataSource dataSource, DataSpec dataSpec, boolean z2) {
        if (m73574g(dataSpec, z2)) {
            this.f80378b.mo73567b(dataSource);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    /* JADX INFO: renamed from: c */
    public synchronized void mo73311c(DataSource dataSource, DataSpec dataSpec, boolean z2, int i3) {
        if (m73574g(dataSpec, z2)) {
            this.f80378b.mo73568c(dataSource, i3);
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
        if (m73574g(dataSpec, z2)) {
            this.f80377a.mo73405c(dataSpec);
            this.f80378b.mo73570e(dataSource);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.TransferListener
    /* JADX INFO: renamed from: f */
    public void mo73313f(DataSource dataSource, DataSpec dataSpec, boolean z2) {
        if (m73574g(dataSpec, z2)) {
            this.f80377a.mo73404b(dataSpec);
            this.f80378b.mo73569d(dataSource);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.BandwidthMeter
    public synchronized long getBitrateEstimate() {
        long jMo73566a;
        jMo73566a = this.f80378b.mo73566a();
        if (jMo73566a == Long.MIN_VALUE) {
            jMo73566a = this.f80379c;
        }
        return jMo73566a;
    }
}
