package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class lg1 implements j90<nl1> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ul1 f155120a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Handler f155121b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21311b5 f155122c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private String f155123d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private InterfaceC22649vr f155124e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private InterfaceC22672w4 f155125f;

    public /* synthetic */ lg1(Context context, C21645g3 c21645g3, C22874z4 c22874z4, ul1 ul1Var) {
        this(context, c21645g3, c22874z4, ul1Var, new Handler(Looper.getMainLooper()), new C21311b5(context, c21645g3, c22874z4));
    }

    public lg1(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull C22874z4 adLoadingPhasesManager, @NotNull ul1 rewardedAdShowApiControllerFactoryFactory, @NotNull Handler handler, @NotNull C21311b5 adLoadingResultReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(rewardedAdShowApiControllerFactoryFactory, "rewardedAdShowApiControllerFactoryFactory");
        Intrinsics.m151744j(handler, "handler");
        Intrinsics.m151744j(adLoadingResultReporter, "adLoadingResultReporter");
        this.f155120a = rewardedAdShowApiControllerFactoryFactory;
        this.f155121b = handler;
        this.f155122c = adLoadingResultReporter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m138571a(lg1 this$0, tl1 interstitial) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(interstitial, "$interstitial");
        InterfaceC22649vr interfaceC22649vr = this$0.f155124e;
        if (interfaceC22649vr != null) {
            interfaceC22649vr.mo137057a(interstitial);
        }
        InterfaceC22672w4 interfaceC22672w4 = this$0.f155125f;
        if (interfaceC22672w4 != null) {
            interfaceC22672w4.mo133931a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m138572a(C22224p3 error, lg1 this$0) {
        Intrinsics.m151744j(error, "$error");
        Intrinsics.m151744j(this$0, "this$0");
        C22224p3 c22224p3 = new C22224p3(error.m139730b(), error.m139731c(), error.m139732d(), this$0.f155123d);
        InterfaceC22649vr interfaceC22649vr = this$0.f155124e;
        if (interfaceC22649vr != null) {
            interfaceC22649vr.mo137056a(c22224p3);
        }
        InterfaceC22672w4 interfaceC22672w4 = this$0.f155125f;
        if (interfaceC22672w4 != null) {
            interfaceC22672w4.mo133931a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m138575a(@NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        this.f155122c.m134216a(new C22607v6(adConfiguration));
    }

    @Override // com.yandex.mobile.ads.impl.j90
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void mo137007a(@NotNull nl1 ad) {
        Intrinsics.m151744j(ad, "ad");
        this.f155122c.m134214a();
        final tl1 tl1VarM141476a = this.f155120a.m141476a(ad);
        this.f155121b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.dn2
            @Override // java.lang.Runnable
            public final void run() {
                lg1.m138571a(this.f151616b, tl1VarM141476a);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m138577a(@NotNull oc0 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f155122c.m134215a(reportParameterManager);
    }

    @Override // com.yandex.mobile.ads.impl.j90
    /* JADX INFO: renamed from: a */
    public final void mo137005a(@NotNull final C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        this.f155122c.m134217a(error.m139731c());
        this.f155121b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.en2
            @Override // java.lang.Runnable
            public final void run() {
                lg1.m138572a(error, this);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m138578a(@Nullable InterfaceC22649vr interfaceC22649vr) {
        this.f155124e = interfaceC22649vr;
    }

    /* JADX INFO: renamed from: a */
    public final void m138579a(@NotNull InterfaceC22672w4 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f155125f = listener;
    }

    /* JADX INFO: renamed from: a */
    public final void m138580a(@Nullable String str) {
        this.f155123d = str;
    }
}
