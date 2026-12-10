package com.json;

import com.json.lifecycle.C13703b;
import java.util.Calendar;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.ironsource.qk */
/* JADX INFO: loaded from: classes5.dex */
public class C13952qk implements InterfaceC13592ij {

    /* JADX INFO: renamed from: b */
    private Timer f102706b;

    /* JADX INFO: renamed from: e */
    private long f102709e;

    /* JADX INFO: renamed from: f */
    private Runnable f102710f;

    /* JADX INFO: renamed from: a */
    private String f102705a = "INTERNAL";

    /* JADX INFO: renamed from: c */
    private boolean f102707c = false;

    /* JADX INFO: renamed from: d */
    private Long f102708d = null;

    /* JADX INFO: renamed from: com.ironsource.qk$a */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C13952qk.this.f102710f.run();
        }
    }

    public C13952qk(long j3, Runnable runnable, boolean z2) {
        this.f102709e = j3;
        this.f102710f = runnable;
        if (z2) {
            m97641g();
        }
    }

    /* JADX INFO: renamed from: f */
    private synchronized void m97638f() {
        Timer timer = this.f102706b;
        if (timer != null) {
            timer.cancel();
            this.f102706b = null;
        }
    }

    /* JADX INFO: renamed from: h */
    private synchronized void m97639h() {
        if (this.f102706b == null) {
            Timer timer = new Timer();
            this.f102706b = timer;
            timer.schedule(new a(), this.f102709e);
            Calendar.getInstance().setTimeInMillis(this.f102708d.longValue());
        }
    }

    @Override // com.json.InterfaceC13592ij
    /* JADX INFO: renamed from: a */
    public void mo95361a() {
    }

    @Override // com.json.InterfaceC13592ij
    /* JADX INFO: renamed from: b */
    public void mo95362b() {
        if (this.f102706b != null) {
            m97638f();
        }
    }

    @Override // com.json.InterfaceC13592ij
    /* JADX INFO: renamed from: c */
    public void mo95363c() {
        Long l2;
        if (this.f102706b == null && (l2 = this.f102708d) != null) {
            long jLongValue = l2.longValue() - System.currentTimeMillis();
            this.f102709e = jLongValue;
            if (jLongValue > 0) {
                m97639h();
            } else {
                m97640e();
                this.f102710f.run();
            }
        }
    }

    @Override // com.json.InterfaceC13592ij
    /* JADX INFO: renamed from: d */
    public void mo95364d() {
    }

    /* JADX INFO: renamed from: e */
    public void m97640e() {
        m97638f();
        this.f102707c = false;
        this.f102708d = null;
        C13703b.m95887d().m95899b(this);
    }

    /* JADX INFO: renamed from: g */
    public void m97641g() {
        if (this.f102707c) {
            return;
        }
        this.f102707c = true;
        C13703b.m95887d().m95897a(this);
        this.f102708d = Long.valueOf(System.currentTimeMillis() + this.f102709e);
        if (C13703b.m95887d().m95903e()) {
            return;
        }
        m97639h();
    }
}
