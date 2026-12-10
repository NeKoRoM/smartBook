package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class bp0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f150568a;

    /* JADX INFO: renamed from: b */
    private final Context f150569b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22349r2 f150570c;

    public bp0(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule, @NotNull C22458sq instreamVideoAd) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(instreamVideoAd, "instreamVideoAd");
        this.f150568a = sdkEnvironmentModule;
        this.f150569b = context.getApplicationContext();
        this.f150570c = new C22349r2(instreamVideoAd.m140811a());
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ap0 m134550a(@NotNull C22577uq coreInstreamAdBreak) {
        Intrinsics.m151744j(coreInstreamAdBreak, "coreInstreamAdBreak");
        Context context = this.f150569b;
        Intrinsics.m151743i(context, "context");
        lo1 lo1Var = this.f150568a;
        C22349r2 c22349r2 = this.f150570c;
        ci0 ci0Var = new ci0();
        hp0 hp0Var = new hp0();
        return new ap0(context, lo1Var, coreInstreamAdBreak, c22349r2, ci0Var, hp0Var, new w32(), new dp0(context, lo1Var, coreInstreamAdBreak, c22349r2, hp0Var));
    }
}
