package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class j21 implements InterfaceC22304q9 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final a51 f154058a;

    public j21(@NotNull a51 nativeAdValidator) {
        Intrinsics.m151744j(nativeAdValidator, "nativeAdValidator");
        this.f154058a = nativeAdValidator;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22304q9
    /* JADX INFO: renamed from: a */
    public final boolean mo137677a() {
        return this.f154058a.mo133839c();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22304q9
    /* JADX INFO: renamed from: b */
    public final boolean mo137678b() {
        return !this.f154058a.mo133838b();
    }
}
