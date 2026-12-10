package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class b60 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f150212a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final lo1 f150213b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21645g3 f150214c;

    public b60(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        this.f150212a = context;
        this.f150213b = sdkEnvironmentModule;
        this.f150214c = adConfiguration;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final a60 m134225a(@NotNull e60 listener, @NotNull C22422s6 adRequestData, @Nullable p60 p60Var) {
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(adRequestData, "adRequestData");
        Context context = this.f150212a;
        lo1 lo1Var = this.f150213b;
        C21645g3 c21645g3 = this.f150214c;
        a60 a60Var = new a60(context, lo1Var, c21645g3, listener, adRequestData, p60Var, new in1(c21645g3), new n21(c21645g3), new m41(context, lo1Var, c21645g3, new C22874z4()), new oc0());
        a60Var.mo134461a(adRequestData.m140623a());
        a60Var.m134459a((ms1) new t70(-1, 0, ms1.EnumC22089a.f155692d));
        return a60Var;
    }
}
