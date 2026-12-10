package com.yandex.mobile.ads.impl;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.p198ui.AdOverlayInfo;
import com.google.android.exoplayer2.p198ui.AdViewProvider;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.source.ads.AdsLoader;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class ti0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21904k5 f158783a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21871jj f158784b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22007lj f158785c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final un0 f158786d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final w20 f158787e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final td1 f158788f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final Player.Listener f158789g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final w32 f158790h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final C22169o8 f158791i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final C21771i5 f158792j;

    /* JADX INFO: renamed from: k */
    @NotNull
    private final i30 f158793k;

    /* JADX INFO: renamed from: l */
    @NotNull
    private final uc1 f158794l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private C22458sq f158795m;

    /* JADX INFO: renamed from: n */
    @Nullable
    private Player f158796n;

    /* JADX INFO: renamed from: o */
    @Nullable
    private Object f158797o;

    /* JADX INFO: renamed from: p */
    private boolean f158798p;

    /* JADX INFO: renamed from: q */
    private boolean f158799q;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ti0$a */
    /* JADX INFO: loaded from: classes9.dex */
    private final class C22502a implements un0.InterfaceC22571b {
        public C22502a() {
        }

        @Override // com.yandex.mobile.ads.impl.un0.InterfaceC22571b
        /* JADX INFO: renamed from: a */
        public final void mo141104a(@NotNull ViewGroup viewGroup, @NotNull List<g42> friendlyOverlays, @NotNull C22458sq loadedInstreamAd) {
            Intrinsics.m151744j(viewGroup, "viewGroup");
            Intrinsics.m151744j(friendlyOverlays, "friendlyOverlays");
            Intrinsics.m151744j(loadedInstreamAd, "loadedInstreamAd");
            ti0.this.f158799q = false;
            ti0.this.f158795m = loadedInstreamAd;
            C22458sq c22458sq = ti0.this.f158795m;
            if (c22458sq != null) {
                ti0.this.getClass();
                c22458sq.m140812b();
            }
            C21737hj c21737hjM137788a = ti0.this.f158784b.m137788a(viewGroup, friendlyOverlays, loadedInstreamAd);
            ti0.this.f158785c.m138590a(c21737hjM137788a);
            c21737hjM137788a.m137031a(ti0.this.f158790h);
            c21737hjM137788a.m137033c();
            c21737hjM137788a.m137034d();
            if (ti0.this.f158793k.m137212b()) {
                ti0.this.f158798p = true;
                ti0.m141089b(ti0.this, loadedInstreamAd);
            }
        }

        @Override // com.yandex.mobile.ads.impl.un0.InterfaceC22571b
        /* JADX INFO: renamed from: a */
        public final void mo141105a(@NotNull String reason) {
            Intrinsics.m151744j(reason, "reason");
            ti0.this.f158799q = false;
            C21771i5 c21771i5 = ti0.this.f158792j;
            AdPlaybackState NONE = AdPlaybackState.f77312i;
            Intrinsics.m151743i(NONE, "NONE");
            c21771i5.m137227a(NONE);
        }
    }

    @JvmOverloads
    public ti0(@NotNull C22046m8 adStateDataController, @NotNull C21904k5 adPlaybackStateCreator, @NotNull C21871jj bindingControllerCreator, @NotNull C22007lj bindingControllerHolder, @NotNull un0 loadingController, @NotNull sc1 playerStateController, @NotNull w20 exoPlayerAdPrepareHandler, @NotNull td1 positionProviderHolder, @NotNull d30 playerListener, @NotNull w32 videoAdCreativePlaybackProxyListener, @NotNull C22169o8 adStateHolder, @NotNull C21771i5 adPlaybackStateController, @NotNull i30 currentExoPlayerProvider, @NotNull uc1 playerStateHolder) {
        Intrinsics.m151744j(adStateDataController, "adStateDataController");
        Intrinsics.m151744j(adPlaybackStateCreator, "adPlaybackStateCreator");
        Intrinsics.m151744j(bindingControllerCreator, "bindingControllerCreator");
        Intrinsics.m151744j(bindingControllerHolder, "bindingControllerHolder");
        Intrinsics.m151744j(loadingController, "loadingController");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(exoPlayerAdPrepareHandler, "exoPlayerAdPrepareHandler");
        Intrinsics.m151744j(positionProviderHolder, "positionProviderHolder");
        Intrinsics.m151744j(playerListener, "playerListener");
        Intrinsics.m151744j(videoAdCreativePlaybackProxyListener, "videoAdCreativePlaybackProxyListener");
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(adPlaybackStateController, "adPlaybackStateController");
        Intrinsics.m151744j(currentExoPlayerProvider, "currentExoPlayerProvider");
        Intrinsics.m151744j(playerStateHolder, "playerStateHolder");
        this.f158783a = adPlaybackStateCreator;
        this.f158784b = bindingControllerCreator;
        this.f158785c = bindingControllerHolder;
        this.f158786d = loadingController;
        this.f158787e = exoPlayerAdPrepareHandler;
        this.f158788f = positionProviderHolder;
        this.f158789g = playerListener;
        this.f158790h = videoAdCreativePlaybackProxyListener;
        this.f158791i = adStateHolder;
        this.f158792j = adPlaybackStateController;
        this.f158793k = currentExoPlayerProvider;
        this.f158794l = playerStateHolder;
    }

    /* JADX INFO: renamed from: b */
    public static final void m141089b(ti0 ti0Var, C22458sq c22458sq) {
        ti0Var.f158792j.m137227a(ti0Var.f158783a.m137927a(c22458sq, ti0Var.f158797o));
    }

    /* JADX INFO: renamed from: a */
    public final void m141096a() {
        this.f158799q = false;
        this.f158798p = false;
        this.f158795m = null;
        this.f158788f.m141064a((oc1) null);
        this.f158791i.m139379a();
        this.f158791i.m139380a((bd1) null);
        this.f158785c.m138592c();
        this.f158792j.m137229b();
        this.f158786d.m141494a();
        this.f158790h.m142294a((yj0) null);
        C21737hj c21737hjM138589a = this.f158785c.m138589a();
        if (c21737hjM138589a != null) {
            c21737hjM138589a.m137033c();
        }
        C21737hj c21737hjM138589a2 = this.f158785c.m138589a();
        if (c21737hjM138589a2 != null) {
            c21737hjM138589a2.m137034d();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m141097a(int i3, int i4) {
        this.f158787e.m142283a(i3, i4);
    }

    /* JADX INFO: renamed from: a */
    public final void m141098a(int i3, int i4, @NotNull IOException exception) {
        Intrinsics.m151744j(exception, "exception");
        this.f158787e.m142284b(i3, i4, exception);
    }

    /* JADX INFO: renamed from: a */
    public final void m141099a(@Nullable ViewGroup viewGroup, @Nullable List<g42> list) {
        if (this.f158799q || this.f158795m != null || viewGroup == null) {
            return;
        }
        this.f158799q = true;
        if (list == null) {
            list = CollectionsKt.m151042n();
        }
        this.f158786d.m141495a(viewGroup, list, new C22502a());
    }

    /* JADX INFO: renamed from: a */
    public final void m141100a(@Nullable Player player) {
        this.f158796n = player;
    }

    /* JADX INFO: renamed from: a */
    public final void m141101a(@NotNull AdsLoader.EventListener eventListener, @Nullable AdViewProvider adViewProvider, @Nullable Object obj) {
        g42.EnumC21649a enumC21649a;
        Intrinsics.m151744j(eventListener, "eventListener");
        Player player = this.f158796n;
        this.f158793k.m137210a(player);
        this.f158797o = obj;
        if (player != null) {
            player.mo67392x(this.f158789g);
            this.f158792j.m137228a(eventListener);
            this.f158788f.m141064a(new oc1(player, this.f158794l));
            if (this.f158798p) {
                this.f158792j.m137227a(this.f158792j.m137226a());
                C21737hj c21737hjM138589a = this.f158785c.m138589a();
                if (c21737hjM138589a != null) {
                    c21737hjM138589a.m137030a();
                    return;
                }
                return;
            }
            C22458sq c22458sq = this.f158795m;
            if (c22458sq != null) {
                this.f158792j.m137227a(this.f158783a.m137927a(c22458sq, this.f158797o));
                return;
            }
            if (adViewProvider != null) {
                ViewGroup adViewGroup = adViewProvider.getAdViewGroup();
                ArrayList arrayList = new ArrayList();
                for (AdOverlayInfo adOverlayInfo : adViewProvider.getAdOverlayInfos()) {
                    Intrinsics.m151741g(adOverlayInfo);
                    Intrinsics.m151744j(adOverlayInfo, "adOverlayInfo");
                    View view = adOverlayInfo.f79488a;
                    Intrinsics.m151743i(view, "view");
                    int i3 = adOverlayInfo.f79489b;
                    if (i3 == 1) {
                        enumC21649a = g42.EnumC21649a.f152664b;
                    } else if (i3 != 2) {
                        enumC21649a = i3 != 4 ? g42.EnumC21649a.f152667e : g42.EnumC21649a.f152666d;
                    } else {
                        enumC21649a = g42.EnumC21649a.f152665c;
                    }
                    arrayList.add(new g42(view, enumC21649a, adOverlayInfo.f79490c));
                }
                m141099a(adViewGroup, arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m141102a(@Nullable lf2 lf2Var) {
        this.f158790h.m142294a(lf2Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m141103b() {
        Player playerM137209a = this.f158793k.m137209a();
        if (playerM137209a != null) {
            if (this.f158795m != null) {
                long jM73960B0 = Util.m73960B0(playerM137209a.getCurrentPosition());
                if (!playerM137209a.isPlayingAd()) {
                    jM73960B0 = 0;
                }
                AdPlaybackState adPlaybackStateM71058m = this.f158792j.m137226a().m71058m(jM73960B0);
                Intrinsics.m151743i(adPlaybackStateM71058m, "withAdResumePositionUs(...)");
                this.f158792j.m137227a(adPlaybackStateM71058m);
            }
            playerM137209a.mo67382j(this.f158789g);
            this.f158792j.m137228a((AdsLoader.EventListener) null);
            this.f158793k.m137210a((Player) null);
            this.f158798p = true;
        }
    }
}
