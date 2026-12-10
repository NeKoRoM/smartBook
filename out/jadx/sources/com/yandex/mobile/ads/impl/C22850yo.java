package com.yandex.mobile.ads.impl;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yo */
/* JADX INFO: loaded from: classes14.dex */
public final class C22850yo {

    /* JADX INFO: renamed from: a */
    private boolean f161500a;

    public C22850yo() {
        this(0);
    }

    public C22850yo(int i3) {
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m143282a() throws InterruptedException {
        while (!this.f161500a) {
            wait();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m143283a(long j3) throws InterruptedException {
        try {
            if (j3 <= 0) {
                return this.f161500a;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j4 = j3 + jElapsedRealtime;
            if (j4 < jElapsedRealtime) {
                m143282a();
            } else {
                while (!this.f161500a && jElapsedRealtime < j4) {
                    wait(j4 - jElapsedRealtime);
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                }
            }
            return this.f161500a;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m143284b() {
        boolean z2 = false;
        while (!this.f161500a) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z2 = true;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m143285c() {
        this.f161500a = false;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized boolean m143286d() {
        return this.f161500a;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized boolean m143287e() {
        if (this.f161500a) {
            return false;
        }
        this.f161500a = true;
        notifyAll();
        return true;
    }
}
