package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.lb */
/* JADX INFO: loaded from: classes10.dex */
public final class C24262lb extends InterruptionSafeThread {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24288mb f165272a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24262lb(C24288mb c24288mb, String str) {
        super(str);
        this.f165272a = c24288mb;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        HashMap map;
        synchronized (this.f165272a.f165320a) {
            C24288mb.m145460a(this.f165272a);
            this.f165272a.f165324e = true;
            this.f165272a.f165320a.notifyAll();
        }
        while (isRunning()) {
            synchronized (this) {
                if (this.f165272a.f165321b.size() == 0) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                }
                map = new HashMap(this.f165272a.f165321b);
                this.f165272a.f165321b.clear();
            }
            if (map.size() > 0) {
                C24288mb.m145461a(this.f165272a, map);
                map.clear();
            }
        }
    }
}
