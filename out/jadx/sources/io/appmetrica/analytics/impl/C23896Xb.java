package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AnrListener;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Xb */
/* JADX INFO: loaded from: classes11.dex */
public final class C23896Xb {

    /* JADX INFO: renamed from: a */
    public int f164126a = 5;

    /* JADX INFO: renamed from: b */
    public final C24063e f164127b;

    public C23896Xb(InterfaceC23751Ra interfaceC23751Ra) {
        this.f164127b = new C24063e(new C24574xb(interfaceC23751Ra));
    }

    /* JADX INFO: renamed from: b */
    public static final void m144725b(AnrListener anrListener) {
        anrListener.onAppNotResponding();
    }

    /* JADX INFO: renamed from: a */
    public final void m144726a(final AnrListener anrListener) {
        C24063e c24063e = this.f164127b;
        c24063e.f164620a.add(new InterfaceC24010c() { // from class: io.appmetrica.analytics.impl.no
            @Override // io.appmetrica.analytics.impl.InterfaceC24010c
            public final void onAppNotResponding() {
                C23896Xb.m144725b(anrListener);
            }
        });
    }
}
