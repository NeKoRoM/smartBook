package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ec0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22335qq f151892a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final wp1 f151893b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ec0(InterfaceC22335qq interfaceC22335qq) {
        this(interfaceC22335qq, wp1.C22708a.m142505a());
        int i3 = wp1.f160607l;
    }

    public ec0(@NotNull InterfaceC22335qq defaultHostAccessChecker, @NotNull wp1 sdkSettings) {
        Intrinsics.m151744j(defaultHostAccessChecker, "defaultHostAccessChecker");
        Intrinsics.m151744j(sdkSettings, "sdkSettings");
        this.f151892a = defaultHostAccessChecker;
        this.f151893b = sdkSettings;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC22335qq m135754a() {
        this.f151893b.getClass();
        wp1.m142487c();
        return this.f151892a;
    }
}
