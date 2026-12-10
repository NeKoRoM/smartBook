package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.MainThread;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tq */
/* JADX INFO: loaded from: classes7.dex */
@MainThread
public final class C22517tq implements y02 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22776xq f158891a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22905zr f158892b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final nj0 f158893c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ih0 f158894d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final hh0 f158895e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final w32 f158896f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final bi0 f158897g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final ck0 f158898h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final gk0 f158899i;

    public /* synthetic */ C22517tq(Context context, lo1 lo1Var, C22458sq c22458sq, InterfaceC22776xq interfaceC22776xq, InterfaceC22905zr interfaceC22905zr) {
        di0 di0Var = new di0();
        dk0 dk0Var = new dk0();
        nj0 nj0Var = new nj0();
        int i3 = ih0.f153781d;
        this(context, lo1Var, c22458sq, interfaceC22776xq, interfaceC22905zr, di0Var, dk0Var, nj0Var, ih0.C21797a.m137486a(), new hh0(), new w32());
    }

    @JvmOverloads
    public C22517tq(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C22458sq instreamAd, @NotNull InterfaceC22776xq instreamAdPlayer, @NotNull InterfaceC22905zr videoPlayer, @NotNull di0 instreamAdPlayerReuseControllerFactory, @NotNull dk0 instreamVideoPlayerReuseControllerFactory, @NotNull nj0 instreamAdPlaybackEventListener, @NotNull ih0 bindingManager, @NotNull hh0 updateCreativeUiElementsListener, @NotNull w32 customVideoAdCreativePlaybackProxyListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(instreamAd, "instreamAd");
        Intrinsics.m151744j(instreamAdPlayer, "instreamAdPlayer");
        Intrinsics.m151744j(videoPlayer, "videoPlayer");
        Intrinsics.m151744j(instreamAdPlayerReuseControllerFactory, "instreamAdPlayerReuseControllerFactory");
        Intrinsics.m151744j(instreamVideoPlayerReuseControllerFactory, "instreamVideoPlayerReuseControllerFactory");
        Intrinsics.m151744j(instreamAdPlaybackEventListener, "instreamAdPlaybackEventListener");
        Intrinsics.m151744j(bindingManager, "bindingManager");
        Intrinsics.m151744j(updateCreativeUiElementsListener, "updateCreativeUiElementsListener");
        Intrinsics.m151744j(customVideoAdCreativePlaybackProxyListener, "customVideoAdCreativePlaybackProxyListener");
        this.f158891a = instreamAdPlayer;
        this.f158892b = videoPlayer;
        this.f158893c = instreamAdPlaybackEventListener;
        this.f158894d = bindingManager;
        this.f158895e = updateCreativeUiElementsListener;
        this.f158896f = customVideoAdCreativePlaybackProxyListener;
        instreamAdPlayerReuseControllerFactory.getClass();
        this.f158897g = di0.m135468a(this);
        instreamVideoPlayerReuseControllerFactory.getClass();
        this.f158898h = dk0.m135481a(this);
        gk0 gk0Var = new gk0(context, sdkEnvironmentModule, instreamAd, new zh0(instreamAdPlayer), new i72(videoPlayer));
        this.f158899i = gk0Var;
        gk0Var.m136730a(instreamAdPlaybackEventListener);
        gk0Var.m136731a(new C22641vo(CollectionsKt.m151045q(customVideoAdCreativePlaybackProxyListener, updateCreativeUiElementsListener)));
    }

    /* JADX INFO: renamed from: a */
    public final void m141154a() {
        this.f158898h.m134960b(this.f158892b);
        this.f158899i.m136732b();
    }

    /* JADX INFO: renamed from: a */
    public final void m141155a(@NotNull a40 instreamAdView, @NotNull List<g42> friendlyOverlays) {
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        Intrinsics.m151744j(friendlyOverlays, "friendlyOverlays");
        C22517tq c22517tqM137483a = this.f158894d.m137483a(instreamAdView);
        if (!Intrinsics.m151739e(this, c22517tqM137483a)) {
            if (c22517tqM137483a != null && c22517tqM137483a.f158894d.m137485a(c22517tqM137483a)) {
                c22517tqM137483a.f158899i.m136734d();
            }
            if (this.f158894d.m137485a(this)) {
                this.f158899i.m136734d();
            }
            this.f158894d.m137484a(instreamAdView, this);
        }
        this.f158897g.m134486a(this.f158891a);
        this.f158898h.m134959a(this.f158892b);
        this.f158899i.m136729a(instreamAdView, friendlyOverlays);
    }

    /* JADX INFO: renamed from: a */
    public final void m141156a(@Nullable ae2 ae2Var) {
        this.f158893c.m139169a(ae2Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m141157a(@Nullable yj0 yj0Var) {
        this.f158896f.m142294a(yj0Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m141158b() {
        this.f158899i.m136733c();
    }

    /* JADX INFO: renamed from: c */
    public final void m141159c() {
        this.f158895e.getClass();
    }

    /* JADX INFO: renamed from: d */
    public final void m141160d() {
        this.f158895e.getClass();
    }

    /* JADX INFO: renamed from: e */
    public final void m141161e() {
        if (this.f158894d.m137485a(this)) {
            this.f158899i.m136734d();
        }
    }

    @Override // com.yandex.mobile.ads.impl.y02
    public final void invalidateAdPlayer() {
        this.f158897g.m134487b(this.f158891a);
        this.f158899i.m136728a();
    }
}
