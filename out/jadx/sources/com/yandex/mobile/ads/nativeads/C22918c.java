package com.yandex.mobile.ads.nativeads;

import com.yandex.mobile.ads.impl.InterfaceC22337qr;
import com.yandex.mobile.ads.impl.InterfaceC22394rr;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.nativeads.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C22918c implements InterfaceC22337qr {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final CustomClickHandler f162155a;

    public C22918c(@NotNull CustomClickHandler customClickHandler) {
        Intrinsics.m151744j(customClickHandler, "customClickHandler");
        this.f162155a = customClickHandler;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22337qr
    /* JADX INFO: renamed from: a */
    public final void mo140137a(@NotNull String url, @NotNull InterfaceC22394rr listener) {
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(listener, "listener");
        this.f162155a.handleCustomClick(url, new C22919d(listener));
    }
}
