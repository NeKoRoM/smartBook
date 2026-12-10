package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class hl0 extends i90<fl0> {

    /* JADX INFO: renamed from: D */
    @NotNull
    private final jg1 f153256D;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hl0$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C21741a implements InterfaceC22672w4 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final InterfaceC22541u4<hl0> f153257a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final hl0 f153258b;

        public C21741a(@NotNull InterfaceC22541u4<hl0> itemsFinishListener, @NotNull hl0 loadController) {
            Intrinsics.m151744j(itemsFinishListener, "itemsFinishListener");
            Intrinsics.m151744j(loadController, "loadController");
            this.f153257a = itemsFinishListener;
            this.f153258b = loadController;
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22672w4
        /* JADX INFO: renamed from: a */
        public final void mo133931a() {
            this.f153257a.mo135491a(this.f153258b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl0(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull InterfaceC22541u4 itemsLoadFinishListener, @NotNull C22422s6 adRequestData, @NotNull C22874z4 adLoadingPhasesManager, @NotNull oc0 htmlAdResponseReportManager, @NotNull gl0 contentControllerFactory, @NotNull ml0 adApiControllerFactory, @NotNull C21645g3 adConfiguration, @NotNull jg1 proxyInterstitialAdLoadListener) {
        super(context, adConfiguration, sdkEnvironmentModule, proxyInterstitialAdLoadListener, adLoadingPhasesManager, contentControllerFactory, htmlAdResponseReportManager);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(itemsLoadFinishListener, "itemsLoadFinishListener");
        Intrinsics.m151744j(adRequestData, "adRequestData");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(htmlAdResponseReportManager, "htmlAdResponseReportManager");
        Intrinsics.m151744j(contentControllerFactory, "contentControllerFactory");
        Intrinsics.m151744j(adApiControllerFactory, "adApiControllerFactory");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(proxyInterstitialAdLoadListener, "proxyInterstitialAdLoadListener");
        this.f153256D = proxyInterstitialAdLoadListener;
        adConfiguration.m136549a(adRequestData);
        proxyInterstitialAdLoadListener.m137774a(new C21741a(itemsLoadFinishListener, this));
        proxyInterstitialAdLoadListener.m137772a(adConfiguration);
        proxyInterstitialAdLoadListener.m137773a(htmlAdResponseReportManager);
    }

    @Override // com.yandex.mobile.ads.impl.i90
    @NotNull
    /* JADX INFO: renamed from: a */
    protected final c90<fl0> mo133929a(@NotNull d90 controllerFactory) {
        Intrinsics.m151744j(controllerFactory, "controllerFactory");
        return controllerFactory.mo135289a(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m137058a(@Nullable InterfaceC21422cr interfaceC21422cr) {
        this.f153256D.m137770a(interfaceC21422cr);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi
    /* JADX INFO: renamed from: a */
    public final void mo134461a(@Nullable String str) {
        super.mo134461a(str);
        this.f153256D.m137775a(str);
    }
}
