package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class o42 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f156164a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final q42 f156165b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Context f156166c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Object f156167d;

    public /* synthetic */ o42(Context context, lo1 lo1Var, C22874z4 c22874z4) {
        q42 q42Var = new q42(context, lo1Var, c22874z4);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this(context, lo1Var, c22874z4, q42Var, applicationContext);
    }

    public o42(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C22874z4 adLoadingPhasesManager, @NotNull q42 videoAdLoaderController, @NotNull Context applicationContext) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(videoAdLoaderController, "videoAdLoaderController");
        Intrinsics.m151744j(applicationContext, "applicationContext");
        this.f156164a = sdkEnvironmentModule;
        this.f156165b = videoAdLoaderController;
        this.f156166c = applicationContext;
        this.f156167d = new Object();
    }

    /* JADX INFO: renamed from: a */
    public final void m139353a(@NotNull oa2 vmapRequestConfig, @NotNull ii0 requestListener) {
        Intrinsics.m151744j(vmapRequestConfig, "vmapRequestConfig");
        Intrinsics.m151744j(requestListener, "requestListener");
        this.f156165b.m139956a(vmapRequestConfig, this.f156167d, requestListener);
    }

    /* JADX INFO: renamed from: a */
    public final void m139354a(@NotNull u22 configuration, @NotNull r22 requestListener) {
        Intrinsics.m151744j(configuration, "configuration");
        Intrinsics.m151744j(requestListener, "requestListener");
        Context context = this.f156166c;
        lo1 lo1Var = this.f156164a;
        gf2 gf2VarMo138624a = lo1Var.mo138624a();
        this.f156165b.m139957a(configuration, this.f156167d, new w22(context, lo1Var, requestListener, new z22(context, gf2VarMo138624a, gf2VarMo138624a.mo136684a(context))));
    }
}
