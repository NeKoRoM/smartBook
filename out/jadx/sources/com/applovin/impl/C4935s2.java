package com.applovin.impl;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.applovin.impl.s2 */
/* JADX INFO: loaded from: classes12.dex */
final class C4935s2 {

    /* JADX INFO: renamed from: a */
    private long f57923a;

    /* JADX INFO: renamed from: b */
    private long f57924b;

    /* JADX INFO: renamed from: c */
    private boolean f57925c;

    C4935s2() {
    }

    /* JADX INFO: renamed from: a */
    private long m51396a(long j3) {
        return this.f57923a + Math.max(0L, ((this.f57924b - 529) * 1000000) / j3);
    }

    /* JADX INFO: renamed from: a */
    public long m51397a(C4318e9 c4318e9) {
        return m51396a(c4318e9.f54128A);
    }

    /* JADX INFO: renamed from: a */
    public long m51398a(C4318e9 c4318e9, C4784o5 c4784o5) {
        if (this.f57924b == 0) {
            this.f57923a = c4784o5.f57080f;
        }
        if (this.f57925c) {
            return c4784o5.f57080f;
        }
        ByteBuffer byteBuffer = (ByteBuffer) AbstractC4198b1.m46363a(c4784o5.f57078c);
        int i3 = 0;
        for (int i4 = 0; i4 < 4; i4++) {
            i3 = (i3 << 8) | (byteBuffer.get(i4) & 255);
        }
        int iM52506d = AbstractC5093sf.m52506d(i3);
        if (iM52506d != -1) {
            long jM51396a = m51396a(c4318e9.f54128A);
            this.f57924b += (long) iM52506d;
            return jM51396a;
        }
        this.f57925c = true;
        this.f57924b = 0L;
        this.f57923a = c4784o5.f57080f;
        AbstractC4791oc.m50452d("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
        return c4784o5.f57080f;
    }

    /* JADX INFO: renamed from: a */
    public void m51399a() {
        this.f57923a = 0L;
        this.f57924b = 0L;
        this.f57925c = false;
    }
}
