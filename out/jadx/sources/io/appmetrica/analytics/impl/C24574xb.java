package io.appmetrica.analytics.impl;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.xb */
/* JADX INFO: loaded from: classes11.dex */
public final class C24574xb implements InterfaceC24010c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23751Ra f165958a;

    /* JADX INFO: renamed from: b */
    public final C24637zm f165959b = new C24637zm();

    public C24574xb(@NotNull InterfaceC23751Ra interfaceC23751Ra) {
        this.f165958a = interfaceC23751Ra;
    }

    /* JADX INFO: renamed from: a */
    public static final void m145960a(C24574xb c24574xb, C23788T c23788t) {
        c24574xb.f165958a.mo144434a(c23788t);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24010c
    public final void onAppNotResponding() {
        StackTraceElement[] stackTrace;
        C24637zm c24637zm = this.f165959b;
        Thread threadM145943a = ((C24559wm) c24637zm.f166081a).m145943a();
        try {
            stackTrace = threadM145943a.getStackTrace();
        } catch (SecurityException unused) {
            stackTrace = null;
        }
        final C23788T c23788t = new C23788T((C24455sm) c24637zm.f166082b.apply(threadM145943a, stackTrace), c24637zm.m146004a(threadM145943a, null), c24637zm.f166083c.m144637b());
        ((C24546w9) C24385q4.m145682i().f165552c.m145160a()).f165900b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.ip
            @Override // java.lang.Runnable
            public final void run() {
                C24574xb.m145960a(this.f165075b, c23788t);
            }
        });
    }
}
