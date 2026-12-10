package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.a3 */
/* JADX INFO: loaded from: classes11.dex */
public final class C21238a3 implements InterfaceC21308b3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f149697a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21976l7<?> f149698b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21645g3 f149699c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final k01 f149700d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final dx1 f149701e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C22428s8 f149702f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final uz0 f149703g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final qz1 f149704h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final C22604v4 f149705i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private r21 f149706j;

    public /* synthetic */ C21238a3(Context context, lo1 lo1Var, C21976l7 c21976l7, C21645g3 c21645g3, k01 k01Var, dx1 dx1Var) {
        C22428s8 c22428s8 = new C22428s8(context, c21645g3);
        this(context, lo1Var, c21976l7, c21645g3, k01Var, dx1Var, c22428s8, new uz0(context, c21645g3, c21976l7), new qz1(c22428s8), new C22604v4(k01Var));
    }

    public C21238a3(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C21976l7<?> adResponse, @NotNull C21645g3 adConfiguration, @NotNull k01 nativeAdEventController, @NotNull dx1 targetUrlHandlerProvider, @NotNull C22428s8 adTracker, @NotNull uz0 clickReporterCreator, @NotNull qz1 trackingUrlHandler, @NotNull C22604v4 adLinksHandlerReceiver) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(nativeAdEventController, "nativeAdEventController");
        Intrinsics.m151744j(targetUrlHandlerProvider, "targetUrlHandlerProvider");
        Intrinsics.m151744j(adTracker, "adTracker");
        Intrinsics.m151744j(clickReporterCreator, "clickReporterCreator");
        Intrinsics.m151744j(trackingUrlHandler, "trackingUrlHandler");
        Intrinsics.m151744j(adLinksHandlerReceiver, "adLinksHandlerReceiver");
        this.f149697a = sdkEnvironmentModule;
        this.f149698b = adResponse;
        this.f149699c = adConfiguration;
        this.f149700d = nativeAdEventController;
        this.f149701e = targetUrlHandlerProvider;
        this.f149702f = adTracker;
        this.f149703g = clickReporterCreator;
        this.f149704h = trackingUrlHandler;
        this.f149705i = adLinksHandlerReceiver;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21308b3
    /* JADX INFO: renamed from: a */
    public final void mo133703a(@NotNull View view, @NotNull C22061me<?> asset, @NotNull fn0 link, @NotNull a21 nativeAdViewAdapter) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(asset, "asset");
        Intrinsics.m151744j(link, "link");
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
        this.f149700d.m137889a(link);
        Context context = view.getContext();
        C22296q7 c22296q7M141905a = this.f149705i.m141905a();
        C22634vm c22634vmM141803a = this.f149703g.m141803a(asset.m138845b(), "url");
        dx1 dx1Var = this.f149701e;
        Intrinsics.m151741g(context);
        g41 g41Var = new g41(this.f149702f, dx1Var.m135593a(context, this.f149697a, this.f149699c, this.f149698b, c22296q7M141905a));
        f41 f41VarM136587a = g41Var.m136587a(c22634vmM141803a);
        C21645g3 c21645g3 = this.f149699c;
        C21976l7<?> c21976l7 = this.f149698b;
        k01 k01Var = this.f149700d;
        C21577f0 c21577f0 = new C21577f0(c21645g3, c21976l7, c22634vmM141803a, g41Var, nativeAdViewAdapter, k01Var, new C21234a0(c21645g3, c21976l7, c22634vmM141803a, g41Var, nativeAdViewAdapter, k01Var, this.f149706j));
        this.f149704h.m140208a(link.m136249d());
        c21577f0.m136038a(view, link.m136246a());
        String strM136250e = link.m136250e();
        if (strM136250e == null || strM136250e.length() <= 0) {
            return;
        }
        f41VarM136587a.mo135475a(strM136250e);
    }

    /* JADX INFO: renamed from: a */
    public final void m133704a(@Nullable r21 r21Var) {
        this.f149706j = r21Var;
        this.f149703g.m141804a(r21Var);
    }
}
