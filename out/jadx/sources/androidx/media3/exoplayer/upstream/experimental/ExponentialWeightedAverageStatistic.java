package androidx.media3.exoplayer.upstream.experimental;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public class ExponentialWeightedAverageStatistic implements BandwidthStatistic {

    /* JADX INFO: renamed from: a */
    private final double f43547a;

    /* JADX INFO: renamed from: b */
    private long f43548b;

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    /* JADX INFO: renamed from: a */
    public long mo36827a() {
        return this.f43548b;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    /* JADX INFO: renamed from: b */
    public void mo36828b(long j3, long j4) {
        long j5 = (8000000 * j3) / j4;
        if (this.f43548b == Long.MIN_VALUE) {
            this.f43548b = j5;
        } else {
            double dPow = Math.pow(this.f43547a, Math.sqrt(j3));
            this.f43548b = (long) ((this.f43548b * dPow) + ((1.0d - dPow) * j5));
        }
    }
}
