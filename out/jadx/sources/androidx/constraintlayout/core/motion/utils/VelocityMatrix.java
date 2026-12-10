package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes7.dex */
public class VelocityMatrix {

    /* JADX INFO: renamed from: a */
    float f32574a;

    /* JADX INFO: renamed from: b */
    float f32575b;

    /* JADX INFO: renamed from: c */
    float f32576c;

    /* JADX INFO: renamed from: d */
    float f32577d;

    /* JADX INFO: renamed from: e */
    float f32578e;

    /* JADX INFO: renamed from: f */
    float f32579f;

    /* JADX INFO: renamed from: a */
    public void m24737a(float f3, float f4, int i3, int i4, float[] fArr) {
        float f5 = fArr[0];
        float f6 = fArr[1];
        float f7 = (f3 - 0.5f) * 2.0f;
        float f8 = (f4 - 0.5f) * 2.0f;
        float f9 = f5 + this.f32576c;
        float f10 = f6 + this.f32577d;
        float f11 = f9 + (this.f32574a * f7);
        float f12 = f10 + (this.f32575b * f8);
        float radians = (float) Math.toRadians(this.f32579f);
        float radians2 = (float) Math.toRadians(this.f32578e);
        double d3 = radians;
        double d4 = i4 * f8;
        float fSin = f11 + (((float) ((((double) ((-i3) * f7)) * Math.sin(d3)) - (Math.cos(d3) * d4))) * radians2);
        float fCos = f12 + (radians2 * ((float) ((((double) (i3 * f7)) * Math.cos(d3)) - (d4 * Math.sin(d3)))));
        fArr[0] = fSin;
        fArr[1] = fCos;
    }

    /* JADX INFO: renamed from: b */
    public void m24738b() {
        this.f32578e = 0.0f;
        this.f32577d = 0.0f;
        this.f32576c = 0.0f;
        this.f32575b = 0.0f;
        this.f32574a = 0.0f;
    }

    /* JADX INFO: renamed from: c */
    public void m24739c(KeyCycleOscillator keyCycleOscillator, float f3) {
        if (keyCycleOscillator != null) {
            this.f32578e = keyCycleOscillator.m24656b(f3);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m24740d(SplineSet splineSet, float f3) {
        if (splineSet != null) {
            this.f32578e = splineSet.m24698b(f3);
            this.f32579f = splineSet.m24697a(f3);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m24741e(KeyCycleOscillator keyCycleOscillator, KeyCycleOscillator keyCycleOscillator2, float f3) {
        if (keyCycleOscillator != null) {
            this.f32574a = keyCycleOscillator.m24656b(f3);
        }
        if (keyCycleOscillator2 != null) {
            this.f32575b = keyCycleOscillator2.m24656b(f3);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m24742f(SplineSet splineSet, SplineSet splineSet2, float f3) {
        if (splineSet != null) {
            this.f32574a = splineSet.m24698b(f3);
        }
        if (splineSet2 != null) {
            this.f32575b = splineSet2.m24698b(f3);
        }
    }

    /* JADX INFO: renamed from: g */
    public void m24743g(KeyCycleOscillator keyCycleOscillator, KeyCycleOscillator keyCycleOscillator2, float f3) {
        if (keyCycleOscillator != null) {
            this.f32576c = keyCycleOscillator.m24656b(f3);
        }
        if (keyCycleOscillator2 != null) {
            this.f32577d = keyCycleOscillator2.m24656b(f3);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m24744h(SplineSet splineSet, SplineSet splineSet2, float f3) {
        if (splineSet != null) {
            this.f32576c = splineSet.m24698b(f3);
        }
        if (splineSet2 != null) {
            this.f32577d = splineSet2.m24698b(f3);
        }
    }
}
