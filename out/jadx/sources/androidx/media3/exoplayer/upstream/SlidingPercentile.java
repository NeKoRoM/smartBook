package androidx.media3.exoplayer.upstream;

import androidx.media3.common.util.UnstableApi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public class SlidingPercentile {

    /* JADX INFO: renamed from: h */
    private static final Comparator f43509h = new Comparator() { // from class: androidx.media3.exoplayer.upstream.f
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return SlidingPercentile.m36807g((SlidingPercentile.Sample) obj, (SlidingPercentile.Sample) obj2);
        }
    };

    /* JADX INFO: renamed from: i */
    private static final Comparator f43510i = new Comparator() { // from class: androidx.media3.exoplayer.upstream.g
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return SlidingPercentile.m36808h((SlidingPercentile.Sample) obj, (SlidingPercentile.Sample) obj2);
        }
    };

    /* JADX INFO: renamed from: a */
    private final int f43511a;

    /* JADX INFO: renamed from: e */
    private int f43515e;

    /* JADX INFO: renamed from: f */
    private int f43516f;

    /* JADX INFO: renamed from: g */
    private int f43517g;

    /* JADX INFO: renamed from: c */
    private final Sample[] f43513c = new Sample[5];

    /* JADX INFO: renamed from: b */
    private final ArrayList f43512b = new ArrayList();

    /* JADX INFO: renamed from: d */
    private int f43514d = -1;

    /* JADX INFO: Access modifiers changed from: private */
    static class Sample {

        /* JADX INFO: renamed from: a */
        public int f43518a;

        /* JADX INFO: renamed from: b */
        public int f43519b;

        /* JADX INFO: renamed from: c */
        public float f43520c;

        private Sample() {
        }
    }

    public SlidingPercentile(int i3) {
        this.f43511a = i3;
    }

    /* JADX INFO: renamed from: d */
    private void m36805d() {
        if (this.f43514d != 1) {
            Collections.sort(this.f43512b, f43509h);
            this.f43514d = 1;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m36806e() {
        if (this.f43514d != 0) {
            Collections.sort(this.f43512b, f43510i);
            this.f43514d = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static /* synthetic */ int m36807g(Sample sample, Sample sample2) {
        return sample.f43518a - sample2.f43518a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ int m36808h(Sample sample, Sample sample2) {
        return Float.compare(sample.f43520c, sample2.f43520c);
    }

    /* JADX INFO: renamed from: c */
    public void m36809c(int i3, float f3) {
        Sample sample;
        m36805d();
        int i4 = this.f43517g;
        if (i4 > 0) {
            Sample[] sampleArr = this.f43513c;
            int i5 = i4 - 1;
            this.f43517g = i5;
            sample = sampleArr[i5];
        } else {
            sample = new Sample();
        }
        int i6 = this.f43515e;
        this.f43515e = i6 + 1;
        sample.f43518a = i6;
        sample.f43519b = i3;
        sample.f43520c = f3;
        this.f43512b.add(sample);
        this.f43516f += i3;
        while (true) {
            int i7 = this.f43516f;
            int i8 = this.f43511a;
            if (i7 <= i8) {
                return;
            }
            int i9 = i7 - i8;
            Sample sample2 = (Sample) this.f43512b.get(0);
            int i10 = sample2.f43519b;
            if (i10 <= i9) {
                this.f43516f -= i10;
                this.f43512b.remove(0);
                int i11 = this.f43517g;
                if (i11 < 5) {
                    Sample[] sampleArr2 = this.f43513c;
                    this.f43517g = i11 + 1;
                    sampleArr2[i11] = sample2;
                }
            } else {
                sample2.f43519b = i10 - i9;
                this.f43516f -= i9;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public float m36810f(float f3) {
        m36806e();
        float f4 = f3 * this.f43516f;
        int i3 = 0;
        for (int i4 = 0; i4 < this.f43512b.size(); i4++) {
            Sample sample = (Sample) this.f43512b.get(i4);
            i3 += sample.f43519b;
            if (i3 >= f4) {
                return sample.f43520c;
            }
        }
        if (this.f43512b.isEmpty()) {
            return Float.NaN;
        }
        ArrayList arrayList = this.f43512b;
        return ((Sample) arrayList.get(arrayList.size() - 1)).f43520c;
    }

    /* JADX INFO: renamed from: i */
    public void m36811i() {
        this.f43512b.clear();
        this.f43514d = -1;
        this.f43515e = 0;
        this.f43516f = 0;
    }
}
