package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.o9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C24338o9 {

    /* JADX INFO: renamed from: a */
    public final List f165467a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC24416r9 f165468b;

    /* JADX INFO: renamed from: c */
    public final AtomicBoolean f165469c = new AtomicBoolean(true);

    public C24338o9(ArrayList arrayList, InterfaceC24416r9 interfaceC24416r9) {
        this.f165467a = arrayList;
        this.f165468b = interfaceC24416r9;
    }

    /* JADX INFO: renamed from: a */
    public final void m145613a() {
        C24123g5 c24123g5 = (C24123g5) this.f165468b;
        synchronized (c24123g5) {
            c24123g5.f164841e.m145335b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m145614b() {
        if (this.f165469c.get()) {
            if (this.f165467a.isEmpty()) {
                C24123g5 c24123g5 = (C24123g5) this.f165468b;
                synchronized (c24123g5) {
                    c24123g5.f164841e.m145335b();
                }
                return;
            }
            Iterator it = this.f165467a.iterator();
            boolean zMo143977b = false;
            while (it.hasNext()) {
                zMo143977b |= ((InterfaceC23363B8) it.next()).mo143977b();
            }
            if (zMo143977b) {
                m145613a();
            }
        }
    }
}
