package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.base.model.reward.RewardData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class pl1 extends i90<nl1> {

    /* JADX INFO: renamed from: D */
    @NotNull
    private final lg1 f156783D;

    /* JADX INFO: renamed from: E */
    @NotNull
    private final jl1 f156784E;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pl1$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C22255a implements InterfaceC22672w4 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final InterfaceC22541u4<pl1> f156785a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final pl1 f156786b;

        public C22255a(@NotNull InterfaceC22541u4<pl1> itemsFinishListener, @NotNull pl1 loadController) {
            Intrinsics.m151744j(itemsFinishListener, "itemsFinishListener");
            Intrinsics.m151744j(loadController, "loadController");
            this.f156785a = itemsFinishListener;
            this.f156786b = loadController;
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22672w4
        /* JADX INFO: renamed from: a */
        public final void mo133931a() {
            this.f156785a.mo135491a(this.f156786b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl1(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull InterfaceC22541u4 itemsLoadFinishListener, @NotNull C22422s6 adRequestData, @NotNull C22874z4 adLoadingPhasesManager, @NotNull oc0 htmlAdResponseReportManager, @NotNull ol1 contentControllerFactory, @NotNull ul1 adApiControllerFactory, @NotNull C21645g3 adConfiguration, @NotNull lg1 proxyRewardedAdLoadListener, @NotNull jl1 rewardDataValidator) {
        super(context, adConfiguration, sdkEnvironmentModule, proxyRewardedAdLoadListener, adLoadingPhasesManager, contentControllerFactory, htmlAdResponseReportManager);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(itemsLoadFinishListener, "itemsLoadFinishListener");
        Intrinsics.m151744j(adRequestData, "adRequestData");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(htmlAdResponseReportManager, "htmlAdResponseReportManager");
        Intrinsics.m151744j(contentControllerFactory, "contentControllerFactory");
        Intrinsics.m151744j(adApiControllerFactory, "adApiControllerFactory");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(proxyRewardedAdLoadListener, "proxyRewardedAdLoadListener");
        Intrinsics.m151744j(rewardDataValidator, "rewardDataValidator");
        this.f156783D = proxyRewardedAdLoadListener;
        this.f156784E = rewardDataValidator;
        adConfiguration.m136549a(adRequestData);
        proxyRewardedAdLoadListener.m138579a(new C22255a(itemsLoadFinishListener, this));
        proxyRewardedAdLoadListener.m138575a(adConfiguration);
        proxyRewardedAdLoadListener.m138577a(htmlAdResponseReportManager);
    }

    @Override // com.yandex.mobile.ads.impl.i90
    @NotNull
    /* JADX INFO: renamed from: a */
    protected final c90<nl1> mo133929a(@NotNull d90 controllerFactory) {
        Intrinsics.m151744j(controllerFactory, "controllerFactory");
        return controllerFactory.mo135290b(this);
    }

    @Override // com.yandex.mobile.ads.impl.i90, com.yandex.mobile.ads.impl.AbstractC21342bi, com.yandex.mobile.ads.impl.kk1.InterfaceC21939b
    /* JADX INFO: renamed from: a */
    public final void mo133680a(@NotNull C21976l7<String> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        RewardData rewardDataM138400F = adResponse.m138400F();
        this.f156784E.getClass();
        if (rewardDataM138400F == null || (!rewardDataM138400F.getServerSideRewardType() ? rewardDataM138400F.getClientSideReward() != null : rewardDataM138400F.getServerSideReward() != null)) {
            mo134465b(C22485t6.m141001i());
        } else {
            super.mo133680a(adResponse);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m139836a(@Nullable InterfaceC22649vr interfaceC22649vr) {
        this.f156783D.m138578a(interfaceC22649vr);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi
    /* JADX INFO: renamed from: a */
    public final void mo134461a(@Nullable String str) {
        super.mo134461a(str);
        this.f156783D.m138580a(str);
    }
}
