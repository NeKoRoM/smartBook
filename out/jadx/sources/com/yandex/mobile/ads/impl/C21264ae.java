package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ae */
/* JADX INFO: loaded from: classes3.dex */
public final class C21264ae extends i90<C22826yd> {

    /* JADX INFO: renamed from: D */
    @NotNull
    private final hg1 f149914D;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ae$a */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class a implements InterfaceC22672w4 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final InterfaceC22541u4<C21264ae> f149915a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final C21264ae f149916b;

        public a(@NotNull InterfaceC22541u4<C21264ae> itemsFinishListener, @NotNull C21264ae loadController) {
            Intrinsics.m151744j(itemsFinishListener, "itemsFinishListener");
            Intrinsics.m151744j(loadController, "loadController");
            this.f149915a = itemsFinishListener;
            this.f149916b = loadController;
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22672w4
        /* JADX INFO: renamed from: a */
        public final void mo133931a() {
            this.f149915a.mo135491a(this.f149916b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21264ae(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull InterfaceC22541u4 itemsLoadFinishListener, @NotNull C22422s6 adRequestData, @NotNull C22874z4 adLoadingPhasesManager, @NotNull oc0 htmlAdResponseReportManager, @NotNull C22885zd adContentControllerFactory, @NotNull C21645g3 adConfiguration, @NotNull hg1 proxyAppOpenAdLoadListener) {
        super(context, adConfiguration, sdkEnvironmentModule, proxyAppOpenAdLoadListener, adLoadingPhasesManager, adContentControllerFactory, htmlAdResponseReportManager);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(itemsLoadFinishListener, "itemsLoadFinishListener");
        Intrinsics.m151744j(adRequestData, "adRequestData");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(htmlAdResponseReportManager, "htmlAdResponseReportManager");
        Intrinsics.m151744j(adContentControllerFactory, "adContentControllerFactory");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(proxyAppOpenAdLoadListener, "proxyAppOpenAdLoadListener");
        this.f149914D = proxyAppOpenAdLoadListener;
        adConfiguration.m136549a(adRequestData);
        proxyAppOpenAdLoadListener.m137006a(new a(itemsLoadFinishListener, this));
        proxyAppOpenAdLoadListener.m137004a(htmlAdResponseReportManager);
        proxyAppOpenAdLoadListener.m137002a(adConfiguration);
    }

    @Override // com.yandex.mobile.ads.impl.i90
    @NotNull
    /* JADX INFO: renamed from: a */
    protected final c90<C22826yd> mo133929a(@NotNull d90 controllerFactory) {
        Intrinsics.m151744j(controllerFactory, "controllerFactory");
        return controllerFactory.mo135291c(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m133930a(@Nullable InterfaceC21950kq interfaceC21950kq) {
        this.f149914D.m137003a(interfaceC21950kq);
    }
}
