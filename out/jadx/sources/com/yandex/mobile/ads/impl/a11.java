package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a11 extends AbstractC21342bi<s11> {

    /* JADX INFO: renamed from: A */
    @NotNull
    private final gw1 f149679A;

    /* JADX INFO: renamed from: B */
    @NotNull
    private final d01 f149680B;

    /* JADX INFO: renamed from: C */
    @NotNull
    private final C21236a f149681C;

    /* JADX INFO: renamed from: D */
    @NotNull
    private final q01 f149682D;

    /* JADX INFO: renamed from: w */
    @NotNull
    private final o11 f149683w;

    /* JADX INFO: renamed from: x */
    @NotNull
    private final j11 f149684x;

    /* JADX INFO: renamed from: y */
    @NotNull
    private final u11 f149685y;

    /* JADX INFO: renamed from: z */
    @NotNull
    private final x11 f149686z;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a11$a */
    /* JADX INFO: loaded from: classes11.dex */
    @VisibleForTesting
    public final class C21236a implements c01 {
        public C21236a() {
        }

        @Override // com.yandex.mobile.ads.impl.c01
        /* JADX INFO: renamed from: a */
        public final void mo133686a(@NotNull e31 sliderAd) {
            Intrinsics.m151744j(sliderAd, "sliderAd");
            a11.this.m134482r();
            a11.this.f149684x.m137666a(sliderAd);
        }

        @Override // com.yandex.mobile.ads.impl.c01
        /* JADX INFO: renamed from: a */
        public final void mo133687a(@NotNull k11 nativeAd) {
            Intrinsics.m151744j(nativeAd, "nativeAd");
            a11.this.m134482r();
            a11.this.f149684x.m137669a(nativeAd);
        }

        @Override // com.yandex.mobile.ads.impl.c01
        /* JADX INFO: renamed from: a */
        public final void mo133688a(@NotNull C22224p3 error) {
            Intrinsics.m151744j(error, "error");
            a11.this.m134472h().m143497a(EnumC22809y4.f161258e);
            a11.this.mo134465b(error);
        }

        @Override // com.yandex.mobile.ads.impl.c01
        /* JADX INFO: renamed from: a */
        public final void mo133689a(@NotNull ArrayList nativeAds) {
            Intrinsics.m151744j(nativeAds, "nativeAds");
            a11.this.m134482r();
            a11.this.f149684x.m137673a(nativeAds);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public a11(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull o11 requestData, @NotNull C21645g3 adConfiguration, @NotNull j11 nativeAdOnLoadListener, @NotNull C22874z4 adLoadingPhasesManager, @NotNull Executor executor, @NotNull CoroutineScope coroutineScope, @NotNull u11 adResponseControllerFactoryCreator, @NotNull x11 nativeAdResponseReportManager, @NotNull gw1 strongReferenceKeepingManager, @NotNull d01 nativeAdCreationManager) {
        super(context, adLoadingPhasesManager, adConfiguration, executor, coroutineScope);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(requestData, "requestData");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(nativeAdOnLoadListener, "nativeAdOnLoadListener");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(executor, "executor");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(adResponseControllerFactoryCreator, "adResponseControllerFactoryCreator");
        Intrinsics.m151744j(nativeAdResponseReportManager, "nativeAdResponseReportManager");
        Intrinsics.m151744j(strongReferenceKeepingManager, "strongReferenceKeepingManager");
        Intrinsics.m151744j(nativeAdCreationManager, "nativeAdCreationManager");
        this.f149683w = requestData;
        this.f149684x = nativeAdOnLoadListener;
        this.f149685y = adResponseControllerFactoryCreator;
        this.f149686z = nativeAdResponseReportManager;
        this.f149679A = strongReferenceKeepingManager;
        this.f149680B = nativeAdCreationManager;
        this.f149681C = new C21236a();
        this.f149682D = new q01(context, this);
        nativeAdOnLoadListener.m137671a(nativeAdResponseReportManager);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi
    @NotNull
    /* JADX INFO: renamed from: a */
    protected final AbstractC22839yh<s11> mo133673a(@NotNull String url, @NotNull String query) {
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(query, "query");
        return this.f149682D.m139934a(this.f149683w.m139331d(), m134469e(), this.f149683w.m139328a(), url, query);
    }

    /* JADX INFO: renamed from: a */
    public final void m133674a(@Nullable InterfaceC21812ir interfaceC21812ir) {
        this.f149684x.m137668a(interfaceC21812ir);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi, com.yandex.mobile.ads.impl.kk1.InterfaceC21939b
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void mo133680a(@NotNull C21976l7<s11> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        super.mo133680a((C21976l7) adResponse);
        this.f149686z.m142598a(adResponse);
        if (m134471g()) {
            return;
        }
        f31 f31VarMo135074a = this.f149685y.m141273a(adResponse).mo135074a(this);
        Context contextM139722a = C22219p0.m139722a();
        if (contextM139722a != null) {
            dl0.m135495a(new Object[0]);
        }
        if (contextM139722a == null) {
            contextM139722a = m134474j();
        }
        f31VarMo135074a.mo134623a(contextM139722a, adResponse);
    }

    /* JADX INFO: renamed from: a */
    public final void m133676a(@NotNull C21976l7<s11> adResponse, @NotNull n01 adFactoriesProvider) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adFactoriesProvider, "adFactoriesProvider");
        if (m134471g()) {
            return;
        }
        this.f149680B.m135185a(adResponse, adResponse.m138399E(), adFactoriesProvider, this.f149681C);
    }

    /* JADX INFO: renamed from: a */
    public final void m133677a(@Nullable InterfaceC22206or interfaceC22206or) {
        this.f149684x.m137670a(interfaceC22206or);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi
    /* JADX INFO: renamed from: a */
    public final void mo133678a(@NotNull C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        this.f149684x.m137674b(error);
    }

    /* JADX INFO: renamed from: a */
    public final void m133679a(@Nullable InterfaceC22777xr interfaceC22777xr) {
        this.f149684x.m137672a(interfaceC22777xr);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi
    /* JADX INFO: renamed from: a */
    protected final boolean mo133681a(@Nullable C22422s6 c22422s6) {
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi
    /* JADX INFO: renamed from: b */
    public final synchronized void mo133682b(@Nullable C22422s6 c22422s6) {
        throw null;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi
    @SuppressLint({"VisibleForTests"})
    @Nullable
    /* JADX INFO: renamed from: v */
    protected final C22224p3 mo133683v() {
        return m134476l().m139846c();
    }

    /* JADX INFO: renamed from: w */
    public final void m133684w() {
        m134463b();
        m134478n().m143302a();
        m134470f().m140225a();
        this.f149684x.m137665a();
        this.f149679A.m136854a(hm0.f153260b, this);
        m134456a(EnumC21388c5.f150768b);
        this.f149680B.m135184a();
    }

    /* JADX INFO: renamed from: x */
    public final void m133685x() {
        C22422s6 c22422s6M139328a = this.f149683w.m139328a();
        if (!this.f149683w.m139331d().mo135883a()) {
            mo134465b(C22485t6.m141007o());
            return;
        }
        C22874z4 c22874z4M134472h = m134472h();
        EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161258e;
        c22874z4M134472h.getClass();
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        c22874z4M134472h.m143499a(adLoadingPhaseType, null);
        this.f149679A.m136855b(hm0.f153260b, this);
        m134469e().m136551a(Integer.valueOf(this.f149683w.m139329b()));
        m134469e().m136552a(c22422s6M139328a.m140623a());
        m134469e().m136547a(this.f149683w.m139330c());
        m134469e().m136553a(c22422s6M139328a.m140634l());
        m134469e().m136548a(this.f149683w.m139332e());
        synchronized (this) {
            m134467c(c22422s6M139328a);
        }
    }
}
