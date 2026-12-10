package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.MediationData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class ka1 {

    /* JADX INFO: renamed from: c */
    static final /* synthetic */ KProperty<Object>[] f154566c = {C22170o9.m139387a(ka1.class, "loadController", "getLoadController()Lcom/monetization/ads/base/BaseAdLoadController;", 0)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final la1 f154567a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final vh1 f154568b;

    public /* synthetic */ ka1(AbstractC21342bi abstractC21342bi, MediationData mediationData, C22874z4 c22874z4) {
        this(abstractC21342bi, mediationData, c22874z4, new C22362r9());
    }

    public ka1(@NotNull AbstractC21342bi<?> loadController, @NotNull MediationData mediationData, @NotNull C22874z4 adLoadingPhasesManager, @NotNull C22362r9 adapterLoadingDurationProvider) {
        Intrinsics.m151744j(loadController, "loadController");
        Intrinsics.m151744j(mediationData, "mediationData");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(adapterLoadingDurationProvider, "adapterLoadingDurationProvider");
        this.f154568b = wh1.m142438a(loadController);
        List<C22730x4> listM143500b = adLoadingPhasesManager.m143500b();
        adapterLoadingDurationProvider.getClass();
        this.f154567a = new la1(new ma1(C22362r9.m140277a(listM143500b), mediationData));
    }

    /* JADX INFO: renamed from: a */
    public final void m138109a() {
        AbstractC21342bi abstractC21342bi = (AbstractC21342bi) this.f154568b.getValue(this, f154566c[0]);
        if (abstractC21342bi == null || abstractC21342bi.m134471g()) {
            return;
        }
        abstractC21342bi.m134458a(this.f154567a);
    }
}
