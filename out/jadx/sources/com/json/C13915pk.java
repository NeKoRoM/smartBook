package com.json;

import android.util.Log;
import com.json.lifecycle.C13703b;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.ironsource.pk */
/* JADX INFO: loaded from: classes5.dex */
public class C13915pk {

    /* JADX INFO: renamed from: g */
    private static final String f102524g = "pk";

    /* JADX INFO: renamed from: a */
    private final C13703b f102525a;

    /* JADX INFO: renamed from: b */
    private final Runnable f102526b;

    /* JADX INFO: renamed from: c */
    private final C13850nt f102527c;

    /* JADX INFO: renamed from: e */
    private Timer f102529e;

    /* JADX INFO: renamed from: d */
    private final Object f102528d = new Object();

    /* JADX INFO: renamed from: f */
    private final InterfaceC13592ij f102530f = new a();

    /* JADX INFO: renamed from: com.ironsource.pk$a */
    /* JADX INFO: loaded from: classes10.dex */
    class a implements InterfaceC13592ij {
        a() {
        }

        @Override // com.json.InterfaceC13592ij
        /* JADX INFO: renamed from: a */
        public void mo95361a() {
        }

        @Override // com.json.InterfaceC13592ij
        /* JADX INFO: renamed from: b */
        public void mo95362b() {
            C13915pk.this.f102527c.m97168c(System.currentTimeMillis());
            C13915pk.this.m97474c();
        }

        @Override // com.json.InterfaceC13592ij
        /* JADX INFO: renamed from: c */
        public void mo95363c() {
            C13915pk.this.f102527c.m97167b(System.currentTimeMillis());
            C13915pk c13915pk = C13915pk.this;
            c13915pk.m97471b(c13915pk.f102527c.m97164a());
        }

        @Override // com.json.InterfaceC13592ij
        /* JADX INFO: renamed from: d */
        public void mo95364d() {
        }
    }

    /* JADX INFO: renamed from: com.ironsource.pk$b */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C13915pk.this.f102525a.m95899b(C13915pk.this.f102530f);
            C13915pk.this.f102527c.m97166b();
            C13915pk.this.f102526b.run();
        }
    }

    public C13915pk(Runnable runnable, C13703b c13703b, C13850nt c13850nt) {
        this.f102526b = runnable;
        this.f102525a = c13703b;
        this.f102527c = c13850nt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m97471b(long j3) {
        synchronized (this.f102528d) {
            m97474c();
            Timer timer = new Timer();
            this.f102529e = timer;
            timer.schedule(new b(), j3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m97474c() {
        synchronized (this.f102528d) {
            try {
                Timer timer = this.f102529e;
                if (timer != null) {
                    timer.cancel();
                    this.f102529e = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m97477a() {
        m97478a(0L);
    }

    /* JADX INFO: renamed from: a */
    public void m97478a(long j3) {
        if (j3 < 0) {
            Log.d(f102524g, "cannot start timer with delay < 0");
            return;
        }
        this.f102525a.m95897a(this.f102530f);
        this.f102527c.m97165a(j3);
        if (this.f102525a.m95903e()) {
            this.f102527c.m97168c(System.currentTimeMillis());
        } else {
            m97471b(j3);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m97479b() {
        m97474c();
        this.f102525a.m95899b(this.f102530f);
        this.f102527c.m97166b();
    }
}
