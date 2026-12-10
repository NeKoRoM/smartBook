package com.google.android.exoplayer2.upstream.experimental;

import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public class SlidingPercentileBandwidthStatistic implements BandwidthStatistic {

    /* JADX INFO: renamed from: a */
    private final int f80393a;

    /* JADX INFO: renamed from: b */
    private final double f80394b;

    /* JADX INFO: renamed from: c */
    private final ArrayDeque f80395c;

    /* JADX INFO: renamed from: d */
    private final TreeSet f80396d;

    /* JADX INFO: renamed from: e */
    private double f80397e;

    /* JADX INFO: renamed from: f */
    private long f80398f;

    /* JADX INFO: loaded from: classes.dex */
    private static class Sample implements Comparable<Sample> {

        /* JADX INFO: renamed from: b */
        private final long f80399b;

        /* JADX INFO: renamed from: c */
        private final double f80400c;

        public Sample(long j3, double d3) {
            this.f80399b = j3;
            this.f80400c = d3;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(Sample sample) {
            return Util.m74046o(this.f80399b, sample.f80399b);
        }
    }

    /* JADX INFO: renamed from: c */
    private long m73575c() {
        if (this.f80395c.isEmpty()) {
            return Long.MIN_VALUE;
        }
        double d3 = this.f80397e * this.f80394b;
        double d4 = 0.0d;
        long j3 = 0;
        double d5 = 0.0d;
        for (Sample sample : this.f80396d) {
            double d6 = d4 + (sample.f80400c / 2.0d);
            if (d6 >= d3) {
                return j3 == 0 ? sample.f80399b : j3 + ((long) (((sample.f80399b - j3) * (d3 - d5)) / (d6 - d5)));
            }
            j3 = sample.f80399b;
            d4 = (sample.f80400c / 2.0d) + d6;
            d5 = d6;
        }
        return j3;
    }

    @Override // com.google.android.exoplayer2.upstream.experimental.BandwidthStatistic
    /* JADX INFO: renamed from: a */
    public long mo73571a() {
        return this.f80398f;
    }

    @Override // com.google.android.exoplayer2.upstream.experimental.BandwidthStatistic
    /* JADX INFO: renamed from: b */
    public void mo73572b(long j3, long j4) {
        while (this.f80395c.size() >= this.f80393a) {
            Sample sample = (Sample) this.f80395c.remove();
            this.f80396d.remove(sample);
            this.f80397e -= sample.f80400c;
        }
        double dSqrt = Math.sqrt(j3);
        Sample sample2 = new Sample((j3 * 8000000) / j4, dSqrt);
        this.f80395c.add(sample2);
        this.f80396d.add(sample2);
        this.f80397e += dSqrt;
        this.f80398f = m73575c();
    }
}
