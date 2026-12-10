package com.google.android.exoplayer2.upstream.experimental;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class ExponentialWeightedAverageStatistic implements BandwidthStatistic {

    /* JADX INFO: renamed from: a */
    private final double f80380a;

    /* JADX INFO: renamed from: b */
    private long f80381b;

    @Override // com.google.android.exoplayer2.upstream.experimental.BandwidthStatistic
    /* JADX INFO: renamed from: a */
    public long mo73571a() {
        return this.f80381b;
    }

    @Override // com.google.android.exoplayer2.upstream.experimental.BandwidthStatistic
    /* JADX INFO: renamed from: b */
    public void mo73572b(long j3, long j4) {
        long j5 = (8000000 * j3) / j4;
        if (this.f80381b == Long.MIN_VALUE) {
            this.f80381b = j5;
        } else {
            double dPow = Math.pow(this.f80380a, Math.sqrt(j3));
            this.f80381b = (long) ((this.f80381b * dPow) + ((1.0d - dPow) * j5));
        }
    }
}
