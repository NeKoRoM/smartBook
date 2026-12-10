package com.dynatrace.android.agent;

import com.dynatrace.android.agent.util.Utility;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes11.dex */
public final class ConnectionAttemptMonitor {

    /* JADX INFO: renamed from: h */
    private static final String f68409h = Global.f68522a + "ConnectionAttemptMonitor";

    /* JADX INFO: renamed from: a */
    private long f68410a;

    /* JADX INFO: renamed from: b */
    private long f68411b;

    /* JADX INFO: renamed from: c */
    private Timer f68412c;

    /* JADX INFO: renamed from: d */
    private boolean f68413d;

    /* JADX INFO: renamed from: e */
    private boolean f68414e;

    /* JADX INFO: renamed from: f */
    private AtomicBoolean f68415f;

    /* JADX INFO: renamed from: g */
    private Date f68416g;

    private class AttemptTimer extends TimerTask {
        private AttemptTimer() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            synchronized (ConnectionAttemptMonitor.this) {
                ConnectionAttemptMonitor.this.f68415f.set(true);
                ConnectionAttemptMonitor connectionAttemptMonitor = ConnectionAttemptMonitor.this;
                connectionAttemptMonitor.m60940k(connectionAttemptMonitor.m60932d());
            }
        }
    }

    ConnectionAttemptMonitor(int i3) {
        if (i3 < 1) {
            throw new IllegalArgumentException("Connection attempts must be greater than zero");
        }
        this.f68410a = i3 + 1;
        this.f68415f = new AtomicBoolean(true);
        this.f68411b = 0L;
        m60940k(m60932d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public Date m60932d() {
        Date date = new Date(TimeLineProvider.m61057a() + this.f68411b);
        long j3 = this.f68410a - 1;
        this.f68410a = j3;
        if (j3 > 0) {
            this.f68411b = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
            return date;
        }
        if (j3 == 0) {
            this.f68411b = 0L;
        } else {
            long j4 = this.f68411b;
            if (j4 == 1920000) {
                this.f68411b = 3420000L;
                return date;
            }
            if (j4 != 3420000 && j4 > 0) {
                this.f68411b = j4 * 2;
                return date;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    synchronized void m60933c() {
        Timer timer = this.f68412c;
        if (timer != null) {
            timer.cancel();
            this.f68412c.purge();
            this.f68412c = null;
        }
    }

    /* JADX INFO: renamed from: e */
    boolean m60934e() {
        return this.f68415f.getAndSet(false);
    }

    /* JADX INFO: renamed from: f */
    synchronized boolean m60935f() {
        if (this.f68415f.get()) {
            return true;
        }
        return this.f68414e || this.f68412c != null || (this.f68410a > 0 && this.f68411b < 3420000);
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m60936g(boolean z2, boolean z3) {
        try {
            this.f68414e = z2;
            this.f68415f.set(false);
            if (z2) {
                if (Global.f68523b) {
                    Utility.m61509r(f68409h, "Connection ok notification");
                }
                this.f68413d = true;
                this.f68410a = -1L;
                this.f68411b = 0L;
                m60933c();
            } else {
                if (Global.f68523b) {
                    Utility.m61509r(f68409h, "No connection notification");
                }
                if (this.f68413d && this.f68412c == null && this.f68411b == 0) {
                    this.f68411b = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
                    m60940k(m60932d());
                } else if (z3 && this.f68412c == null) {
                    m60940k(m60932d());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    public synchronized void m60937h(int i3) {
        try {
            this.f68414e = false;
            this.f68415f.set(false);
            if (this.f68413d && this.f68412c == null && this.f68411b == 0) {
                this.f68411b = ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
            }
            if (this.f68412c != null || m60932d() != null) {
                m60940k(new Date(TimeLineProvider.m61057a() + ((long) (i3 * 1000))));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    boolean m60938i() {
        return this.f68413d && !this.f68414e && this.f68411b > 0;
    }

    /* JADX INFO: renamed from: j */
    protected synchronized void m60939j() {
        m60940k(this.f68416g);
    }

    /* JADX INFO: renamed from: k */
    synchronized void m60940k(Date date) {
        m60933c();
        this.f68416g = date;
        if (date != null) {
            String str = f68409h;
            Timer timer = new Timer(str);
            this.f68412c = timer;
            try {
                timer.schedule(new AttemptTimer(), this.f68416g);
                if (Global.f68523b) {
                    Utility.m61509r(str, "Connection attempt is scheduled for " + this.f68416g);
                }
            } catch (Exception e3) {
                if (Global.f68523b) {
                    Utility.m61509r(f68409h, "Failed to schedule a connection attempt ... " + e3.toString());
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public synchronized void m60941l() {
        try {
            this.f68414e = false;
            this.f68415f.set(false);
            if (Global.f68523b) {
                Utility.m61509r(f68409h, "Connection stop notification");
            }
            m60933c();
        } catch (Throwable th) {
            throw th;
        }
    }
}
