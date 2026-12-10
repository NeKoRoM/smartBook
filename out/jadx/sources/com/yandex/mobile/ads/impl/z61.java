package com.yandex.mobile.ads.impl;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class z61 extends Thread {

    /* JADX INFO: renamed from: b */
    private final BlockingQueue<kj1<?>> f161822b;

    /* JADX INFO: renamed from: c */
    private final y61 f161823c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC22194ok f161824d;

    /* JADX INFO: renamed from: e */
    private final sk1 f161825e;

    /* JADX INFO: renamed from: f */
    private volatile boolean f161826f = false;

    public z61(PriorityBlockingQueue priorityBlockingQueue, y61 y61Var, InterfaceC22194ok interfaceC22194ok, sk1 sk1Var) {
        this.f161822b = priorityBlockingQueue;
        this.f161823c = y61Var;
        this.f161824d = interfaceC22194ok;
        this.f161825e = sk1Var;
    }

    /* JADX INFO: renamed from: a */
    private void m143508a() throws InterruptedException {
        kj1<?> kj1VarTake = this.f161822b.take();
        SystemClock.elapsedRealtime();
        kj1VarTake.m138237a(3);
        try {
            try {
                try {
                    kj1VarTake.m138244a("network-queue-take");
                    if (kj1VarTake.m138258n()) {
                        kj1VarTake.m138249c("network-discard-cancelled");
                        kj1VarTake.m138260p();
                    } else {
                        TrafficStats.setThreadStatsTag(kj1VarTake.m138255k());
                        d71 d71VarMo142008a = this.f161823c.mo142008a(kj1VarTake);
                        kj1VarTake.m138244a("network-http-complete");
                        if (d71VarMo142008a.f151320e && kj1VarTake.m138257m()) {
                            kj1VarTake.m138249c("not-modified");
                            kj1VarTake.m138260p();
                        } else {
                            kk1<?> kk1VarMo134636a = kj1VarTake.mo134636a(d71VarMo142008a);
                            kj1VarTake.m138244a("network-parse-complete");
                            if (kj1VarTake.m138264t() && kk1VarMo134636a.f154709b != null) {
                                this.f161824d.mo139490a(kj1VarTake.m138250d(), kk1VarMo134636a.f154709b);
                                kj1VarTake.m138244a("network-cache-written");
                            }
                            kj1VarTake.m138259o();
                            ((p20) this.f161825e).m139726a(kj1VarTake, kk1VarMo134636a, null);
                            kj1VarTake.m138239a(kk1VarMo134636a);
                        }
                    }
                } catch (sa2 e3) {
                    SystemClock.elapsedRealtime();
                    ((p20) this.f161825e).m139727a(kj1VarTake, kj1VarTake.mo134657b(e3));
                    kj1VarTake.m138260p();
                }
            } catch (Exception e4) {
                Object[] args = {e4.toString()};
                boolean z2 = ta2.f158706a;
                int i3 = dl0.f151601b;
                Intrinsics.m151744j(args, "args");
                sa2 sa2Var = new sa2((Throwable) e4);
                SystemClock.elapsedRealtime();
                ((p20) this.f161825e).m139727a(kj1VarTake, sa2Var);
                kj1VarTake.m138260p();
            }
        } finally {
            kj1VarTake.m138237a(4);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m143509b() {
        this.f161826f = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                m143508a();
            } catch (InterruptedException unused) {
                if (this.f161826f) {
                    Thread.currentThread().interrupt();
                    return;
                } else {
                    boolean z2 = ta2.f158706a;
                    dl0.m135497b(new Object[0]);
                }
            } catch (Throwable unused2) {
                boolean z3 = ta2.f158706a;
                dl0.m135497b(new Object[0]);
                return;
            }
        }
    }
}
