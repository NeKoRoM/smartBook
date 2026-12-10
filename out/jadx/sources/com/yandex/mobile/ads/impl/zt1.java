package com.yandex.mobile.ads.impl;

import java.io.IOException;

/* JADX INFO: loaded from: classes14.dex */
final class zt1 {

    /* JADX INFO: renamed from: a */
    private final ca1 f162020a = new ca1(8);

    /* JADX INFO: renamed from: b */
    private int f162021b;

    /* JADX INFO: renamed from: a */
    private long m143621a(C21435cx c21435cx) throws IOException {
        int i3 = 0;
        c21435cx.mo135105b(this.f162020a.m134762c(), 0, 1, false);
        int i4 = this.f162020a.m134762c()[0] & 255;
        if (i4 == 0) {
            return Long.MIN_VALUE;
        }
        int i5 = 128;
        int i6 = 0;
        while ((i4 & i5) == 0) {
            i5 >>= 1;
            i6++;
        }
        int i7 = i4 & (~i5);
        c21435cx.mo135105b(this.f162020a.m134762c(), 1, i6, false);
        while (i3 < i6) {
            i3++;
            i7 = (this.f162020a.m134762c()[i3] & 255) + (i7 << 8);
        }
        this.f162021b = i6 + 1 + this.f162021b;
        return i7;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m143622b(C21435cx c21435cx) throws IOException {
        long jMo135102b = c21435cx.mo135102b();
        long j3 = 1024;
        if (jMo135102b != -1 && jMo135102b <= 1024) {
            j3 = jMo135102b;
        }
        int i3 = (int) j3;
        c21435cx.mo135105b(this.f162020a.m134762c(), 0, 4, false);
        long jM134784v = this.f162020a.m134784v();
        this.f162021b = 4;
        while (jM134784v != 440786851) {
            int i4 = this.f162021b + 1;
            this.f162021b = i4;
            if (i4 == i3) {
                return false;
            }
            c21435cx.mo135105b(this.f162020a.m134762c(), 0, 1, false);
            jM134784v = ((jM134784v << 8) & (-256)) | ((long) (this.f162020a.m134762c()[0] & 255));
        }
        long jM143621a = m143621a(c21435cx);
        long j4 = this.f162021b;
        if (jM143621a == Long.MIN_VALUE) {
            return false;
        }
        if (jMo135102b != -1 && j4 + jM143621a >= jMo135102b) {
            return false;
        }
        while (true) {
            long j5 = this.f162021b;
            long j6 = j4 + jM143621a;
            if (j5 >= j6) {
                return j5 == j6;
            }
            if (m143621a(c21435cx) == Long.MIN_VALUE) {
                return false;
            }
            long jM143621a2 = m143621a(c21435cx);
            if (jM143621a2 < 0 || jM143621a2 > 2147483647L) {
                return false;
            }
            if (jM143621a2 != 0) {
                int i5 = (int) jM143621a2;
                c21435cx.m135100a(false, i5);
                this.f162021b += i5;
            }
        }
    }
}
