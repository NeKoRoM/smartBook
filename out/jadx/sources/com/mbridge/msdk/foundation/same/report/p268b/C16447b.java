package com.mbridge.msdk.foundation.same.report.p268b;

import android.annotation.TargetApi;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.b.b */
/* JADX INFO: loaded from: classes7.dex */
public class C16447b extends Thread {

    /* JADX INFO: renamed from: a */
    private static volatile C16447b f123323a;

    /* JADX INFO: renamed from: b */
    private final Handler f123324b;

    /* JADX INFO: renamed from: c */
    private volatile a f123325c;

    /* JADX INFO: renamed from: d */
    private InterfaceC16446a f123326d;

    /* JADX INFO: renamed from: e */
    private int f123327e;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.b.b$a */
    /* JADX INFO: loaded from: classes4.dex */
    private class a implements Runnable {

        /* JADX INFO: renamed from: b */
        private long f123329b;

        /* JADX INFO: renamed from: c */
        private boolean f123330c;

        /* JADX INFO: renamed from: d */
        private long f123331d;

        private a() {
            this.f123329b = SystemClock.uptimeMillis();
        }

        /* JADX INFO: renamed from: a */
        final boolean m112641a() {
            return !this.f123330c || this.f123329b - this.f123331d >= ((long) C16447b.this.f123327e);
        }

        /* JADX INFO: renamed from: b */
        final void m112642b() {
            this.f123330c = false;
            this.f123331d = SystemClock.uptimeMillis();
            C16447b.this.f123324b.postAtFrontOfQueue(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (C16447b.this) {
                this.f123330c = true;
                this.f123329b = SystemClock.uptimeMillis();
            }
        }
    }

    private C16447b() {
        super("AnrMonitor-Thread");
        this.f123324b = new Handler(Looper.getMainLooper());
        this.f123327e = 5000;
    }

    /* JADX INFO: renamed from: a */
    public static C16447b m112637a() {
        if (f123323a == null) {
            synchronized (C16447b.class) {
                try {
                    if (f123323a == null) {
                        f123323a = new C16447b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f123323a;
    }

    /* JADX INFO: renamed from: a */
    public final C16447b m112639a(int i3, InterfaceC16446a interfaceC16446a) {
        this.f123327e = i3;
        this.f123326d = interfaceC16446a;
        return this;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0025 */
    @Override // java.lang.Thread, java.lang.Runnable
    @TargetApi(16)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        Process.setThreadPriority(10);
        while (true) {
            if (isInterrupted() || !(this.f123325c == null || this.f123325c.f123330c)) {
                try {
                    Thread.sleep(this.f123327e);
                } catch (Exception unused) {
                }
            } else {
                synchronized (this) {
                    if (this.f123325c == null) {
                        this.f123325c = new a();
                    }
                    this.f123325c.m112642b();
                    long jUptimeMillis = this.f123327e;
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    while (jUptimeMillis > 0) {
                        try {
                            wait(jUptimeMillis);
                        } catch (InterruptedException e3) {
                            Log.w("AnrMonitor", e3.toString());
                        }
                        jUptimeMillis = ((long) this.f123327e) - (SystemClock.uptimeMillis() - jUptimeMillis2);
                    }
                    if (!this.f123325c.m112641a()) {
                        InterfaceC16446a interfaceC16446a = this.f123326d;
                        if (interfaceC16446a != null) {
                            interfaceC16446a.mo112634a();
                        }
                    } else if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger() && this.f123326d != null) {
                        StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                        this.f123326d.mo112635a(C16448c.m112644a(stackTrace), stackTrace);
                    }
                }
            }
        }
    }
}
