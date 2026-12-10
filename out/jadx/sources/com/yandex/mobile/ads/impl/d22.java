package com.yandex.mobile.ads.impl;

import java.io.IOException;

/* JADX INFO: loaded from: classes11.dex */
final class d22 {

    /* JADX INFO: renamed from: d */
    private static final long[] f151271d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a */
    private final byte[] f151272a = new byte[8];

    /* JADX INFO: renamed from: b */
    private int f151273b;

    /* JADX INFO: renamed from: c */
    private int f151274c;

    /* JADX INFO: renamed from: a */
    public static int m135204a(int i3) {
        long j3;
        int i4 = 0;
        do {
            long[] jArr = f151271d;
            if (i4 >= 8) {
                return -1;
            }
            j3 = jArr[i4] & ((long) i3);
            i4++;
        } while (j3 == 0);
        return i4;
    }

    /* JADX INFO: renamed from: a */
    public static long m135205a(byte[] bArr, int i3, boolean z2) {
        long j3 = ((long) bArr[0]) & 255;
        if (z2) {
            j3 &= ~f151271d[i3 - 1];
        }
        for (int i4 = 1; i4 < i3; i4++) {
            j3 = (j3 << 8) | (((long) bArr[i4]) & 255);
        }
        return j3;
    }

    /* JADX INFO: renamed from: a */
    public final int m135206a() {
        return this.f151274c;
    }

    /* JADX INFO: renamed from: a */
    public final long m135207a(C21435cx c21435cx, boolean z2, boolean z3, int i3) throws IOException {
        if (this.f151273b == 0) {
            if (!c21435cx.mo135101a(this.f151272a, 0, 1, z2)) {
                return -1L;
            }
            int iM135204a = m135204a(this.f151272a[0] & 255);
            this.f151274c = iM135204a;
            if (iM135204a == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f151273b = 1;
        }
        int i4 = this.f151274c;
        if (i4 > i3) {
            this.f151273b = 0;
            return -2L;
        }
        if (i4 != 1) {
            c21435cx.mo135101a(this.f151272a, 1, i4 - 1, false);
        }
        this.f151273b = 0;
        return m135205a(this.f151272a, this.f151274c, z3);
    }

    /* JADX INFO: renamed from: b */
    public final void m135208b() {
        this.f151273b = 0;
        this.f151274c = 0;
    }
}
