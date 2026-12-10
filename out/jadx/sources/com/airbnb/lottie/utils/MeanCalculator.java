package com.airbnb.lottie.utils;

/* JADX INFO: loaded from: classes10.dex */
public class MeanCalculator {

    /* JADX INFO: renamed from: a */
    private float f51814a;

    /* JADX INFO: renamed from: b */
    private int f51815b;

    /* JADX INFO: renamed from: a */
    public void m44334a(float f3) {
        float f4 = this.f51814a + f3;
        this.f51814a = f4;
        int i3 = this.f51815b + 1;
        this.f51815b = i3;
        if (i3 == Integer.MAX_VALUE) {
            this.f51814a = f4 / 2.0f;
            this.f51815b = i3 / 2;
        }
    }
}
