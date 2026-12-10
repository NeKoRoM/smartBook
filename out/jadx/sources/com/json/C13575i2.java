package com.json;

import com.json.lifecycle.C13703b;
import com.json.mediationsdk.logger.IronLog;
import java.util.Timer;
import java.util.TimerTask;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.i2 */
/* JADX INFO: loaded from: classes2.dex */
public class C13575i2 {

    /* JADX INFO: renamed from: a */
    private final C13501g2 f100621a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC14256xk f100622b;

    /* JADX INFO: renamed from: c */
    private final C13915pk f100623c = m95289c();

    /* JADX INFO: renamed from: d */
    private Timer f100624d;

    /* JADX INFO: renamed from: com.ironsource.i2$a */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C13575i2.this.f100622b.mo95042a();
        }
    }

    /* JADX INFO: renamed from: com.ironsource.i2$b */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C13575i2.this.f100622b.mo95042a();
        }
    }

    public C13575i2(C13501g2 c13501g2, @NotNull InterfaceC14256xk interfaceC14256xk) {
        this.f100621a = c13501g2;
        this.f100622b = interfaceC14256xk;
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m95288b(long j3) {
        m95290j();
        Timer timer = new Timer();
        this.f100624d = timer;
        timer.schedule(new b(), j3);
    }

    /* JADX INFO: renamed from: c */
    private C13915pk m95289c() {
        return new C13915pk(new a(), C13703b.m95887d(), new C13850nt());
    }

    /* JADX INFO: renamed from: j */
    private synchronized void m95290j() {
        Timer timer = this.f100624d;
        if (timer != null) {
            timer.cancel();
            this.f100624d = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m95291a() {
        if (this.f100621a.m94770a() == C13501g2.a.MANUAL_WITH_AUTOMATIC_RELOAD) {
            IronLog.INTERNAL.verbose();
            m95299i();
        }
    }

    /* JADX INFO: renamed from: a */
    protected void m95292a(long j3) {
        C13915pk c13915pk = this.f100623c;
        if (c13915pk != null) {
            c13915pk.m97478a(j3);
        }
    }

    /* JADX INFO: renamed from: b */
    protected C13501g2 m95293b() {
        return this.f100621a;
    }

    /* JADX INFO: renamed from: d */
    protected boolean m95294d() {
        return this.f100621a.m94772c() > 0;
    }

    /* JADX INFO: renamed from: e */
    public void m95295e() {
        if (this.f100621a.m94774e()) {
            IronLog.INTERNAL.verbose();
            m95288b(this.f100621a.m94772c());
        }
    }

    /* JADX INFO: renamed from: f */
    public void m95296f() {
        if (this.f100621a.m94770a() == C13501g2.a.AUTOMATIC_LOAD_AFTER_CLOSE) {
            IronLog.INTERNAL.verbose();
            m95288b(this.f100621a.m94773d());
        }
    }

    /* JADX INFO: renamed from: g */
    public void m95297g() {
        if (this.f100621a.m94774e()) {
            IronLog.INTERNAL.verbose();
            m95288b(0L);
        }
    }

    /* JADX INFO: renamed from: h */
    public void m95298h() {
        if (this.f100621a.m94770a() != C13501g2.a.AUTOMATIC_LOAD_WHILE_SHOW || this.f100621a.m94773d() < 0) {
            return;
        }
        IronLog.INTERNAL.verbose();
        m95288b(this.f100621a.m94773d());
    }

    /* JADX INFO: renamed from: i */
    protected void m95299i() {
        C13915pk c13915pk = this.f100623c;
        if (c13915pk != null) {
            c13915pk.m97479b();
        }
    }

    /* JADX INFO: renamed from: k */
    public void m95300k() {
        if (this.f100621a.m94770a() != C13501g2.a.MANUAL_WITH_AUTOMATIC_RELOAD || this.f100621a.m94771b() <= 0) {
            return;
        }
        IronLog.INTERNAL.verbose();
        m95292a(this.f100621a.m94771b());
    }
}
