package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class ql1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f157349a;

    public ql1(@NotNull ze2 sdkEnvironmentModule) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        this.f157349a = sdkEnvironmentModule;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final pl1 m140096a(@NotNull Context context, @NotNull InterfaceC22541u4<pl1> itemsLoadFinishListener, @NotNull C22422s6 adRequestData, @Nullable l90 l90Var) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(itemsLoadFinishListener, "itemsLoadFinishListener");
        Intrinsics.m151744j(adRequestData, "adRequestData");
        lo1 lo1Var = this.f157349a;
        C22874z4 c22874z4 = new C22874z4();
        oc0 oc0Var = new oc0();
        ol1 ol1Var = new ol1(context);
        ul1 ul1Var = new ul1(context, l90Var);
        C21645g3 c21645g3 = new C21645g3(EnumC21747hq.f153293f, lo1Var);
        return new pl1(context, lo1Var, itemsLoadFinishListener, adRequestData, c22874z4, oc0Var, ol1Var, ul1Var, c21645g3, new lg1(context, c21645g3, c22874z4, ul1Var), new jl1());
    }
}
