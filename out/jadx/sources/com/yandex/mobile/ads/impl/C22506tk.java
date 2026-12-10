package com.yandex.mobile.ads.impl;

import android.os.Process;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tk */
/* JADX INFO: loaded from: classes8.dex */
public final class C22506tk extends Thread {

    /* JADX INFO: renamed from: h */
    private static final boolean f158816h = ta2.f158706a;

    /* JADX INFO: renamed from: b */
    private final BlockingQueue<kj1<?>> f158817b;

    /* JADX INFO: renamed from: c */
    private final BlockingQueue<kj1<?>> f158818c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC22194ok f158819d;

    /* JADX INFO: renamed from: e */
    private final sk1 f158820e;

    /* JADX INFO: renamed from: f */
    private volatile boolean f158821f = false;

    /* JADX INFO: renamed from: g */
    private final fb2 f158822g;

    public C22506tk(PriorityBlockingQueue priorityBlockingQueue, PriorityBlockingQueue priorityBlockingQueue2, InterfaceC22194ok interfaceC22194ok, sk1 sk1Var) {
        this.f158817b = priorityBlockingQueue;
        this.f158818c = priorityBlockingQueue2;
        this.f158819d = interfaceC22194ok;
        this.f158820e = sk1Var;
        this.f158822g = new fb2(this, priorityBlockingQueue2, sk1Var);
    }

    /* JADX INFO: renamed from: a */
    private void m141118a() throws InterruptedException {
        kj1<?> kj1VarTake = this.f158817b.take();
        kj1VarTake.m138244a("cache-queue-take");
        kj1VarTake.m138237a(1);
        try {
            if (kj1VarTake.m138258n()) {
                kj1VarTake.m138249c("cache-discard-canceled");
            } else {
                InterfaceC22194ok.a aVar = this.f158819d.get(kj1VarTake.m138250d());
                if (aVar == null) {
                    kj1VarTake.m138244a("cache-miss");
                    if (!this.f158822g.m136131a(kj1VarTake)) {
                        this.f158818c.put(kj1VarTake);
                    }
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (aVar.f156356e < jCurrentTimeMillis) {
                        kj1VarTake.m138244a("cache-hit-expired");
                        kj1VarTake.m138240a(aVar);
                        if (!this.f158822g.m136131a(kj1VarTake)) {
                            this.f158818c.put(kj1VarTake);
                        }
                    } else {
                        kj1VarTake.m138244a("cache-hit");
                        kk1<?> kk1VarMo134636a = kj1VarTake.mo134636a(new d71(200, aVar.f156352a, aVar.f156358g, false));
                        kj1VarTake.m138244a("cache-hit-parsed");
                        if (kk1VarMo134636a.f154710c != null) {
                            kj1VarTake.m138244a("cache-parsing-failed");
                            this.f158819d.mo139489a(kj1VarTake.m138250d());
                            kj1VarTake.m138240a((InterfaceC22194ok.a) null);
                            if (!this.f158822g.m136131a(kj1VarTake)) {
                                this.f158818c.put(kj1VarTake);
                            }
                        } else if (aVar.f156357f < jCurrentTimeMillis) {
                            kj1VarTake.m138244a("cache-hit-refresh-needed");
                            kj1VarTake.m138240a(aVar);
                            kk1VarMo134636a.f154711d = true;
                            if (this.f158822g.m136131a(kj1VarTake)) {
                                ((p20) this.f158820e).m139726a(kj1VarTake, kk1VarMo134636a, null);
                            } else {
                                ((p20) this.f158820e).m139726a(kj1VarTake, kk1VarMo134636a, new RunnableC22450sk(this, kj1VarTake));
                            }
                        } else {
                            ((p20) this.f158820e).m139726a(kj1VarTake, kk1VarMo134636a, null);
                        }
                    }
                }
            }
        } finally {
            kj1VarTake.m138237a(2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m141119b() {
        this.f158821f = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (f158816h) {
            dl0.m135500e(new Object[0]);
        }
        Process.setThreadPriority(10);
        this.f158819d.mo139488a();
        while (true) {
            try {
                m141118a();
            } catch (InterruptedException unused) {
                if (this.f158821f) {
                    Thread.currentThread().interrupt();
                    return;
                }
                dl0.m135497b(new Object[0]);
            } catch (Throwable unused2) {
                dl0.m135497b(new Object[0]);
                return;
            }
        }
    }
}
