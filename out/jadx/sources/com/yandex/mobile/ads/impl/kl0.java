package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class kl0 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static jl0 m138274a(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151741g(applicationContext);
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(applicationContext);
        if (un1VarM142488a == null || !un1VarM142488a.m141516U()) {
            return new C22072mi(applicationContext, sdkEnvironmentModule, new vo0(applicationContext), new ro0(), new il0(sdkEnvironmentModule));
        }
        vo0 vo0Var = new vo0(applicationContext);
        ro0 ro0Var = new ro0();
        il0 il0Var = new il0(sdkEnvironmentModule);
        int i4 = ql0.f157346e;
        return new C21678gl(applicationContext, sdkEnvironmentModule, vo0Var, ro0Var, il0Var, ql0.C22324a.m140095a(), new ue1());
    }
}
