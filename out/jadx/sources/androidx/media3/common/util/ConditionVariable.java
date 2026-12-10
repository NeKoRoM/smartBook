package androidx.media3.common.util;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public class ConditionVariable {

    /* JADX INFO: renamed from: a */
    private final Clock f39847a;

    /* JADX INFO: renamed from: b */
    private boolean f39848b;

    public ConditionVariable() {
        this(Clock.f39840a);
    }

    public ConditionVariable(Clock clock) {
        this.f39847a = clock;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m32680a() {
        while (!this.f39848b) {
            wait();
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized boolean m32681b(long j3) {
        try {
            if (j3 <= 0) {
                return this.f39848b;
            }
            long jElapsedRealtime = this.f39847a.elapsedRealtime();
            long j4 = j3 + jElapsedRealtime;
            if (j4 < jElapsedRealtime) {
                m32680a();
            } else {
                while (!this.f39848b && jElapsedRealtime < j4) {
                    wait(j4 - jElapsedRealtime);
                    jElapsedRealtime = this.f39847a.elapsedRealtime();
                }
            }
            return this.f39848b;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m32682c() {
        boolean z2 = false;
        while (!this.f39848b) {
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
    public synchronized boolean m32683d() {
        boolean z2;
        z2 = this.f39848b;
        this.f39848b = false;
        return z2;
    }

    /* JADX INFO: renamed from: e */
    public synchronized boolean m32684e() {
        return this.f39848b;
    }

    /* JADX INFO: renamed from: f */
    public synchronized boolean m32685f() {
        if (this.f39848b) {
            return false;
        }
        this.f39848b = true;
        notifyAll();
        return true;
    }
}
