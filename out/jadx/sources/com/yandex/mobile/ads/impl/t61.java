package com.yandex.mobile.ads.impl;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class t61 implements e91, sw0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final CopyOnWriteArrayList<u61> f158676a = new CopyOnWriteArrayList<>();

    @Override // com.yandex.mobile.ads.impl.sw0
    /* JADX INFO: renamed from: a */
    public final void mo138105a() {
        Iterator<u61> it = this.f158676a.iterator();
        while (it.hasNext()) {
            it.next().mo140255a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m141020a(@NotNull u61 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f158676a.add(listener);
    }

    @Override // com.yandex.mobile.ads.impl.e91
    /* JADX INFO: renamed from: a */
    public final void mo135732a(boolean z2) {
        Iterator<u61> it = this.f158676a.iterator();
        while (it.hasNext()) {
            it.next().mo140256a(z2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m141021b(@NotNull u61 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f158676a.remove(listener);
    }

    @Override // com.yandex.mobile.ads.impl.e91
    /* JADX INFO: renamed from: c */
    public final void mo135733c() {
    }
}
