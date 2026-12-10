package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class kn1 implements InterfaceC21674gh {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21409ch f154728a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final to1<mn1> f154729b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final in1 f154730c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private C21976l7<String> f154731d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kn1$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C21946a implements uo1<mn1> {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final C21409ch f154732a;

        public C21946a(@NotNull C21409ch adViewController) {
            Intrinsics.m151744j(adViewController, "adViewController");
            this.f154732a = adViewController;
        }

        @Override // com.yandex.mobile.ads.impl.uo1
        /* JADX INFO: renamed from: a */
        public final void mo138292a(@NotNull C22224p3 adFetchRequestError) {
            Intrinsics.m151744j(adFetchRequestError, "adFetchRequestError");
            this.f154732a.mo134465b(adFetchRequestError);
        }

        @Override // com.yandex.mobile.ads.impl.uo1
        /* JADX INFO: renamed from: a */
        public final void mo138293a(mn1 mn1Var) {
            mn1 ad = mn1Var;
            Intrinsics.m151744j(ad, "ad");
            ad.m138913a(new jn1(this));
        }
    }

    @JvmOverloads
    public kn1(@NotNull C21409ch adLoadController, @NotNull lo1 sdkEnvironmentModule, @NotNull C21645g3 adConfiguration, @NotNull C21546eh bannerAdSizeValidator, @NotNull nn1 sdkBannerHtmlAdCreator, @NotNull to1<mn1> adCreationHandler, @NotNull in1 sdkAdapterReporter) {
        Intrinsics.m151744j(adLoadController, "adLoadController");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(bannerAdSizeValidator, "bannerAdSizeValidator");
        Intrinsics.m151744j(sdkBannerHtmlAdCreator, "sdkBannerHtmlAdCreator");
        Intrinsics.m151744j(adCreationHandler, "adCreationHandler");
        Intrinsics.m151744j(sdkAdapterReporter, "sdkAdapterReporter");
        this.f154728a = adLoadController;
        this.f154729b = adCreationHandler;
        this.f154730c = sdkAdapterReporter;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21674gh
    /* JADX INFO: renamed from: a */
    public final void mo116365a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        dl0.m135499d(new Object[0]);
        this.f154729b.m141138a();
        this.f154731d = null;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21674gh
    /* JADX INFO: renamed from: a */
    public final void mo116366a(@NotNull Context context, @NotNull C21976l7<String> adResponse) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f154731d = adResponse;
        this.f154730c.m137552a(context, adResponse, (n21) null);
        this.f154730c.m137551a(context, adResponse);
        this.f154729b.m141139a(context, adResponse, new C21946a(this.f154728a));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21674gh
    @Nullable
    public final String getAdInfo() {
        C21976l7<String> c21976l7 = this.f154731d;
        if (c21976l7 != null) {
            return c21976l7.m138416e();
        }
        return null;
    }
}
