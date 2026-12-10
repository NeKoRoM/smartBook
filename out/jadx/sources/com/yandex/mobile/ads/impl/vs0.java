package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.widget.FrameLayout;
import com.monetization.ads.nativeads.CustomizableMediaView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class vs0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f160283a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21976l7<?> f160284b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final i82 f160285c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22906zs f160286d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final d61 f160287e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final s51 f160288f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final m61 f160289g;

    public /* synthetic */ vs0(lo1 lo1Var, C21976l7 c21976l7) {
        this(lo1Var, c21976l7, new i82(), new C22906zs(), new d61());
    }

    public vs0(@NotNull lo1 sdkEnvironmentModule, @NotNull C21976l7<?> adResponse, @NotNull i82 videoSubViewBinder, @NotNull C22906zs customizableMediaViewManager, @NotNull d61 nativeVideoScaleTypeProvider) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(videoSubViewBinder, "videoSubViewBinder");
        Intrinsics.m151744j(customizableMediaViewManager, "customizableMediaViewManager");
        Intrinsics.m151744j(nativeVideoScaleTypeProvider, "nativeVideoScaleTypeProvider");
        this.f160283a = sdkEnvironmentModule;
        this.f160284b = adResponse;
        this.f160285c = videoSubViewBinder;
        this.f160286d = customizableMediaViewManager;
        this.f160287e = nativeVideoScaleTypeProvider;
        this.f160288f = new s51();
        this.f160289g = new m61();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final jp1 m142237a(@NotNull CustomizableMediaView mediaView, @NotNull jr0 customControls, @NotNull C21645g3 adConfiguration, @NotNull dg0 impressionEventsObservable, @NotNull p51 listener, @NotNull n31 nativeForcePauseObserver, @NotNull a01 nativeAdControllers, @NotNull ws0 mediaViewRenderController, @Nullable er1 er1Var, @Nullable b82 b82Var) {
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(customControls, "customControls");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(impressionEventsObservable, "impressionEventsObservable");
        Intrinsics.m151744j(listener, "listener");
        Intrinsics.m151744j(nativeForcePauseObserver, "nativeForcePauseObserver");
        Intrinsics.m151744j(nativeAdControllers, "nativeAdControllers");
        Intrinsics.m151744j(mediaViewRenderController, "mediaViewRenderController");
        Context context = mediaView.getContext();
        z72 z72VarM135236a = this.f160287e.m135236a(mediaView);
        this.f160288f.getClass();
        z62 z62Var = new z62(z72VarM135236a, b82Var != null ? b82Var.m134249b() : true, b82Var != null ? b82Var.m134250c() : false, b82Var != null ? b82Var.m134248a() : null);
        this.f160286d.getClass();
        Intrinsics.m151744j(mediaView, "mediaView");
        int videoControlsLayoutId = mediaView.getVideoControlsLayoutId();
        m61 m61Var = this.f160289g;
        Intrinsics.m151741g(context);
        j61 nativeVideoView = m61Var.m138809a(context, z62Var, customControls, videoControlsLayoutId);
        this.f160285c.getClass();
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(nativeVideoView, "nativeVideoView");
        Context context2 = mediaView.getContext();
        Intrinsics.m151743i(context2, "getContext(...)");
        if (!b50.m134218a(context2, a50.f149800e)) {
            mediaView.removeAllViews();
        }
        mediaView.addView(nativeVideoView, new FrameLayout.LayoutParams(-1, -1));
        s82 s82Var = new s82(this.f160283a, nativeVideoView, z62Var, adConfiguration, this.f160284b, impressionEventsObservable, listener, nativeForcePauseObserver, nativeAdControllers, er1Var, new q82());
        return new jp1(mediaView, s82Var, mediaViewRenderController, new x82(s82Var));
    }
}
