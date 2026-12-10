package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class s82 extends w82<j61, u32> {

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21976l7<?> f158262c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final q82 f158263d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final b61 f158264e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final p82 f158265f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final q51 f158266g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private o82 f158267h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s82(@NotNull lo1 sdkEnvironmentModule, @NotNull j61 view, @NotNull z62 videoOptions, @NotNull C21645g3 adConfiguration, @NotNull C21976l7 adResponse, @NotNull dg0 impressionEventsObservable, @NotNull p51 nativeVideoPlaybackEventListener, @NotNull n31 nativeForcePauseObserver, @NotNull a01 nativeAdControllers, @Nullable er1 er1Var, @NotNull q82 videoTrackerForceImpressionController) {
        super(view);
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(videoOptions, "videoOptions");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(impressionEventsObservable, "impressionEventsObservable");
        Intrinsics.m151744j(nativeVideoPlaybackEventListener, "nativeVideoPlaybackEventListener");
        Intrinsics.m151744j(nativeForcePauseObserver, "nativeForcePauseObserver");
        Intrinsics.m151744j(nativeAdControllers, "nativeAdControllers");
        Intrinsics.m151744j(videoTrackerForceImpressionController, "videoTrackerForceImpressionController");
        this.f158262c = adResponse;
        this.f158263d = videoTrackerForceImpressionController;
        Context context = view.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        this.f158264e = new b61(context, this, videoOptions, adConfiguration, adResponse, impressionEventsObservable, nativeVideoPlaybackEventListener, nativeForcePauseObserver, er1Var);
        this.f158265f = new p82(sdkEnvironmentModule.mo138626c());
        this.f158266g = nativeAdControllers.m133664a();
        impressionEventsObservable.m135448a(videoTrackerForceImpressionController);
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo137816a() {
        o82 o82Var = this.f158267h;
        if (o82Var != null) {
            o82Var.mo137458k();
        }
        this.f158263d.m140004a(null);
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo133954a(View view) {
        j61 view2 = (j61) view;
        Intrinsics.m151744j(view2, "view");
        this.f158264e.m134226a(view2);
        super.mo133954a(view2);
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo136782a(C22061me asset, z82 viewConfigurator, u32 u32Var) {
        u32 u32Var2 = u32Var;
        Intrinsics.m151744j(asset, "asset");
        Intrinsics.m151744j(viewConfigurator, "viewConfigurator");
        j61 j61VarM142356b = m142356b();
        if (j61VarM142356b != null) {
            viewConfigurator.mo135729a(j61VarM142356b, asset);
            if (u32Var2 == null || this.f158267h == null) {
                return;
            }
            i42<v51> i42VarM141350a = u32Var2.m141350a();
            viewConfigurator.mo135730a((C22061me<?>) asset, new i62(j61VarM142356b, i42VarM141350a.m137220b()));
            this.f158264e.m134227a(j61VarM142356b, i42VarM141350a);
        }
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final boolean mo133955a(View view, u32 u32Var) {
        j61 view2 = (j61) view;
        u32 value = u32Var;
        Intrinsics.m151744j(view2, "view");
        Intrinsics.m151744j(value, "value");
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: b */
    public final void mo133956b(View view, u32 u32Var) {
        j61 view2 = (j61) view;
        u32 video = u32Var;
        Intrinsics.m151744j(view2, "view");
        Intrinsics.m151744j(video, "video");
        i42<v51> i42VarM141350a = video.m141350a();
        p82 p82Var = this.f158265f;
        Context context = view2.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        o82 o82VarM139754a = p82Var.m139754a(context, i42VarM141350a, f52.f152297e);
        this.f158267h = o82VarM139754a;
        this.f158263d.m140004a(o82VarM139754a);
        q51 q51Var = this.f158266g;
        Context context2 = view2.getContext();
        Intrinsics.m151743i(context2, "getContext(...)");
        q51Var.m139961a(context2, i42VarM141350a, this.f158262c);
        this.f158264e.m134228a(view2, i42VarM141350a, o82VarM139754a);
    }
}
