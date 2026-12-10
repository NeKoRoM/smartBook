package com.google.firebase.perf.metrics;

import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes4.dex */
public class FrameMetricsCalculator {

    /* JADX INFO: loaded from: classes11.dex */
    public static class PerfFrameMetrics {

        /* JADX INFO: renamed from: a */
        int f91514a;

        /* JADX INFO: renamed from: b */
        int f91515b;

        /* JADX INFO: renamed from: c */
        int f91516c;

        public PerfFrameMetrics(int i3, int i4, int i5) {
            this.f91514a = i3;
            this.f91515b = i4;
            this.f91516c = i5;
        }

        /* JADX INFO: renamed from: a */
        public PerfFrameMetrics m85818a(PerfFrameMetrics perfFrameMetrics) {
            return new PerfFrameMetrics(this.f91514a - perfFrameMetrics.m85821d(), this.f91515b - perfFrameMetrics.m85820c(), this.f91516c - perfFrameMetrics.m85819b());
        }

        /* JADX INFO: renamed from: b */
        public int m85819b() {
            return this.f91516c;
        }

        /* JADX INFO: renamed from: c */
        public int m85820c() {
            return this.f91515b;
        }

        /* JADX INFO: renamed from: d */
        public int m85821d() {
            return this.f91514a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static PerfFrameMetrics m85817a(SparseIntArray[] sparseIntArrayArr) {
        int i3;
        int i4;
        SparseIntArray sparseIntArray;
        int i5 = 0;
        if (sparseIntArrayArr == null || (sparseIntArray = sparseIntArrayArr[0]) == null) {
            i3 = 0;
            i4 = 0;
        } else {
            int i6 = 0;
            i3 = 0;
            i4 = 0;
            while (i5 < sparseIntArray.size()) {
                int iKeyAt = sparseIntArray.keyAt(i5);
                int iValueAt = sparseIntArray.valueAt(i5);
                i6 += iValueAt;
                if (iKeyAt > 700) {
                    i4 += iValueAt;
                }
                if (iKeyAt > 16) {
                    i3 += iValueAt;
                }
                i5++;
            }
            i5 = i6;
        }
        return new PerfFrameMetrics(i5, i3, i4);
    }
}
