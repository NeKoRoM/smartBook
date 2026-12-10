package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class sl1 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static rl1 m140785a(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151741g(applicationContext);
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(applicationContext);
        if (un1VarM142488a == null || !un1VarM142488a.m141543k0()) {
            return new C22374ri(applicationContext, sdkEnvironmentModule, new vo0(applicationContext), new ro0(), new ql1(sdkEnvironmentModule));
        }
        vo0 vo0Var = new vo0(applicationContext);
        ro0 ro0Var = new ro0();
        ql1 ql1Var = new ql1(sdkEnvironmentModule);
        int i4 = dm1.f151610e;
        return new C21740hl(applicationContext, sdkEnvironmentModule, vo0Var, ro0Var, ql1Var, dm1.C21488a.m135510a(), new ue1());
    }
}
