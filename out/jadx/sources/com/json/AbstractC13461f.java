package com.json;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.ironsource.f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13461f<T> {

    /* JADX INFO: renamed from: a */
    private Object f100083a = new Object();

    /* JADX INFO: renamed from: b */
    private Timer f100084b;

    /* JADX INFO: renamed from: c */
    protected long f100085c;

    /* JADX INFO: renamed from: d */
    protected T f100086d;

    /* JADX INFO: renamed from: com.ironsource.f$a */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            AbstractC13461f.this.mo94380b();
        }
    }

    public AbstractC13461f() {
    }

    public AbstractC13461f(long j3) {
        this.f100085c = j3;
    }

    /* JADX INFO: renamed from: a */
    protected void m94505a(T t2) {
        if (m94506a() || t2 == null) {
            return;
        }
        this.f100086d = t2;
        m94507c();
        synchronized (this.f100083a) {
            Timer timer = new Timer();
            this.f100084b = timer;
            timer.schedule(new a(), this.f100085c);
        }
    }

    /* JADX INFO: renamed from: a */
    protected boolean m94506a() {
        return this.f100085c <= 0;
    }

    /* JADX INFO: renamed from: b */
    protected abstract void mo94380b();

    /* JADX INFO: renamed from: c */
    protected void m94507c() {
        synchronized (this.f100083a) {
            try {
                Timer timer = this.f100084b;
                if (timer != null) {
                    timer.cancel();
                    this.f100084b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public void m94508d() {
        this.f100086d = null;
    }
}
