package com.yandex.mobile.ads.nativeads;

import com.yandex.mobile.ads.impl.InterfaceC22394rr;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.nativeads.d */
/* JADX INFO: loaded from: classes14.dex */
public final class C22919d implements CustomClickHandlerEventListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22394rr f162156a;

    public C22919d(@NotNull InterfaceC22394rr coreListener) {
        Intrinsics.m151744j(coreListener, "coreListener");
        this.f162156a = coreListener;
    }

    @Override // com.yandex.mobile.ads.nativeads.CustomClickHandlerEventListener
    public final void onLeftApplication() {
        this.f162156a.onLeftApplication();
    }

    @Override // com.yandex.mobile.ads.nativeads.CustomClickHandlerEventListener
    public final void onReturnedToApplication() {
        this.f162156a.onReturnedToApplication();
    }
}
