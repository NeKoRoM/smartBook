package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.de */
/* JADX INFO: loaded from: classes8.dex */
public final class C21474de {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f151485a;

    public C21474de(@NotNull ze2 sdkEnvironmentModule) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        this.f151485a = sdkEnvironmentModule;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21264ae m135435a(@NotNull Context context, @NotNull InterfaceC22541u4<C21264ae> finishListener, @NotNull C22422s6 adRequestData, @Nullable l90 l90Var) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(finishListener, "finishListener");
        Intrinsics.m151744j(adRequestData, "adRequestData");
        lo1 lo1Var = this.f151485a;
        C22874z4 c22874z4 = new C22874z4();
        oc0 oc0Var = new oc0();
        C22885zd c22885zd = new C22885zd(context);
        C21645g3 c21645g3 = new C21645g3(EnumC21747hq.f153297j, lo1Var);
        return new C21264ae(context, lo1Var, finishListener, adRequestData, c22874z4, oc0Var, c22885zd, c21645g3, new hg1(context, c21645g3, c22874z4, l90Var));
    }
}
