package com.yandex.mobile.ads.impl;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cn */
/* JADX INFO: loaded from: classes2.dex */
public final class C21417cn implements InterfaceC22867z<InterfaceC22723x> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ij1 f151080a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final k01 f151081b;

    public C21417cn(@NotNull ij1 reporter, @NotNull k01 nativeAdEventController) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(nativeAdEventController, "nativeAdEventController");
        this.f151080a = reporter;
        this.f151081b = nativeAdEventController;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22867z
    /* JADX INFO: renamed from: a */
    public final void mo134624a(@NotNull View view, @NotNull InterfaceC22723x action) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(action, "action");
        this.f151081b.mo137676a();
        this.f151080a.mo137494a(dj1.EnumC21483b.f151530D);
    }
}
