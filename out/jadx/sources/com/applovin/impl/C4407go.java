package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.applovin.impl.go */
/* JADX INFO: loaded from: classes9.dex */
public class C4407go {

    /* JADX INFO: renamed from: a */
    private final C5018j f54769a;

    /* JADX INFO: renamed from: b */
    private Timer f54770b;

    /* JADX INFO: renamed from: c */
    private long f54771c;

    /* JADX INFO: renamed from: d */
    private long f54772d;

    /* JADX INFO: renamed from: e */
    private long f54773e;

    /* JADX INFO: renamed from: f */
    private boolean f54774f;

    /* JADX INFO: renamed from: g */
    private final Runnable f54775g;

    /* JADX INFO: renamed from: h */
    private long f54776h;

    /* JADX INFO: renamed from: i */
    private final Object f54777i = new Object();

    /* JADX INFO: renamed from: com.applovin.impl.go$a */
    /* JADX INFO: loaded from: classes10.dex */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                C4407go.this.f54775g.run();
                synchronized (C4407go.this.f54777i) {
                    try {
                        if (C4407go.this.f54774f) {
                            C4407go.this.f54771c = System.currentTimeMillis();
                            C4407go c4407go = C4407go.this;
                            c4407go.f54772d = c4407go.f54773e;
                        } else {
                            C4407go.this.f54770b = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    if (C4407go.this.f54769a != null) {
                        C4407go.this.f54769a.m52003I();
                        if (C5030n.m52216a()) {
                            C4407go.this.f54769a.m52003I().m52228a("Timer", "Encountered error while executing timed task", th2);
                        }
                        C4407go.this.f54769a.m51997D().m49517a("Timer", "executingTimedTask", th2);
                    }
                    synchronized (C4407go.this.f54777i) {
                        try {
                            if (C4407go.this.f54774f) {
                                C4407go.this.f54771c = System.currentTimeMillis();
                                C4407go c4407go2 = C4407go.this;
                                c4407go2.f54772d = c4407go2.f54773e;
                            } else {
                                C4407go.this.f54770b = null;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    synchronized (C4407go.this.f54777i) {
                        try {
                            if (C4407go.this.f54774f) {
                                C4407go.this.f54771c = System.currentTimeMillis();
                                C4407go c4407go3 = C4407go.this;
                                c4407go3.f54772d = c4407go3.f54773e;
                            } else {
                                C4407go.this.f54770b = null;
                            }
                            throw th4;
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                }
            }
        }
    }

    private C4407go(C5018j c5018j, Runnable runnable) {
        this.f54769a = c5018j;
        this.f54775g = runnable;
    }

    /* JADX INFO: renamed from: a */
    public static C4407go m48314a(long j3, C5018j c5018j, Runnable runnable) {
        return m48315a(j3, false, c5018j, runnable);
    }

    /* JADX INFO: renamed from: a */
    public static C4407go m48315a(long j3, boolean z2, C5018j c5018j, Runnable runnable) {
        if (j3 < 0) {
            throw new IllegalArgumentException("Cannot create a scheduled timer. Invalid fire time passed in: " + j3 + ".");
        }
        if (runnable == null) {
            throw new IllegalArgumentException("Cannot create a scheduled timer. Runnable is null.");
        }
        C4407go c4407go = new C4407go(c5018j, runnable);
        c4407go.f54771c = System.currentTimeMillis();
        c4407go.f54772d = j3;
        c4407go.f54774f = z2;
        c4407go.f54773e = j3;
        try {
            c4407go.f54770b = new Timer();
            c4407go.m48318a(c4407go.m48321b(), j3, z2, c4407go.f54773e);
        } catch (OutOfMemoryError e3) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52228a("Timer", "Failed to create timer due to OOM error", e3);
            }
        }
        return c4407go;
    }

    /* JADX INFO: renamed from: a */
    private void m48318a(TimerTask timerTask, long j3, boolean z2, long j4) {
        if (z2) {
            this.f54770b.schedule(timerTask, j3, j4);
        } else {
            this.f54770b.schedule(timerTask, j3);
        }
    }

    /* JADX INFO: renamed from: b */
    private TimerTask m48321b() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public void m48325a() {
        synchronized (this.f54777i) {
            Timer timer = this.f54770b;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.f54770b = null;
                } catch (Throwable th) {
                    try {
                        C5018j c5018j = this.f54769a;
                        if (c5018j != null) {
                            c5018j.m52003I();
                            if (C5030n.m52216a()) {
                                this.f54769a.m52003I();
                                if (C5030n.m52216a()) {
                                    this.f54769a.m52003I().m52228a("Timer", "Encountered error while cancelling timer", th);
                                }
                            }
                        }
                        this.f54770b = null;
                    } catch (Throwable th2) {
                        this.f54770b = null;
                        this.f54776h = 0L;
                        throw th2;
                    }
                }
                this.f54776h = 0L;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public long m48326c() {
        if (this.f54770b == null) {
            return this.f54772d - this.f54776h;
        }
        return this.f54772d - (System.currentTimeMillis() - this.f54771c);
    }

    /* JADX INFO: renamed from: d */
    public void m48327d() {
        synchronized (this.f54777i) {
            Timer timer = this.f54770b;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.f54776h = Math.max(1L, System.currentTimeMillis() - this.f54771c);
                    this.f54770b = null;
                } catch (Throwable th) {
                    try {
                        C5018j c5018j = this.f54769a;
                        if (c5018j != null) {
                            c5018j.m52003I();
                            if (C5030n.m52216a()) {
                                this.f54769a.m52003I();
                                if (C5030n.m52216a()) {
                                    this.f54769a.m52003I().m52228a("Timer", "Encountered error while pausing timer", th);
                                }
                            }
                        }
                        this.f54770b = null;
                    } catch (Throwable th2) {
                        this.f54770b = null;
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m48328e() {
        synchronized (this.f54777i) {
            long j3 = this.f54776h;
            if (j3 > 0) {
                try {
                    long j4 = this.f54772d - j3;
                    this.f54772d = j4;
                    if (j4 < 0) {
                        this.f54772d = 0L;
                    }
                    this.f54770b = new Timer();
                    m48318a(m48321b(), this.f54772d, this.f54774f, this.f54773e);
                    this.f54771c = System.currentTimeMillis();
                    this.f54776h = 0L;
                } catch (Throwable th) {
                    try {
                        C5018j c5018j = this.f54769a;
                        if (c5018j != null) {
                            c5018j.m52003I();
                            if (C5030n.m52216a()) {
                                this.f54769a.m52003I();
                                if (C5030n.m52216a()) {
                                    this.f54769a.m52003I().m52228a("Timer", "Encountered error while resuming timer", th);
                                }
                            }
                        }
                        this.f54776h = 0L;
                    } catch (Throwable th2) {
                        this.f54776h = 0L;
                        throw th2;
                    }
                }
            }
        }
    }
}
