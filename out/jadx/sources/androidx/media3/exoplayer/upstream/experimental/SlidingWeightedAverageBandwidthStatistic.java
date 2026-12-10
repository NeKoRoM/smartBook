package androidx.media3.exoplayer.upstream.experimental;

import androidx.media3.common.util.Clock;
import androidx.media3.common.util.UnstableApi;
import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: loaded from: classes12.dex */
@UnstableApi
public class SlidingWeightedAverageBandwidthStatistic implements BandwidthStatistic {

    /* JADX INFO: renamed from: a */
    private final ArrayDeque f43568a;

    /* JADX INFO: renamed from: b */
    private final SampleEvictionFunction f43569b;

    /* JADX INFO: renamed from: c */
    private final Clock f43570c;

    /* JADX INFO: renamed from: d */
    private double f43571d;

    /* JADX INFO: renamed from: e */
    private double f43572e;

    public static class Sample {

        /* JADX INFO: renamed from: a */
        public final long f43573a;

        /* JADX INFO: renamed from: b */
        public final double f43574b;

        /* JADX INFO: renamed from: c */
        public final long f43575c;

        public Sample(long j3, double d3, long j4) {
            this.f43573a = j3;
            this.f43574b = d3;
            this.f43575c = j4;
        }
    }

    public interface SampleEvictionFunction {
        /* JADX INFO: renamed from: a */
        boolean m36835a(Deque deque);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    /* JADX INFO: renamed from: a */
    public long mo36827a() {
        if (this.f43568a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        return (long) (this.f43571d / this.f43572e);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    /* JADX INFO: renamed from: b */
    public void mo36828b(long j3, long j4) {
        while (this.f43569b.m36835a(this.f43568a)) {
            Sample sample = (Sample) this.f43568a.remove();
            double d3 = this.f43571d;
            double d4 = sample.f43573a;
            double d5 = sample.f43574b;
            this.f43571d = d3 - (d4 * d5);
            this.f43572e -= d5;
        }
        Sample sample2 = new Sample((j3 * 8000000) / j4, Math.sqrt(j3), this.f43570c.elapsedRealtime());
        this.f43568a.add(sample2);
        double d6 = this.f43571d;
        double d7 = sample2.f43573a;
        double d8 = sample2.f43574b;
        this.f43571d = d6 + (d7 * d8);
        this.f43572e += d8;
    }
}
