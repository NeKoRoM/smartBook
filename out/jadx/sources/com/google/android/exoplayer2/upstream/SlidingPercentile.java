package com.google.android.exoplayer2.upstream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public class SlidingPercentile {

    /* JADX INFO: renamed from: h */
    private static final Comparator f80197h = new Comparator() { // from class: com.google.android.exoplayer2.upstream.j
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return SlidingPercentile.m73395g((SlidingPercentile.Sample) obj, (SlidingPercentile.Sample) obj2);
        }
    };

    /* JADX INFO: renamed from: i */
    private static final Comparator f80198i = new Comparator() { // from class: com.google.android.exoplayer2.upstream.k
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return SlidingPercentile.m73396h((SlidingPercentile.Sample) obj, (SlidingPercentile.Sample) obj2);
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f80199a;

    /* JADX INFO: renamed from: b */
    private final ArrayList f80200b;

    /* JADX INFO: renamed from: c */
    private final Sample[] f80201c;

    /* JADX INFO: renamed from: d */
    private int f80202d;

    /* JADX INFO: renamed from: e */
    private int f80203e;

    /* JADX INFO: renamed from: f */
    private int f80204f;

    /* JADX INFO: renamed from: g */
    private int f80205g;

    /* JADX INFO: Access modifiers changed from: private */
    static class Sample {

        /* JADX INFO: renamed from: a */
        public int f80206a;

        /* JADX INFO: renamed from: b */
        public int f80207b;

        /* JADX INFO: renamed from: c */
        public float f80208c;

        private Sample() {
        }
    }

    /* JADX INFO: renamed from: d */
    private void m73393d() {
        if (this.f80202d != 1) {
            Collections.sort(this.f80200b, f80197h);
            this.f80202d = 1;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m73394e() {
        if (this.f80202d != 0) {
            Collections.sort(this.f80200b, f80198i);
            this.f80202d = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ int m73395g(Sample sample, Sample sample2) {
        return sample.f80206a - sample2.f80206a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ int m73396h(Sample sample, Sample sample2) {
        return Float.compare(sample.f80208c, sample2.f80208c);
    }

    /* JADX INFO: renamed from: c */
    public void m73397c(int i3, float f3) {
        Sample sample;
        m73393d();
        int i4 = this.f80205g;
        if (i4 > 0) {
            Sample[] sampleArr = this.f80201c;
            int i5 = i4 - 1;
            this.f80205g = i5;
            sample = sampleArr[i5];
        } else {
            sample = new Sample();
        }
        int i6 = this.f80203e;
        this.f80203e = i6 + 1;
        sample.f80206a = i6;
        sample.f80207b = i3;
        sample.f80208c = f3;
        this.f80200b.add(sample);
        this.f80204f += i3;
        while (true) {
            int i7 = this.f80204f;
            int i8 = this.f80199a;
            if (i7 <= i8) {
                return;
            }
            int i9 = i7 - i8;
            Sample sample2 = (Sample) this.f80200b.get(0);
            int i10 = sample2.f80207b;
            if (i10 <= i9) {
                this.f80204f -= i10;
                this.f80200b.remove(0);
                int i11 = this.f80205g;
                if (i11 < 5) {
                    Sample[] sampleArr2 = this.f80201c;
                    this.f80205g = i11 + 1;
                    sampleArr2[i11] = sample2;
                }
            } else {
                sample2.f80207b = i10 - i9;
                this.f80204f -= i9;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public float m73398f(float f3) {
        m73394e();
        float f4 = f3 * this.f80204f;
        int i3 = 0;
        for (int i4 = 0; i4 < this.f80200b.size(); i4++) {
            Sample sample = (Sample) this.f80200b.get(i4);
            i3 += sample.f80207b;
            if (i3 >= f4) {
                return sample.f80208c;
            }
        }
        if (this.f80200b.isEmpty()) {
            return Float.NaN;
        }
        ArrayList arrayList = this.f80200b;
        return ((Sample) arrayList.get(arrayList.size() - 1)).f80208c;
    }
}
