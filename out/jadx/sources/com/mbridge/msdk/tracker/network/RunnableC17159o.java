package com.mbridge.msdk.tracker.network;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.o */
/* JADX INFO: loaded from: classes8.dex */
public final class RunnableC17159o implements Runnable {

    /* JADX INFO: renamed from: a */
    private final BlockingQueue<AbstractC17179u<?>> f125588a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC17158n f125589b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC17146b f125590c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC17182x f125591d;

    /* JADX INFO: renamed from: e */
    private volatile boolean f125592e = false;

    public RunnableC17159o(BlockingQueue<AbstractC17179u<?>> blockingQueue, InterfaceC17158n interfaceC17158n, InterfaceC17146b interfaceC17146b, InterfaceC17182x interfaceC17182x) {
        this.f125588a = blockingQueue;
        this.f125589b = interfaceC17158n;
        this.f125590c = interfaceC17146b;
        this.f125591d = interfaceC17182x;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                AbstractC17179u<?> abstractC17179uTake = this.f125588a.take();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                abstractC17179uTake.m114763b(3);
                try {
                    try {
                        if (abstractC17179uTake.m114780n()) {
                            abstractC17179uTake.m114767c("network-discard-cancelled");
                            abstractC17179uTake.m114791y();
                        } else {
                            TrafficStats.setThreadStatsTag(abstractC17179uTake.m114776j());
                            C17162r c17162rMo114682a = this.f125589b.mo114682a(abstractC17179uTake);
                            if (c17162rMo114682a.f125643e && abstractC17179uTake.m114790x()) {
                                abstractC17179uTake.m114767c("not-modified");
                                abstractC17179uTake.m114791y();
                            } else {
                                C17181w<?> c17181wMo113922a = abstractC17179uTake.mo113922a(c17162rMo114682a);
                                if (abstractC17179uTake.m114784r() && c17181wMo113922a.f125705b != null) {
                                    this.f125590c.mo114664a(abstractC17179uTake.m114778l(), c17181wMo113922a.f125705b);
                                }
                                abstractC17179uTake.m114789w();
                                this.f125591d.mo114671a(abstractC17179uTake, c17181wMo113922a);
                                abstractC17179uTake.m114761a(c17181wMo113922a);
                            }
                        }
                    } catch (Throwable th) {
                        abstractC17179uTake.m114763b(4);
                        throw th;
                    }
                } catch (AbstractC17144ad e3) {
                    e3.m114655a(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    this.f125591d.mo114670a(abstractC17179uTake, e3);
                    abstractC17179uTake.m114791y();
                } catch (Exception e4) {
                    C17145ae.m114660a(e4, "Unhandled exception %s", e4.toString());
                    C17143ac c17143ac = new C17143ac(e4);
                    c17143ac.m114655a(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    this.f125591d.mo114670a(abstractC17179uTake, c17143ac);
                    abstractC17179uTake.m114791y();
                }
                abstractC17179uTake.m114763b(4);
            } catch (InterruptedException unused) {
                if (this.f125592e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                C17145ae.m114662c("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
