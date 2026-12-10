package io.appmetrica.analytics.impl;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.n6 */
/* JADX INFO: loaded from: classes2.dex */
public final class C24309n6 implements InterfaceC23390Ca {

    /* JADX INFO: renamed from: a */
    public final CopyOnWriteArrayList f165373a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a */
    public final void m145555a() {
        this.f165373a.clear();
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23390Ca
    /* JADX INFO: renamed from: a */
    public final void mo144017a(@Nullable Throwable th, @NotNull C23788T c23788t) {
        Iterator it = this.f165373a.iterator();
        while (it.hasNext()) {
            ((InterfaceC23390Ca) it.next()).mo144017a(th, c23788t);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m145556a(@NotNull List<? extends InterfaceC23390Ca> list) {
        this.f165373a.addAll(list);
    }

    /* JADX INFO: renamed from: a */
    public final void m145557a(@NotNull InterfaceC23390Ca... interfaceC23390CaArr) {
        CollectionsKt.m151062G(this.f165373a, interfaceC23390CaArr);
    }
}
