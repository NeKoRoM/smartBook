package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class b11 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static a11 m134152a(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull o11 requestData, @NotNull C21645g3 adConfiguration, @NotNull j11 nativeAdOnLoadListener, @NotNull C22874z4 adLoadingPhasesManager) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(requestData, "requestData");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(nativeAdOnLoadListener, "nativeAdOnLoadListener");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        int i3 = xn0.f161007f;
        Executor executorM142804c = xn0.C22772a.m142805a().m142804c();
        CoroutineScope coroutineScopeM142469a = wn0.m142469a();
        u11 u11Var = new u11(sdkEnvironmentModule, adConfiguration);
        x11 x11Var = new x11(adConfiguration);
        int i4 = gw1.f153014d;
        return new a11(context, sdkEnvironmentModule, requestData, adConfiguration, nativeAdOnLoadListener, adLoadingPhasesManager, executorM142804c, coroutineScopeM142469a, u11Var, x11Var, gw1.C21703a.m136856a(), new d01(context, sdkEnvironmentModule, adConfiguration, adLoadingPhasesManager, executorM142804c));
    }
}
