package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.a5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C23962a5 {

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArrayList f164339a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a */
    public final List<InterfaceC24463t4> m144849a() {
        return this.f164339a;
    }

    /* JADX INFO: renamed from: a */
    public final void m144850a(@NonNull InterfaceC24463t4 interfaceC24463t4) {
        this.f164339a.add(interfaceC24463t4);
    }

    /* JADX INFO: renamed from: b */
    public final void m144851b(@NonNull InterfaceC24463t4 interfaceC24463t4) {
        this.f164339a.remove(interfaceC24463t4);
    }
}
