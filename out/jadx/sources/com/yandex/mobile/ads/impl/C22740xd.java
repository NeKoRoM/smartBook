package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xd */
/* JADX INFO: loaded from: classes13.dex */
public final class C22740xd {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22884zc f160846a;

    public /* synthetic */ C22740xd() {
        this(C21263ad.m133919a());
    }

    public C22740xd(@NotNull InterfaceC22884zc appMetricaAdapter) {
        Intrinsics.m151744j(appMetricaAdapter, "appMetricaAdapter");
        this.f160846a = appMetricaAdapter;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m142709a() {
        return this.f160846a.mo141052a();
    }
}
