package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class q42 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22874z4 f157103a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21645g3 f157104b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final n42 f157105c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final o22 f157106d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final yo1 f157107e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final c42 f157108f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final Context f157109g;

    public /* synthetic */ q42(Context context, lo1 lo1Var, C22874z4 c22874z4) {
        C21645g3 c21645g3 = new C21645g3(EnumC21747hq.f153295h, lo1Var);
        int i3 = n42.f155797d;
        n42 n42VarM139034a = n42.C22108a.m139034a(context);
        o22 o22Var = new o22(c21645g3, c22874z4);
        int i4 = xn0.f161007f;
        yo1 yo1Var = new yo1(context, lo1Var, xn0.C22772a.m142805a().m142804c(), c22874z4, null, null, 131056);
        c42 c42Var = new c42();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this(context, lo1Var, c22874z4, c21645g3, n42VarM139034a, o22Var, yo1Var, c42Var, applicationContext);
    }

    public q42(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C22874z4 adLoadingPhasesManager, @NotNull C21645g3 adConfiguration, @NotNull n42 videoAdLoadNetwork, @NotNull o22 vastDataRequestListenerFactory, @NotNull yo1 sdkInitializer, @NotNull c42 videoAdErrorProvider, @NotNull Context applicationContext) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(videoAdLoadNetwork, "videoAdLoadNetwork");
        Intrinsics.m151744j(vastDataRequestListenerFactory, "vastDataRequestListenerFactory");
        Intrinsics.m151744j(sdkInitializer, "sdkInitializer");
        Intrinsics.m151744j(videoAdErrorProvider, "videoAdErrorProvider");
        Intrinsics.m151744j(applicationContext, "applicationContext");
        this.f157103a = adLoadingPhasesManager;
        this.f157104b = adConfiguration;
        this.f157105c = videoAdLoadNetwork;
        this.f157106d = vastDataRequestListenerFactory;
        this.f157107e = sdkInitializer;
        this.f157108f = videoAdErrorProvider;
        this.f157109g = applicationContext;
    }

    /* JADX INFO: renamed from: a */
    public static final void m139951a(q42 q42Var, C22737xa c22737xa, b20 b20Var) {
        q42Var.f157104b.m136550a(c22737xa);
        q42Var.f157104b.m136544a(b20Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m139956a(@NotNull oa2 configuration, @NotNull Object requestTag, @NotNull ii0 requestListener) {
        Intrinsics.m151744j(configuration, "configuration");
        Intrinsics.m151744j(requestTag, "requestTag");
        Intrinsics.m151744j(requestListener, "requestListener");
        this.f157107e.m143303a(new p42(this, requestListener, configuration, requestTag));
    }

    /* JADX INFO: renamed from: a */
    public final void m139957a(@NotNull u22 configuration, @NotNull Object requestTag, @NotNull w22 requestListener) {
        Intrinsics.m151744j(configuration, "configuration");
        Intrinsics.m151744j(requestTag, "requestTag");
        Intrinsics.m151744j(requestListener, "requestListener");
        n22 n22VarM139340a = this.f157106d.m139340a(this.f157109g, configuration, requestListener);
        this.f157103a.m143499a(EnumC22809y4.f161271r, configuration);
        this.f157105c.m139032a(this.f157109g, this.f157104b, configuration, requestTag, n22VarM139340a);
    }
}
