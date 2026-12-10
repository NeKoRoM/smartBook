package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.nativeads.CustomizableMediaView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class fp1 implements rs0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f152493a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final vs0 f152494b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ss0 f152495c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final us0 f152496d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final ts0 f152497e;

    public fp1(@NotNull lo1 sdkEnvironmentModule, @NotNull C21976l7<?> adResponse, @NotNull vs0 mediaViewAdapterWithVideoCreator, @NotNull ss0 mediaViewAdapterWithImageCreator, @NotNull us0 mediaViewAdapterWithMultiBannerCreator, @NotNull ts0 mediaViewAdapterWithMediaCreator) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(mediaViewAdapterWithVideoCreator, "mediaViewAdapterWithVideoCreator");
        Intrinsics.m151744j(mediaViewAdapterWithImageCreator, "mediaViewAdapterWithImageCreator");
        Intrinsics.m151744j(mediaViewAdapterWithMultiBannerCreator, "mediaViewAdapterWithMultiBannerCreator");
        Intrinsics.m151744j(mediaViewAdapterWithMediaCreator, "mediaViewAdapterWithMediaCreator");
        this.f152493a = adResponse;
        this.f152494b = mediaViewAdapterWithVideoCreator;
        this.f152495c = mediaViewAdapterWithImageCreator;
        this.f152496d = mediaViewAdapterWithMultiBannerCreator;
        this.f152497e = mediaViewAdapterWithMediaCreator;
    }

    /* JADX INFO: renamed from: a */
    private final ps0 m136266a(CustomizableMediaView customizableMediaView, C21645g3 c21645g3, hf0 hf0Var, ws0 ws0Var, er1 er1Var, ms0 ms0Var) {
        List<mf0> listM138961a = ms0Var.m138961a();
        if (listM138961a == null || listM138961a.isEmpty()) {
            return null;
        }
        if (listM138961a.size() == 1) {
            return this.f152495c.m140865a(customizableMediaView, hf0Var, ws0Var);
        }
        try {
            return this.f152496d.m141760a(this.f152493a, c21645g3, customizableMediaView, hf0Var, listM138961a, ws0Var, er1Var);
        } catch (Throwable unused) {
            return this.f152495c.m140865a(customizableMediaView, hf0Var, ws0Var);
        }
    }

    @Override // com.yandex.mobile.ads.impl.rs0
    @Nullable
    /* JADX INFO: renamed from: a */
    public final ps0 mo136267a(@NotNull CustomizableMediaView mediaView, @NotNull C21645g3 adConfiguration, @NotNull hf0 imageProvider, @NotNull jr0 controlsProvider, @NotNull dg0 impressionEventsObservable, @NotNull c41 nativeMediaContent, @NotNull n31 nativeForcePauseObserver, @NotNull a01 nativeAdControllers, @NotNull ws0 mediaViewRenderController, @Nullable er1 er1Var, @Nullable ms0 ms0Var) {
        ps0 ps0VarM136266a;
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(controlsProvider, "controlsProvider");
        Intrinsics.m151744j(impressionEventsObservable, "impressionEventsObservable");
        Intrinsics.m151744j(nativeMediaContent, "nativeMediaContent");
        Intrinsics.m151744j(nativeForcePauseObserver, "nativeForcePauseObserver");
        Intrinsics.m151744j(nativeAdControllers, "nativeAdControllers");
        Intrinsics.m151744j(mediaViewRenderController, "mediaViewRenderController");
        ps0 ps0VarM141170a = null;
        ps0VarM141170a = null;
        ps0VarM141170a = null;
        ps0VarM141170a = null;
        if (ms0Var == null) {
            return null;
        }
        p51 p51VarM134710a = nativeMediaContent.m134710a();
        t61 t61VarM134711b = nativeMediaContent.m134711b();
        fq0 fq0VarM138962b = ms0Var.m138962b();
        Context context = mediaView.getContext();
        Context context2 = mediaView.getContext();
        Intrinsics.m151743i(context2, "getContext(...)");
        boolean zM134218a = b50.m134218a(context2, a50.f149800e);
        if (zM134218a) {
            mediaView.removeAllViews();
        }
        if (p51VarM134710a != null) {
            u32 u32VarM138963c = ms0Var.m138963c();
            jp1 jp1VarM142237a = this.f152494b.m142237a(mediaView, controlsProvider, adConfiguration, impressionEventsObservable, p51VarM134710a, nativeForcePauseObserver, nativeAdControllers, mediaViewRenderController, er1Var, u32VarM138963c != null ? u32VarM138963c.m141352c() : null);
            ls1 ls1VarM135950a = er1Var != null ? er1Var.m135950a() : null;
            ps0VarM141170a = (ls1VarM135950a == null || !zM134218a || (ps0VarM136266a = m136266a(mediaView, adConfiguration, imageProvider, mediaViewRenderController, er1Var, ms0Var)) == null) ? jp1VarM142237a : new kp1(mediaView, jp1VarM142237a, ps0VarM136266a, mediaViewRenderController, ls1VarM135950a);
        } else if (t61VarM134711b != null && fq0VarM138962b != null) {
            Intrinsics.m151741g(context);
            if (C21850j9.m137714a(context)) {
                try {
                    ps0VarM141170a = this.f152497e.m141170a(mediaView, fq0VarM138962b, impressionEventsObservable, t61VarM134711b, mediaViewRenderController);
                } catch (rb2 unused) {
                }
            }
        }
        return ps0VarM141170a == null ? m136266a(mediaView, adConfiguration, imageProvider, mediaViewRenderController, er1Var, ms0Var) : ps0VarM141170a;
    }
}
