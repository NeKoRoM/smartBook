package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class p51 implements u51 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final CopyOnWriteArrayList<u51> f156609a = new CopyOnWriteArrayList<>();

    @Override // com.yandex.mobile.ads.impl.u51
    /* JADX INFO: renamed from: a */
    public final void mo134726a() {
        Iterator<u51> it = this.f156609a.iterator();
        while (it.hasNext()) {
            it.next().mo134726a();
        }
    }

    @Override // com.yandex.mobile.ads.impl.u51
    /* JADX INFO: renamed from: a */
    public final void mo134727a(long j3, long j4) {
        Iterator<u51> it = this.f156609a.iterator();
        while (it.hasNext()) {
            it.next().mo134727a(j3, j4);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m139746a(@NotNull u51 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f156609a.add(listener);
    }

    @Override // com.yandex.mobile.ads.impl.u51
    /* JADX INFO: renamed from: b */
    public final void mo134728b() {
        Iterator<u51> it = this.f156609a.iterator();
        while (it.hasNext()) {
            it.next().mo134728b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m139747b(@NotNull u51 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f156609a.remove(listener);
    }
}
