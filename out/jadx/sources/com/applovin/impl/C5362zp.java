package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.zp */
/* JADX INFO: loaded from: classes10.dex */
final class C5362zp {

    /* JADX INFO: renamed from: d */
    private static final long[] f60947d = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: a */
    private final byte[] f60948a = new byte[8];

    /* JADX INFO: renamed from: b */
    private int f60949b;

    /* JADX INFO: renamed from: c */
    private int f60950c;

    /* JADX INFO: renamed from: a */
    public static int m54528a(int i3) {
        long j3;
        int i4 = 0;
        do {
            long[] jArr = f60947d;
            if (i4 >= jArr.length) {
                return -1;
            }
            j3 = jArr[i4] & ((long) i3);
            i4++;
        } while (j3 == 0);
        return i4;
    }

    /* JADX INFO: renamed from: a */
    public static long m54529a(byte[] bArr, int i3, boolean z2) {
        long j3 = ((long) bArr[0]) & 255;
        if (z2) {
            j3 &= ~f60947d[i3 - 1];
        }
        for (int i4 = 1; i4 < i3; i4++) {
            j3 = (j3 << 8) | (((long) bArr[i4]) & 255);
        }
        return j3;
    }

    /* JADX INFO: renamed from: a */
    public int m54530a() {
        return this.f60950c;
    }

    /* JADX INFO: renamed from: a */
    public long m54531a(InterfaceC4538k8 interfaceC4538k8, boolean z2, boolean z3, int i3) {
        if (this.f60949b == 0) {
            if (!interfaceC4538k8.mo45804a(this.f60948a, 0, 1, z2)) {
                return -1L;
            }
            int iM54528a = m54528a(this.f60948a[0] & 255);
            this.f60950c = iM54528a;
            if (iM54528a == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f60949b = 1;
        }
        int i4 = this.f60950c;
        if (i4 > i3) {
            this.f60949b = 0;
            return -2L;
        }
        if (i4 != 1) {
            interfaceC4538k8.mo45813d(this.f60948a, 1, i4 - 1);
        }
        this.f60949b = 0;
        return m54529a(this.f60948a, this.f60950c, z3);
    }

    /* JADX INFO: renamed from: b */
    public void m54532b() {
        this.f60949b = 0;
        this.f60950c = 0;
    }
}
