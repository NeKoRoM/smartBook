package com.google.android.exoplayer2.upstream.experimental;

import com.google.android.exoplayer2.util.Clock;
import java.util.ArrayDeque;
import java.util.Deque;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class SlidingWeightedAverageBandwidthStatistic implements BandwidthStatistic {

    /* JADX INFO: renamed from: a */
    private final ArrayDeque f80401a;

    /* JADX INFO: renamed from: b */
    private final SampleEvictionFunction f80402b;

    /* JADX INFO: renamed from: c */
    private final Clock f80403c;

    /* JADX INFO: renamed from: d */
    private double f80404d;

    /* JADX INFO: renamed from: e */
    private double f80405e;

    /* JADX INFO: loaded from: classes2.dex */
    public static class Sample {

        /* JADX INFO: renamed from: a */
        public final long f80406a;

        /* JADX INFO: renamed from: b */
        public final double f80407b;

        /* JADX INFO: renamed from: c */
        public final long f80408c;

        public Sample(long j3, double d3, long j4) {
            this.f80406a = j3;
            this.f80407b = d3;
            this.f80408c = j4;
        }
    }

    public interface SampleEvictionFunction {
        /* JADX INFO: renamed from: a */
        boolean m73579a(Deque deque);
    }

    @Override // com.google.android.exoplayer2.upstream.experimental.BandwidthStatistic
    /* JADX INFO: renamed from: a */
    public long mo73571a() {
        if (this.f80401a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        return (long) (this.f80404d / this.f80405e);
    }

    @Override // com.google.android.exoplayer2.upstream.experimental.BandwidthStatistic
    /* JADX INFO: renamed from: b */
    public void mo73572b(long j3, long j4) {
        while (this.f80402b.m73579a(this.f80401a)) {
            Sample sample = (Sample) this.f80401a.remove();
            double d3 = this.f80404d;
            double d4 = sample.f80406a;
            double d5 = sample.f80407b;
            this.f80404d = d3 - (d4 * d5);
            this.f80405e -= d5;
        }
        Sample sample2 = new Sample((j3 * 8000000) / j4, Math.sqrt(j3), this.f80403c.elapsedRealtime());
        this.f80401a.add(sample2);
        double d6 = this.f80404d;
        double d7 = sample2.f80406a;
        double d8 = sample2.f80407b;
        this.f80404d = d6 + (d7 * d8);
        this.f80405e += d8;
    }
}
