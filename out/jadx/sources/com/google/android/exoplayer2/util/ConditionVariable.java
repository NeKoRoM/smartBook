package com.google.android.exoplayer2.util;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class ConditionVariable {

    /* JADX INFO: renamed from: a */
    private final Clock f80434a;

    /* JADX INFO: renamed from: b */
    private boolean f80435b;

    public ConditionVariable() {
        this(Clock.f80427a);
    }

    public ConditionVariable(Clock clock) {
        this.f80434a = clock;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m73626a() {
        while (!this.f80435b) {
            wait();
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized boolean m73627b(long j3) {
        try {
            if (j3 <= 0) {
                return this.f80435b;
            }
            long jElapsedRealtime = this.f80434a.elapsedRealtime();
            long j4 = j3 + jElapsedRealtime;
            if (j4 < jElapsedRealtime) {
                m73626a();
            } else {
                while (!this.f80435b && jElapsedRealtime < j4) {
                    wait(j4 - jElapsedRealtime);
                    jElapsedRealtime = this.f80434a.elapsedRealtime();
                }
            }
            return this.f80435b;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m73628c() {
        boolean z2 = false;
        while (!this.f80435b) {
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

    /* JADX INFO: renamed from: d */
    public synchronized boolean m73629d() {
        boolean z2;
        z2 = this.f80435b;
        this.f80435b = false;
        return z2;
    }

    /* JADX INFO: renamed from: e */
    public synchronized boolean m73630e() {
        return this.f80435b;
    }

    /* JADX INFO: renamed from: f */
    public synchronized boolean m73631f() {
        if (this.f80435b) {
            return false;
        }
        this.f80435b = true;
        notifyAll();
        return true;
    }
}
