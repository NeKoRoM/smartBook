package androidx.core.view;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes3.dex */
class VelocityTrackerFallback {

    /* JADX INFO: renamed from: a */
    private final float[] f35972a = new float[20];

    /* JADX INFO: renamed from: b */
    private final long[] f35973b = new long[20];

    /* JADX INFO: renamed from: c */
    private float f35974c = 0.0f;

    /* JADX INFO: renamed from: d */
    private int f35975d = 0;

    /* JADX INFO: renamed from: e */
    private int f35976e = 0;

    VelocityTrackerFallback() {
    }

    /* JADX INFO: renamed from: b */
    private void m27854b() {
        this.f35975d = 0;
        this.f35974c = 0.0f;
    }

    /* JADX INFO: renamed from: e */
    private float m27855e() {
        long[] jArr;
        long j3;
        int i3 = this.f35975d;
        if (i3 < 2) {
            return 0.0f;
        }
        int i4 = this.f35976e;
        int i5 = ((i4 + 20) - (i3 - 1)) % 20;
        long j4 = this.f35973b[i4];
        while (true) {
            jArr = this.f35973b;
            j3 = jArr[i5];
            if (j4 - j3 <= 100) {
                break;
            }
            this.f35975d--;
            i5 = (i5 + 1) % 20;
        }
        int i6 = this.f35975d;
        if (i6 < 2) {
            return 0.0f;
        }
        if (i6 == 2) {
            int i7 = (i5 + 1) % 20;
            long j5 = jArr[i7];
            if (j3 == j5) {
                return 0.0f;
            }
            return this.f35972a[i7] / (j5 - j3);
        }
        int i8 = 0;
        float fAbs = 0.0f;
        for (int i9 = 0; i9 < this.f35975d - 1; i9++) {
            int i10 = i9 + i5;
            long[] jArr2 = this.f35973b;
            long j6 = jArr2[i10 % 20];
            int i11 = (i10 + 1) % 20;
            if (jArr2[i11] != j6) {
                i8++;
                float fM27856f = m27856f(fAbs);
                float f3 = this.f35972a[i11] / (this.f35973b[i11] - j6);
                fAbs += (f3 - fM27856f) * Math.abs(f3);
                if (i8 == 1) {
                    fAbs *= 0.5f;
                }
            }
        }
        return m27856f(fAbs);
    }

    /* JADX INFO: renamed from: f */
    private static float m27856f(float f3) {
        return (f3 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f3) * 2.0f));
    }

    /* JADX INFO: renamed from: a */
    void m27857a(MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.f35975d != 0 && eventTime - this.f35973b[this.f35976e] > 40) {
            m27854b();
        }
        int i3 = (this.f35976e + 1) % 20;
        this.f35976e = i3;
        int i4 = this.f35975d;
        if (i4 != 20) {
            this.f35975d = i4 + 1;
        }
        this.f35972a[i3] = motionEvent.getAxisValue(26);
        this.f35973b[this.f35976e] = eventTime;
    }

    /* JADX INFO: renamed from: c */
    void m27858c(int i3, float f3) {
        float fM27855e = m27855e() * i3;
        this.f35974c = fM27855e;
        if (fM27855e < (-Math.abs(f3))) {
            this.f35974c = -Math.abs(f3);
        } else if (this.f35974c > Math.abs(f3)) {
            this.f35974c = Math.abs(f3);
        }
    }

    /* JADX INFO: renamed from: d */
    float m27859d(int i3) {
        if (i3 != 26) {
            return 0.0f;
        }
        return this.f35974c;
    }
}
