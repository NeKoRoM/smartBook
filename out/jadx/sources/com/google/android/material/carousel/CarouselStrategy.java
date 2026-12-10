package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CarouselStrategy {

    /* JADX INFO: renamed from: a */
    private float f82705a;

    /* JADX INFO: renamed from: b */
    private float f82706b;

    /* JADX INFO: renamed from: a */
    static int[] m75538a(int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i3 = 0; i3 < length; i3++) {
            iArr2[i3] = iArr[i3] * 2;
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: b */
    static float m75539b(float f3, float f4, float f5) {
        return 1.0f - ((f3 - f5) / (f4 - f5));
    }

    /* JADX INFO: renamed from: c */
    public float m75540c() {
        return this.f82706b;
    }

    /* JADX INFO: renamed from: d */
    public float m75541d() {
        return this.f82705a;
    }

    /* JADX INFO: renamed from: e */
    void m75542e(Context context) {
        float fM75553h = this.f82705a;
        if (fM75553h <= 0.0f) {
            fM75553h = CarouselStrategyHelper.m75553h(context);
        }
        this.f82705a = fM75553h;
        float fM75552g = this.f82706b;
        if (fM75552g <= 0.0f) {
            fM75552g = CarouselStrategyHelper.m75552g(context);
        }
        this.f82706b = fM75552g;
    }

    /* JADX INFO: renamed from: f */
    boolean mo75543f() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    abstract KeylineState mo75544g(Carousel carousel, View view);

    /* JADX INFO: renamed from: h */
    boolean mo75545h(Carousel carousel, int i3) {
        return false;
    }
}
