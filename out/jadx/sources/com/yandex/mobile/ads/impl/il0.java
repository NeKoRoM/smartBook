package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class il0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f153836a;

    public il0(@NotNull ze2 sdkEnvironmentModule) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        this.f153836a = sdkEnvironmentModule;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final hl0 m137538a(@NotNull Context context, @NotNull InterfaceC22541u4<hl0> itemsLoadFinishListener, @NotNull C22422s6 adRequestData, @Nullable l90 l90Var) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(itemsLoadFinishListener, "itemsLoadFinishListener");
        Intrinsics.m151744j(adRequestData, "adRequestData");
        lo1 lo1Var = this.f153836a;
        C22874z4 c22874z4 = new C22874z4();
        oc0 oc0Var = new oc0();
        gl0 gl0Var = new gl0(context);
        ml0 ml0Var = new ml0(context, l90Var);
        C21645g3 c21645g3 = new C21645g3(EnumC21747hq.f153292e, lo1Var);
        return new hl0(context, lo1Var, itemsLoadFinishListener, adRequestData, c22874z4, oc0Var, gl0Var, ml0Var, c21645g3, new jg1(context, c21645g3, c22874z4, ml0Var));
    }
}
