package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ce */
/* JADX INFO: loaded from: classes7.dex */
public final class C21403ce {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static InterfaceC21332be m134879a(@NotNull Context context, @NotNull ze2 sdkEnvironmentModule) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151741g(applicationContext);
        int i3 = wp1.f160607l;
        un1 un1VarM142488a = wp1.C22708a.m142505a().m142488a(applicationContext);
        if (un1VarM142488a == null || !un1VarM142488a.m141505J()) {
            return new C21608fi(applicationContext, sdkEnvironmentModule, new vo0(applicationContext), new ro0(), new C21474de(sdkEnvironmentModule));
        }
        vo0 vo0Var = new vo0(applicationContext);
        ro0 ro0Var = new ro0();
        C21474de c21474de = new C21474de(sdkEnvironmentModule);
        int i4 = C21538ee.f151916e;
        return new C21486dl(applicationContext, sdkEnvironmentModule, vo0Var, ro0Var, c21474de, C21538ee.a.m135776a(), new ue1());
    }
}
