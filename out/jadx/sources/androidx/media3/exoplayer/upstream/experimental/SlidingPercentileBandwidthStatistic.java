package androidx.media3.exoplayer.upstream.experimental;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.util.ArrayDeque;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes8.dex */
@UnstableApi
public class SlidingPercentileBandwidthStatistic implements BandwidthStatistic {

    /* JADX INFO: renamed from: a */
    private final int f43560a;

    /* JADX INFO: renamed from: b */
    private final double f43561b;

    /* JADX INFO: renamed from: c */
    private final ArrayDeque f43562c;

    /* JADX INFO: renamed from: d */
    private final TreeSet f43563d;

    /* JADX INFO: renamed from: e */
    private double f43564e;

    /* JADX INFO: renamed from: f */
    private long f43565f;

    /* JADX INFO: loaded from: classes.dex */
    private static class Sample implements Comparable<Sample> {

        /* JADX INFO: renamed from: b */
        private final long f43566b;

        /* JADX INFO: renamed from: c */
        private final double f43567c;

        public Sample(long j3, double d3) {
            this.f43566b = j3;
            this.f43567c = d3;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(Sample sample) {
            return Util.m33014n(this.f43566b, sample.f43566b);
        }
    }

    /* JADX INFO: renamed from: c */
    private long m36831c() {
        if (this.f43562c.isEmpty()) {
            return Long.MIN_VALUE;
        }
        double d3 = this.f43564e * this.f43561b;
        double d4 = 0.0d;
        long j3 = 0;
        double d5 = 0.0d;
        for (Sample sample : this.f43563d) {
            double d6 = d4 + (sample.f43567c / 2.0d);
            if (d6 >= d3) {
                return j3 == 0 ? sample.f43566b : j3 + ((long) (((sample.f43566b - j3) * (d3 - d5)) / (d6 - d5)));
            }
            j3 = sample.f43566b;
            d4 = (sample.f43567c / 2.0d) + d6;
            d5 = d6;
        }
        return j3;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    /* JADX INFO: renamed from: a */
    public long mo36827a() {
        return this.f43565f;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    /* JADX INFO: renamed from: b */
    public void mo36828b(long j3, long j4) {
        while (this.f43562c.size() >= this.f43560a) {
            Sample sample = (Sample) this.f43562c.remove();
            this.f43563d.remove(sample);
            this.f43564e -= sample.f43567c;
        }
        double dSqrt = Math.sqrt(j3);
        Sample sample2 = new Sample((j3 * 8000000) / j4, dSqrt);
        this.f43562c.add(sample2);
        this.f43563d.add(sample2);
        this.f43564e += dSqrt;
        this.f43565f = m36831c();
    }
}
