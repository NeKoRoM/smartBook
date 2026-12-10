package com.yandex.mobile.ads.impl;

import android.view.View;
import android.view.ViewGroup;
import androidx.media3.common.AdOverlayInfo;
import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.AdViewProvider;
import androidx.media3.common.Player;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.ads.AdsLoader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class ui0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21839j5 f159213a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21800ij f159214b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21934kj f159215c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final vn0 f159216d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final v20 f159217e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final sd1 f159218f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final Player.Listener f159219g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final w32 f159220h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final C22113n8 f159221i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final C21714h5 f159222j;

    /* JADX INFO: renamed from: k */
    @NotNull
    private final h30 f159223k;

    /* JADX INFO: renamed from: l */
    @NotNull
    private final tc1 f159224l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private C22458sq f159225m;

    /* JADX INFO: renamed from: n */
    @Nullable
    private Player f159226n;

    /* JADX INFO: renamed from: o */
    @Nullable
    private Object f159227o;

    /* JADX INFO: renamed from: p */
    private boolean f159228p;

    /* JADX INFO: renamed from: q */
    private boolean f159229q;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ui0$a */
    /* JADX INFO: loaded from: classes5.dex */
    private final class C22561a implements vn0.InterfaceC22640b {
        public C22561a() {
        }

        @Override // com.yandex.mobile.ads.impl.vn0.InterfaceC22640b
        /* JADX INFO: renamed from: a */
        public final void mo141438a(@NotNull ViewGroup viewGroup, @NotNull List<g42> friendlyOverlays, @NotNull C22458sq loadedInstreamAd) {
            Intrinsics.m151744j(viewGroup, "viewGroup");
            Intrinsics.m151744j(friendlyOverlays, "friendlyOverlays");
            Intrinsics.m151744j(loadedInstreamAd, "loadedInstreamAd");
            ui0.this.f159229q = false;
            ui0.this.f159225m = loadedInstreamAd;
            C22458sq c22458sq = ui0.this.f159225m;
            if (c22458sq != null) {
                ui0.this.getClass();
                c22458sq.m140812b();
            }
            C21676gj c21676gjM137493a = ui0.this.f159214b.m137493a(viewGroup, friendlyOverlays, loadedInstreamAd);
            ui0.this.f159215c.m138232a(c21676gjM137493a);
            c21676gjM137493a.m136715a(ui0.this.f159220h);
            c21676gjM137493a.m136717c();
            c21676gjM137493a.m136718d();
            if (ui0.this.f159223k.m136895b()) {
                ui0.this.f159228p = true;
                ui0.m141423b(ui0.this, loadedInstreamAd);
            }
        }

        @Override // com.yandex.mobile.ads.impl.vn0.InterfaceC22640b
        /* JADX INFO: renamed from: a */
        public final void mo141439a(@NotNull String reason) {
            Intrinsics.m151744j(reason, "reason");
            ui0.this.f159229q = false;
            C21714h5 c21714h5 = ui0.this.f159222j;
            AdPlaybackState NONE = AdPlaybackState.f38783i;
            Intrinsics.m151743i(NONE, "NONE");
            c21714h5.m136900a(NONE);
        }
    }

    @JvmOverloads
    public ui0(@NotNull C21980l8 adStateDataController, @NotNull C21839j5 adPlaybackStateCreator, @NotNull C21800ij bindingControllerCreator, @NotNull C21934kj bindingControllerHolder, @NotNull vn0 loadingController, @NotNull rc1 playerStateController, @NotNull v20 exoPlayerAdPrepareHandler, @NotNull sd1 positionProviderHolder, @NotNull c30 playerListener, @NotNull w32 videoAdCreativePlaybackProxyListener, @NotNull C22113n8 adStateHolder, @NotNull C21714h5 adPlaybackStateController, @NotNull h30 currentExoPlayerProvider, @NotNull tc1 playerStateHolder) {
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
        this.f159213a = adPlaybackStateCreator;
        this.f159214b = bindingControllerCreator;
        this.f159215c = bindingControllerHolder;
        this.f159216d = loadingController;
        this.f159217e = exoPlayerAdPrepareHandler;
        this.f159218f = positionProviderHolder;
        this.f159219g = playerListener;
        this.f159220h = videoAdCreativePlaybackProxyListener;
        this.f159221i = adStateHolder;
        this.f159222j = adPlaybackStateController;
        this.f159223k = currentExoPlayerProvider;
        this.f159224l = playerStateHolder;
    }

    /* JADX INFO: renamed from: b */
    public static final void m141423b(ui0 ui0Var, C22458sq c22458sq) {
        ui0Var.f159222j.m136900a(ui0Var.f159213a.m137682a(c22458sq, ui0Var.f159227o));
    }

    /* JADX INFO: renamed from: a */
    public final void m141430a() {
        this.f159229q = false;
        this.f159228p = false;
        this.f159225m = null;
        this.f159218f.m140697a((nc1) null);
        this.f159221i.m139073a();
        this.f159221i.m139074a((ad1) null);
        this.f159215c.m138234c();
        this.f159222j.m136902b();
        this.f159216d.m142100a();
        this.f159220h.m142294a((yj0) null);
        C21676gj c21676gjM138231a = this.f159215c.m138231a();
        if (c21676gjM138231a != null) {
            c21676gjM138231a.m136717c();
        }
        C21676gj c21676gjM138231a2 = this.f159215c.m138231a();
        if (c21676gjM138231a2 != null) {
            c21676gjM138231a2.m136718d();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m141431a(int i3, int i4) {
        this.f159217e.m141865a(i3, i4);
    }

    /* JADX INFO: renamed from: a */
    public final void m141432a(int i3, int i4, @NotNull IOException exception) {
        Intrinsics.m151744j(exception, "exception");
        this.f159217e.m141866b(i3, i4, exception);
    }

    /* JADX INFO: renamed from: a */
    public final void m141433a(@Nullable ViewGroup viewGroup, @Nullable List<g42> list) {
        if (this.f159229q || this.f159225m != null || viewGroup == null) {
            return;
        }
        this.f159229q = true;
        if (list == null) {
            list = CollectionsKt.m151042n();
        }
        this.f159216d.m142101a(viewGroup, list, new C22561a());
    }

    /* JADX INFO: renamed from: a */
    public final void m141434a(@Nullable Player player) {
        this.f159226n = player;
    }

    /* JADX INFO: renamed from: a */
    public final void m141435a(@NotNull AdsLoader.EventListener eventListener, @Nullable AdViewProvider adViewProvider, @Nullable Object obj) {
        g42.EnumC21649a enumC21649a;
        Intrinsics.m151744j(eventListener, "eventListener");
        Player player = this.f159226n;
        this.f159223k.m136893a(player);
        this.f159227o = obj;
        if (player != null) {
            player.mo31919l(this.f159219g);
            this.f159222j.m136901a(eventListener);
            this.f159218f.m140697a(new nc1(player, this.f159224l));
            if (this.f159228p) {
                this.f159222j.m136900a(this.f159222j.m136899a());
                C21676gj c21676gjM138231a = this.f159215c.m138231a();
                if (c21676gjM138231a != null) {
                    c21676gjM138231a.m136714a();
                    return;
                }
                return;
            }
            C22458sq c22458sq = this.f159225m;
            if (c22458sq != null) {
                this.f159222j.m136900a(this.f159213a.m137682a(c22458sq, this.f159227o));
                return;
            }
            if (adViewProvider != null) {
                ViewGroup adViewGroup = adViewProvider.getAdViewGroup();
                ArrayList arrayList = new ArrayList();
                for (AdOverlayInfo adOverlayInfo : adViewProvider.getAdOverlayInfos()) {
                    Intrinsics.m151741g(adOverlayInfo);
                    Intrinsics.m151744j(adOverlayInfo, "adOverlayInfo");
                    View view = adOverlayInfo.f38780a;
                    Intrinsics.m151743i(view, "view");
                    int i3 = adOverlayInfo.f38781b;
                    if (i3 == 1) {
                        enumC21649a = g42.EnumC21649a.f152664b;
                    } else if (i3 != 2) {
                        enumC21649a = i3 != 4 ? g42.EnumC21649a.f152667e : g42.EnumC21649a.f152666d;
                    } else {
                        enumC21649a = g42.EnumC21649a.f152665c;
                    }
                    arrayList.add(new g42(view, enumC21649a, adOverlayInfo.f38782c));
                }
                m141433a(adViewGroup, arrayList);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m141436a(@Nullable lf2 lf2Var) {
        this.f159220h.m142294a(lf2Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m141437b() {
        Player playerM136892a = this.f159223k.m136892a();
        if (playerM136892a != null) {
            if (this.f159225m != null) {
                long jM32936G0 = Util.m32936G0(playerM136892a.getCurrentPosition());
                if (!playerM136892a.isPlayingAd()) {
                    jM32936G0 = 0;
                }
                AdPlaybackState adPlaybackStateM31743m = this.f159222j.m136899a().m31743m(jM32936G0);
                Intrinsics.m151743i(adPlaybackStateM31743m, "withAdResumePositionUs(...)");
                this.f159222j.m136900a(adPlaybackStateM31743m);
            }
            playerM136892a.mo31918k(this.f159219g);
            this.f159222j.m136901a((AdsLoader.EventListener) null);
            this.f159223k.m136893a((Player) null);
            this.f159228p = true;
        }
    }
}
