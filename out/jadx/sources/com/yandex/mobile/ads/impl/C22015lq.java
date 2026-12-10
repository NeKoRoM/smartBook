package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.MainThread;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lq */
/* JADX INFO: loaded from: classes5.dex */
@MainThread
public final class C22015lq {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21332be f155211a;

    public C22015lq(@NotNull Context context, @NotNull ze2 sdkModule) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkModule, "sdkModule");
        this.f155211a = C21403ce.m134879a(context, sdkModule);
        C22219p0.m139723a(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m138630a() {
        this.f155211a.mo134357a();
    }

    /* JADX INFO: renamed from: a */
    public final void m138631a(@Nullable nd2 nd2Var) {
        this.f155211a.mo134358a(nd2Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m138632a(@NotNull C22422s6 adRequestData) {
        Intrinsics.m151744j(adRequestData, "adRequestData");
        this.f155211a.mo134359a(adRequestData);
    }
}
