package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class r61 implements y80, u61 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final t61 f157575a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22257pn f157576b;

    public r61(@NotNull t61 nativeWebViewController, @NotNull InterfaceC22257pn closeShowListener) {
        Intrinsics.m151744j(nativeWebViewController, "nativeWebViewController");
        Intrinsics.m151744j(closeShowListener, "closeShowListener");
        this.f157575a = nativeWebViewController;
        this.f157576b = closeShowListener;
    }

    @Override // com.yandex.mobile.ads.impl.u61
    /* JADX INFO: renamed from: a */
    public final void mo140255a() {
    }

    @Override // com.yandex.mobile.ads.impl.u61
    /* JADX INFO: renamed from: a */
    public final void mo140256a(boolean z2) {
        if (z2) {
            return;
        }
        this.f157576b.mo139843a();
        this.f157575a.m141021b(this);
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void invalidate() {
        this.f157575a.m141021b(this);
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void pause() {
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void resume() {
    }

    @Override // com.yandex.mobile.ads.impl.y80
    public final void start() {
        this.f157575a.m141020a(this);
    }
}
