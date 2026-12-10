package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.t7 */
/* JADX INFO: loaded from: classes13.dex */
public final class C22487t7 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final yj0 f158680a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ye1 f158681b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final vb1 f158682c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22426s7 f158683d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private C22358r7 f158684e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private C22358r7 f158685f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private C22358r7 f158686g;

    public /* synthetic */ C22487t7(Context context, lo1 lo1Var, C22458sq c22458sq, zh0 zh0Var, si0 si0Var, i72 i72Var, e72 e72Var, yj0 yj0Var) {
        this(context, lo1Var, c22458sq, zh0Var, si0Var, i72Var, e72Var, yj0Var, new ye1(i72Var), new vb1(context, lo1Var, c22458sq, zh0Var, si0Var, i72Var, e72Var), new C22426s7());
    }

    @JvmOverloads
    public C22487t7(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C22458sq instreamVideoAd, @NotNull zh0 instreamAdPlayerController, @NotNull si0 instreamAdViewHolderProvider, @NotNull i72 videoPlayerController, @NotNull e72 videoPlaybackController, @NotNull yj0 adCreativePlaybackListener, @NotNull ye1 prerollVideoPositionStartValidator, @NotNull vb1 playbackControllerHolder, @NotNull C22426s7 adSectionControllerFactory) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(instreamVideoAd, "instreamVideoAd");
        Intrinsics.m151744j(instreamAdPlayerController, "instreamAdPlayerController");
        Intrinsics.m151744j(instreamAdViewHolderProvider, "instreamAdViewHolderProvider");
        Intrinsics.m151744j(videoPlayerController, "videoPlayerController");
        Intrinsics.m151744j(videoPlaybackController, "videoPlaybackController");
        Intrinsics.m151744j(adCreativePlaybackListener, "adCreativePlaybackListener");
        Intrinsics.m151744j(prerollVideoPositionStartValidator, "prerollVideoPositionStartValidator");
        Intrinsics.m151744j(playbackControllerHolder, "playbackControllerHolder");
        Intrinsics.m151744j(adSectionControllerFactory, "adSectionControllerFactory");
        this.f158680a = adCreativePlaybackListener;
        this.f158681b = prerollVideoPositionStartValidator;
        this.f158682c = playbackControllerHolder;
        this.f158683d = adSectionControllerFactory;
    }

    /* JADX INFO: renamed from: a */
    private final C22358r7 m141023a(InterfaceC22544u7 adSectionPlaybackController) {
        C22426s7 c22426s7 = this.f158683d;
        C22733x7 adSectionStatusController = new C22733x7();
        w32 adCreativePlaybackProxyListener = new w32();
        c22426s7.getClass();
        Intrinsics.m151744j(adSectionPlaybackController, "adSectionPlaybackController");
        Intrinsics.m151744j(adSectionStatusController, "adSectionStatusController");
        Intrinsics.m151744j(adCreativePlaybackProxyListener, "adCreativePlaybackProxyListener");
        C22358r7 c22358r7 = new C22358r7(adSectionPlaybackController, adSectionStatusController, adCreativePlaybackProxyListener);
        c22358r7.m140260a(this.f158680a);
        return c22358r7;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22358r7 m141024a() {
        C22358r7 c22358r7 = this.f158685f;
        if (c22358r7 != null) {
            return c22358r7;
        }
        C22358r7 c22358r7M141023a = m141023a(this.f158682c.m141971a());
        this.f158685f = c22358r7M141023a;
        return c22358r7M141023a;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final C22358r7 m141025b() {
        InterfaceC22544u7 interfaceC22544u7M141972b;
        if (this.f158686g == null && (interfaceC22544u7M141972b = this.f158682c.m141972b()) != null) {
            this.f158686g = m141023a(interfaceC22544u7M141972b);
        }
        return this.f158686g;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final C22358r7 m141026c() {
        InterfaceC22544u7 interfaceC22544u7M141973c;
        if (this.f158684e == null && this.f158681b.m143184a() && (interfaceC22544u7M141973c = this.f158682c.m141973c()) != null) {
            this.f158684e = m141023a(interfaceC22544u7M141973c);
        }
        return this.f158684e;
    }
}
