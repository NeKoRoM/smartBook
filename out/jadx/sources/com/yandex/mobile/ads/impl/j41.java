package com.yandex.mobile.ads.impl;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
final class j41 implements e41.InterfaceC21519a, l32 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final k41.InterfaceC21903a f154066a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hf0 f154067b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final AtomicInteger f154068c;

    public j41(@NotNull d01.RunnableC21445a.a listener, @NotNull hf0 imageProvider, int i3) {
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        this.f154066a = listener;
        this.f154067b = imageProvider;
        this.f154068c = new AtomicInteger(i3);
    }

    @Override // com.yandex.mobile.ads.impl.e41.InterfaceC21519a
    /* JADX INFO: renamed from: a */
    public final void mo135687a() {
        if (this.f154068c.decrementAndGet() == 0) {
            this.f154066a.mo135189a(this.f154067b);
        }
    }

    @Override // com.yandex.mobile.ads.impl.l32
    /* JADX INFO: renamed from: b */
    public final void mo135689b() {
        if (this.f154068c.decrementAndGet() == 0) {
            this.f154066a.mo135189a(this.f154067b);
        }
    }
}
