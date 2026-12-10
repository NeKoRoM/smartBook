package com.airbnb.lottie.value;

/* JADX INFO: loaded from: classes5.dex */
public class ScaleXY {

    /* JADX INFO: renamed from: a */
    private float f51855a;

    /* JADX INFO: renamed from: b */
    private float f51856b;

    public ScaleXY() {
        this(1.0f, 1.0f);
    }

    public ScaleXY(float f3, float f4) {
        this.f51855a = f3;
        this.f51856b = f4;
    }

    /* JADX INFO: renamed from: a */
    public boolean m44394a(float f3, float f4) {
        return this.f51855a == f3 && this.f51856b == f4;
    }

    /* JADX INFO: renamed from: b */
    public float m44395b() {
        return this.f51855a;
    }

    /* JADX INFO: renamed from: c */
    public float m44396c() {
        return this.f51856b;
    }

    /* JADX INFO: renamed from: d */
    public void m44397d(float f3, float f4) {
        this.f51855a = f3;
        this.f51856b = f4;
    }

    public String toString() {
        return m44395b() + "x" + m44396c();
    }
}
