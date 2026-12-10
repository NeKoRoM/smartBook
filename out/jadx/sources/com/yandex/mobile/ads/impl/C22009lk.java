package com.yandex.mobile.ads.impl;

import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lk */
/* JADX INFO: loaded from: classes2.dex */
final class C22009lk {

    /* JADX INFO: renamed from: a */
    private long f155163a;

    /* JADX INFO: renamed from: b */
    private long f155164b;

    /* JADX INFO: renamed from: c */
    private boolean f155165c;

    C22009lk() {
    }

    /* JADX INFO: renamed from: a */
    public final long m138611a(k80 k80Var) {
        return Math.max(0L, ((this.f155164b - 529) * 1000000) / k80Var.f154437A) + this.f155163a;
    }

    /* JADX INFO: renamed from: a */
    public final long m138612a(k80 k80Var, C21434cw c21434cw) {
        if (this.f155164b == 0) {
            this.f155163a = c21434cw.f151163f;
        }
        if (this.f155165c) {
            return c21434cw.f151163f;
        }
        ByteBuffer byteBuffer = c21434cw.f151161d;
        byteBuffer.getClass();
        int i3 = 0;
        for (int i4 = 0; i4 < 4; i4++) {
            i3 = (i3 << 8) | (byteBuffer.get(i4) & 255);
        }
        int iM136016b = ex0.m136016b(i3);
        if (iM136016b == -1) {
            this.f155165c = true;
            this.f155164b = 0L;
            this.f155163a = c21434cw.f151163f;
            oo0.m139506d("C2Mp3TimestampTracker", "MPEG audio header is invalid.");
            return c21434cw.f151163f;
        }
        long jMax = Math.max(0L, ((this.f155164b - 529) * 1000000) / k80Var.f154437A) + this.f155163a;
        this.f155164b += (long) iM136016b;
        return jMax;
    }

    /* JADX INFO: renamed from: a */
    public final void m138613a() {
        this.f155163a = 0L;
        this.f155164b = 0L;
        this.f155165c = false;
    }
}
