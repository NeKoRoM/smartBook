package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class s61 implements y80, u61 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final t61 f158241a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private InterfaceC21386c3 f158242b;

    public s61(@NotNull t61 nativeWebViewController, @NotNull InterfaceC21386c3 adCompleteListener) {
        Intrinsics.m151744j(nativeWebViewController, "nativeWebViewController");
        Intrinsics.m151744j(adCompleteListener, "adCompleteListener");
        this.f158241a = nativeWebViewController;
        this.f158242b = adCompleteListener;
    }

    @Override // com.yandex.mobile.ads.impl.u61
    /* JADX INFO: renamed from: a */
    public final void mo140255a() {
        InterfaceC21386c3 interfaceC21386c3 = this.f158242b;
        if (interfaceC21386c3 != null) {
            interfaceC21386c3.mo134696b();
        }
        this.f158241a.m141021b(this);
        this.f158242b = null;
    }

    @Override // com.yandex.mobile.ads.impl.u61
    /* JADX INFO: renamed from: a */
    public final void mo140256a(boolean z2) {
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void invalidate() {
        this.f158241a.m141021b(this);
        this.f158242b = null;
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void pause() {
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void resume() {
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void start() {
        this.f158241a.m141020a(this);
    }
}
