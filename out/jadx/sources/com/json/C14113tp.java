package com.json;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.ironsource.tp */
/* JADX INFO: loaded from: classes11.dex */
public class C14113tp {

    /* JADX INFO: renamed from: a */
    private C13541h5 f103715a;

    /* JADX INFO: renamed from: b */
    private InterfaceC14150up f103716b;

    /* JADX INFO: renamed from: c */
    private Timer f103717c = null;

    /* JADX INFO: renamed from: com.ironsource.tp$a */
    /* JADX INFO: loaded from: classes13.dex */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C14113tp.this.f103716b.mo96709a();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.tp$b */
    /* JADX INFO: loaded from: classes7.dex */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C14113tp.this.f103716b.mo96709a();
        }
    }

    public C14113tp(C13541h5 c13541h5, InterfaceC14150up interfaceC14150up) {
        this.f103715a = c13541h5;
        this.f103716b = interfaceC14150up;
    }

    /* JADX INFO: renamed from: d */
    private void m98448d() {
        Timer timer = this.f103717c;
        if (timer != null) {
            timer.cancel();
            this.f103717c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m98449a() {
        m98448d();
        Timer timer = new Timer();
        this.f103717c = timer;
        timer.schedule(new b(), this.f103715a.m94981b());
    }

    /* JADX INFO: renamed from: b */
    public void m98450b() {
        synchronized (this) {
            m98448d();
        }
        this.f103716b.mo96709a();
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m98451c() {
        m98448d();
        Timer timer = new Timer();
        this.f103717c = timer;
        timer.schedule(new a(), this.f103715a.m94989j());
    }
}
