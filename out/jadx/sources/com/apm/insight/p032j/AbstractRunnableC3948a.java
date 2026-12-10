package com.apm.insight.p032j;

import android.os.Handler;

/* JADX INFO: renamed from: com.apm.insight.j.a */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractRunnableC3948a implements Runnable {

    /* JADX INFO: renamed from: a */
    private Handler f52142a;

    /* JADX INFO: renamed from: b */
    private final long f52143b;

    /* JADX INFO: renamed from: c */
    private final long f52144c;

    AbstractRunnableC3948a(Handler handler, long j3, long j4) {
        this.f52142a = handler;
        this.f52143b = j3;
        this.f52144c = j4;
    }

    /* JADX INFO: renamed from: a */
    void m44776a() {
        long jM44778b = m44778b();
        Handler handler = this.f52142a;
        if (jM44778b > 0) {
            handler.postDelayed(this, m44778b());
        } else {
            handler.post(this);
        }
    }

    /* JADX INFO: renamed from: a */
    void m44777a(long j3) {
        if (j3 > 0) {
            this.f52142a.postDelayed(this, j3);
        } else {
            this.f52142a.post(this);
        }
    }

    /* JADX INFO: renamed from: b */
    long m44778b() {
        return this.f52143b;
    }

    /* JADX INFO: renamed from: c */
    long m44779c() {
        return this.f52144c;
    }
}
