package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class n31 implements r01 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final CopyOnWriteArrayList f155785a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b */
    private boolean f155786b;

    @Override // com.yandex.mobile.ads.impl.r01
    /* JADX INFO: renamed from: a */
    public final void mo138797a() {
        this.f155786b = false;
        Iterator it = this.f155785a.iterator();
        while (it.hasNext()) {
            ((r01) it.next()).mo138797a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m139016a(@NotNull m31 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f155785a.add(listener);
        if (this.f155786b) {
            listener.mo138798b();
        }
    }

    @Override // com.yandex.mobile.ads.impl.r01
    /* JADX INFO: renamed from: b */
    public final void mo138798b() {
        this.f155786b = true;
        Iterator it = this.f155785a.iterator();
        while (it.hasNext()) {
            ((r01) it.next()).mo138798b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m139017b(@NotNull m31 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f155785a.remove(listener);
    }
}
