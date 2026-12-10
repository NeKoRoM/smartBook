package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.MainThread;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.dr */
/* JADX INFO: loaded from: classes4.dex */
@MainThread
public final class C21495dr {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final jl0 f151646a;

    public /* synthetic */ C21495dr(Context context, ze2 ze2Var) {
        this(context, ze2Var, new kl0());
    }

    @JvmOverloads
    public C21495dr(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule, @NotNull kl0 itemsLoadControllerFactory) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(itemsLoadControllerFactory, "itemsLoadControllerFactory");
        itemsLoadControllerFactory.getClass();
        this.f151646a = kl0.m138274a(context, sdkEnvironmentModule);
        C22219p0.m139723a(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m135537a() {
        this.f151646a.mo136744a();
    }

    /* JADX INFO: renamed from: a */
    public final void m135538a(@Nullable je2 je2Var) {
        this.f151646a.mo136745a(je2Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m135539a(@NotNull C22422s6 adRequestData) {
        Intrinsics.m151744j(adRequestData, "adRequestData");
        this.f151646a.mo136746a(adRequestData);
    }
}
