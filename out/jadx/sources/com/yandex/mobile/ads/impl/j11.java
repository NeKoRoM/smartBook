package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class j11 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final d11 f154052a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Handler f154053b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21311b5 f154054c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private InterfaceC21812ir f154055d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private InterfaceC22206or f154056e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private InterfaceC22777xr f154057f;

    public j11(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull C22874z4 adLoadingPhasesManager, @NotNull d11 nativeAdLoadingFinishedListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(nativeAdLoadingFinishedListener, "nativeAdLoadingFinishedListener");
        this.f154052a = nativeAdLoadingFinishedListener;
        this.f154053b = new Handler(Looper.getMainLooper());
        this.f154054c = new C21311b5(context, adConfiguration, adLoadingPhasesManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m137656a(j11 this$0, ht1 sliderAd) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(sliderAd, "$sliderAd");
        InterfaceC22777xr interfaceC22777xr = this$0.f154057f;
        if (interfaceC22777xr != null) {
            interfaceC22777xr.mo134898a(sliderAd);
        }
        this$0.f154052a.mo135200a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m137657a(j11 this$0, k11 nativeAd) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(nativeAd, "$nativeAd");
        InterfaceC21812ir interfaceC21812ir = this$0.f154055d;
        if (interfaceC21812ir != null) {
            if (nativeAd instanceof h41) {
                interfaceC21812ir.mo137582b(nativeAd);
            } else {
                interfaceC21812ir.mo137580a(nativeAd);
            }
        }
        this$0.f154052a.mo135200a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m137658a(j11 this$0, C22224p3 error) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(error, "$error");
        InterfaceC21812ir interfaceC21812ir = this$0.f154055d;
        if (interfaceC21812ir != null) {
            interfaceC21812ir.mo137581a(error);
        }
        InterfaceC22206or interfaceC22206or = this$0.f154056e;
        if (interfaceC22206or != null) {
            interfaceC22206or.mo139523a(error);
        }
        InterfaceC22777xr interfaceC22777xr = this$0.f154057f;
        if (interfaceC22777xr != null) {
            interfaceC22777xr.mo134899a(error);
        }
        this$0.f154052a.mo135200a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m137659a(j11 this$0, List nativeAds) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(nativeAds, "$nativeAds");
        InterfaceC22206or interfaceC22206or = this$0.f154056e;
        if (interfaceC22206or != null) {
            interfaceC22206or.onAdsLoaded(nativeAds);
        }
        this$0.f154052a.mo135200a();
    }

    /* JADX INFO: renamed from: a */
    private final void m137660a(final C22224p3 c22224p3) {
        this.f154054c.m134217a(c22224p3.m139731c());
        this.f154053b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.xl2
            @Override // java.lang.Runnable
            public final void run() {
                j11.m137658a(this.f160995b, c22224p3);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m137665a() {
        this.f154053b.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: a */
    public final void m137666a(@NotNull final e31 sliderAd) {
        Intrinsics.m151744j(sliderAd, "sliderAd");
        C22478t3.m140945a(EnumC21747hq.f153294g.m137087a());
        this.f154054c.m134214a();
        this.f154053b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.wl2
            @Override // java.lang.Runnable
            public final void run() {
                j11.m137656a(this.f160583b, sliderAd);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m137667a(@NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        this.f154054c.m134216a(new C22607v6(adConfiguration));
    }

    /* JADX INFO: renamed from: a */
    public final void m137668a(@Nullable InterfaceC21812ir interfaceC21812ir) {
        this.f154055d = interfaceC21812ir;
    }

    /* JADX INFO: renamed from: a */
    public final void m137669a(@NotNull final k11 nativeAd) {
        Intrinsics.m151744j(nativeAd, "nativeAd");
        C22478t3.m140945a(EnumC21747hq.f153294g.m137087a());
        this.f154054c.m134214a();
        this.f154053b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ul2
            @Override // java.lang.Runnable
            public final void run() {
                j11.m137657a(this.f159290b, nativeAd);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m137670a(@Nullable InterfaceC22206or interfaceC22206or) {
        this.f154056e = interfaceC22206or;
    }

    /* JADX INFO: renamed from: a */
    public final void m137671a(@NotNull x11 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f154054c.m134215a(reportParameterManager);
    }

    /* JADX INFO: renamed from: a */
    public final void m137672a(@Nullable InterfaceC22777xr interfaceC22777xr) {
        this.f154057f = interfaceC22777xr;
    }

    /* JADX INFO: renamed from: a */
    public final void m137673a(@NotNull final ArrayList nativeAds) {
        Intrinsics.m151744j(nativeAds, "nativeAds");
        C22478t3.m140945a(EnumC21747hq.f153294g.m137087a());
        this.f154054c.m134214a();
        this.f154053b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.vl2
            @Override // java.lang.Runnable
            public final void run() {
                j11.m137659a(this.f159954b, nativeAds);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m137674b(@NotNull C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        m137660a(error);
    }
}
