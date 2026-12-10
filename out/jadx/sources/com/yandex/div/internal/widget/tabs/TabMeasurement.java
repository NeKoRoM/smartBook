package com.yandex.div.internal.widget.tabs;

import android.os.Bundle;

/* JADX INFO: loaded from: classes13.dex */
class TabMeasurement {

    /* JADX INFO: renamed from: a */
    private final int f136245a;

    /* JADX INFO: renamed from: b */
    private int f136246b = -1;

    /* JADX INFO: renamed from: c */
    private int f136247c = -1;

    /* JADX INFO: renamed from: d */
    private int[] f136248d;

    /* JADX INFO: renamed from: e */
    private final TabMeasurementFunction f136249e;

    /* JADX INFO: loaded from: classes12.dex */
    interface TabMeasurementFunction {
        /* JADX INFO: renamed from: a */
        int mo124110a(int i3);
    }

    TabMeasurement(int i3, TabMeasurementFunction tabMeasurementFunction) {
        this.f136245a = i3;
        this.f136249e = tabMeasurementFunction;
        this.f136248d = new int[i3];
    }

    /* JADX INFO: renamed from: a */
    int m124105a() {
        if (this.f136246b < 0) {
            this.f136246b = this.f136249e.mo124110a(0);
        }
        return this.f136246b;
    }

    /* JADX INFO: renamed from: b */
    int m124106b() {
        if (this.f136247c < 0) {
            int iM124105a = m124105a();
            for (int i3 = 1; i3 < this.f136245a; i3++) {
                iM124105a = Math.max(iM124105a, this.f136249e.mo124110a(i3));
            }
            this.f136247c = iM124105a;
        }
        return this.f136247c;
    }

    /* JADX INFO: renamed from: c */
    int m124107c(int i3) {
        int i4 = this.f136245a;
        if (i4 == 0) {
            return 0;
        }
        if (i3 < 0) {
            return m124107c(0);
        }
        if (i3 >= i4) {
            return m124107c(i4);
        }
        int[] iArr = this.f136248d;
        if (iArr[i3] <= 0) {
            iArr[i3] = this.f136249e.mo124110a(i3);
        }
        return this.f136248d[i3];
    }

    /* JADX INFO: renamed from: d */
    void m124108d(Bundle bundle, int i3) {
        bundle.remove("FIRST_TAB_HEIGHT_PREFIX" + i3);
        bundle.remove("MAX_TAB_HEIGHT_PREFIX" + i3);
    }

    /* JADX INFO: renamed from: e */
    void m124109e(Bundle bundle, int i3) {
        this.f136246b = bundle.getInt("FIRST_TAB_HEIGHT_PREFIX" + i3, -1);
        this.f136247c = bundle.getInt("MAX_TAB_HEIGHT_PREFIX" + i3, -1);
    }
}
