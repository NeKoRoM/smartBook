package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a60 extends g50 {

    /* JADX INFO: renamed from: A */
    @NotNull
    private final n21 f149806A;

    /* JADX INFO: renamed from: B */
    @NotNull
    private final m41 f149807B;

    /* JADX INFO: renamed from: C */
    @NotNull
    private final oc0 f149808C;

    /* JADX INFO: renamed from: x */
    @NotNull
    private final e60 f149809x;

    /* JADX INFO: renamed from: y */
    @NotNull
    private final C22422s6 f149810y;

    /* JADX INFO: renamed from: z */
    @NotNull
    private final in1 f149811z;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a60$a */
    /* JADX INFO: loaded from: classes3.dex */
    public final class C21249a implements qk1 {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C21976l7<String> f149812a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ a60 f149813b;

        public C21249a(a60 a60Var, @NotNull C21976l7<String> adResponse) {
            Intrinsics.m151744j(adResponse, "adResponse");
            this.f149813b = a60Var;
            this.f149812a = adResponse;
        }

        @Override // com.yandex.mobile.ads.impl.qk1
        /* JADX INFO: renamed from: a */
        public final void mo133847a(@NotNull C22224p3 adRequestError) {
            Intrinsics.m151744j(adRequestError, "adRequestError");
            this.f149813b.f149811z.m137552a(this.f149813b.m134474j(), this.f149812a, this.f149813b.f149806A);
            this.f149813b.f149811z.m137553a(this.f149813b.m134474j(), this.f149812a, (o21) null);
        }

        @Override // com.yandex.mobile.ads.impl.qk1
        /* JADX INFO: renamed from: a */
        public final void mo133848a(@NotNull s11 nativeAdResponse) {
            Intrinsics.m151744j(nativeAdResponse, "nativeAdResponse");
            o21 o21Var = new o21(this.f149812a, nativeAdResponse, this.f149813b.m134469e());
            this.f149813b.f149811z.m137552a(this.f149813b.m134474j(), this.f149812a, this.f149813b.f149806A);
            this.f149813b.f149811z.m137553a(this.f149813b.m134474j(), this.f149812a, o21Var);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a60$b */
    /* JADX INFO: loaded from: classes10.dex */
    public final class C21250b implements m41.InterfaceC22042b {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C21976l7<String> f149814a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ a60 f149815b;

        public C21250b(a60 a60Var, @NotNull C21976l7<String> adResponse) {
            Intrinsics.m151744j(adResponse, "adResponse");
            this.f149815b = a60Var;
            this.f149814a = adResponse;
        }

        @Override // com.yandex.mobile.ads.impl.m41.InterfaceC22042b
        /* JADX INFO: renamed from: a */
        public final void mo133849a(@NotNull k11 nativeAd) {
            Intrinsics.m151744j(nativeAd, "nativeAd");
            if (!(nativeAd instanceof ht1)) {
                this.f149815b.mo134465b(C22485t6.m141014v());
            } else {
                this.f149815b.mo134483s();
                this.f149815b.f149809x.mo134725a(new qn0((ht1) nativeAd, this.f149814a));
            }
        }

        @Override // com.yandex.mobile.ads.impl.m41.InterfaceC22042b
        /* JADX INFO: renamed from: a */
        public final void mo133850a(@NotNull C22224p3 adRequestError) {
            Intrinsics.m151744j(adRequestError, "adRequestError");
            this.f149815b.mo134465b(adRequestError);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a60(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C21645g3 adConfiguration, @NotNull e60 feedItemLoadListener, @NotNull C22422s6 adRequestData, @Nullable p60 p60Var, @NotNull in1 sdkAdapterReporter, @NotNull n21 requestParameterManager, @NotNull m41 nativeResponseCreator, @NotNull oc0 htmlAdResponseReportManager) {
        super(context, adConfiguration, new C22874z4(), p60Var);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(feedItemLoadListener, "feedItemLoadListener");
        Intrinsics.m151744j(adRequestData, "adRequestData");
        Intrinsics.m151744j(sdkAdapterReporter, "sdkAdapterReporter");
        Intrinsics.m151744j(requestParameterManager, "requestParameterManager");
        Intrinsics.m151744j(nativeResponseCreator, "nativeResponseCreator");
        Intrinsics.m151744j(htmlAdResponseReportManager, "htmlAdResponseReportManager");
        this.f149809x = feedItemLoadListener;
        this.f149810y = adRequestData;
        this.f149811z = sdkAdapterReporter;
        this.f149806A = requestParameterManager;
        this.f149807B = nativeResponseCreator;
        this.f149808C = htmlAdResponseReportManager;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi, com.yandex.mobile.ads.impl.kk1.InterfaceC21939b
    /* JADX INFO: renamed from: a */
    public final void mo133680a(@NotNull C21976l7<String> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        super.mo133680a((C21976l7) adResponse);
        this.f149808C.m139404a(adResponse);
        this.f149808C.m139403a(m134469e());
        this.f149807B.m138803a(adResponse, new C21250b(this, adResponse), new C21249a(this, adResponse));
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi
    /* JADX INFO: renamed from: a */
    protected final void mo133678a(@NotNull C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        super.mo133678a(error);
        this.f149809x.mo134724a(error);
    }

    /* JADX INFO: renamed from: w */
    public final void m133846w() {
        mo133682b(this.f149810y);
    }
}
