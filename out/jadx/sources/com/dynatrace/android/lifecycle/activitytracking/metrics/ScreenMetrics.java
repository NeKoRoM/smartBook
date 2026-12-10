package com.dynatrace.android.lifecycle.activitytracking.metrics;

/* JADX INFO: loaded from: classes13.dex */
public class ScreenMetrics {

    /* JADX INFO: renamed from: a */
    private final int f69042a;

    /* JADX INFO: renamed from: b */
    private final int f69043b;

    /* JADX INFO: renamed from: c */
    private final int f69044c;

    /* JADX INFO: renamed from: d */
    private final float f69045d;

    /* JADX INFO: loaded from: classes8.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private int f69046a;

        /* JADX INFO: renamed from: b */
        private int f69047b;

        /* JADX INFO: renamed from: c */
        private int f69048c;

        /* JADX INFO: renamed from: d */
        private float f69049d;

        /* JADX INFO: renamed from: e */
        public ScreenMetrics m61586e() {
            return new ScreenMetrics(this);
        }

        /* JADX INFO: renamed from: f */
        public Builder m61587f(int i3) {
            this.f69048c = i3;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m61588g(float f3) {
            this.f69049d = f3;
            return this;
        }

        /* JADX INFO: renamed from: h */
        public Builder m61589h(int i3) {
            this.f69047b = i3;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public Builder m61590i(int i3) {
            this.f69046a = i3;
            return this;
        }
    }

    private ScreenMetrics(Builder builder) {
        this.f69042a = builder.f69046a;
        this.f69043b = builder.f69047b;
        this.f69045d = builder.f69049d;
        this.f69044c = builder.f69048c;
    }

    /* JADX INFO: renamed from: a */
    public int m61578a() {
        return this.f69044c;
    }

    /* JADX INFO: renamed from: b */
    public float m61579b() {
        return this.f69045d;
    }

    /* JADX INFO: renamed from: c */
    public int m61580c() {
        return this.f69043b;
    }

    /* JADX INFO: renamed from: d */
    public int m61581d() {
        return this.f69042a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ScreenMetrics screenMetrics = (ScreenMetrics) obj;
        return this.f69042a == screenMetrics.f69042a && this.f69043b == screenMetrics.f69043b && this.f69044c == screenMetrics.f69044c && Float.compare(screenMetrics.f69045d, this.f69045d) == 0;
    }

    public int hashCode() {
        int i3 = ((((this.f69042a * 31) + this.f69043b) * 31) + this.f69044c) * 31;
        float f3 = this.f69045d;
        return i3 + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0);
    }

    public String toString() {
        return "ActivityMetrics{screenWidth=" + this.f69042a + ", screenHeight=" + this.f69043b + ", screenDensityDpi=" + this.f69044c + ", screenDensityFactor=" + this.f69045d + '}';
    }
}
