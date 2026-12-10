package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ta */
/* JADX INFO: loaded from: classes5.dex */
public final class C22490ta implements InterfaceC22116na {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f158704a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Runnable f158705b;

    public C22490ta(@NotNull String request, @NotNull Runnable adtuneRequestRunnable) {
        Intrinsics.m151744j(request, "request");
        Intrinsics.m151744j(adtuneRequestRunnable, "adtuneRequestRunnable");
        this.f158704a = request;
        this.f158705b = adtuneRequestRunnable;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22116na
    /* JADX INFO: renamed from: a */
    public final void mo139087a() {
        this.f158705b.run();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22116na
    /* JADX INFO: renamed from: a */
    public final boolean mo139088a(@Nullable String str, @Nullable String str2) {
        return Intrinsics.m151739e("mobileads", str) && Intrinsics.m151739e(this.f158704a, str2);
    }
}
