package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ak */
/* JADX INFO: loaded from: classes12.dex */
public final class C21280ak {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hj1 f149971a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22896zj f149972b;

    public /* synthetic */ C21280ak(lo1 lo1Var) {
        this(lo1Var, lo1Var.mo138625b(), new C22896zj(lo1Var.mo138627d()));
    }

    @JvmOverloads
    public C21280ak(@NotNull lo1 sdkEnvironmentModule, @NotNull hj1 reporter, @NotNull C22896zj intentCreator) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(intentCreator, "intentCreator");
        this.f149971a = reporter;
        this.f149972b = intentCreator;
    }

    /* JADX INFO: renamed from: a */
    public final void m134007a(@NotNull Context context, @NotNull C21976l7 adResponse, @NotNull C22296q7 adResultReceiver, @NotNull C21645g3 adConfiguration, @NotNull String browserUrl) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adResultReceiver, "adResultReceiver");
        Intrinsics.m151744j(browserUrl, "browserUrl");
        int i3 = C21235a1.f149677d;
        C21235a1 c21235a1M133670a = C21235a1.a.m133670a();
        long jM139413a = oe0.m139413a();
        Intent intentM143579a = this.f149972b.m143579a(context, browserUrl, jM139413a);
        c21235a1M133670a.m133669a(jM139413a, new C22868z0(new C22868z0.a(adResponse, adConfiguration, adResultReceiver)));
        try {
            context.startActivity(intentM143579a);
        } catch (Exception e3) {
            c21235a1M133670a.m133668a(jM139413a);
            e3.toString();
            dl0.m135497b(new Object[0]);
            this.f149971a.reportError("Failed to show Browser", e3);
        }
    }
}
