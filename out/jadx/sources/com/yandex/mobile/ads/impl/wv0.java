package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class wv0 implements InterfaceC22544u7, gd1, InterfaceC22104n2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22349r2 f160663a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final e72 f160664b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final w32 f160665c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final vv0 f160666d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22717a f160667e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final ed1 f160668f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private InterfaceC22615v7 f160669g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private C22035m2 f160670h;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wv0$a */
    /* JADX INFO: loaded from: classes13.dex */
    private final class C22717a implements g72 {
        public C22717a() {
        }

        @Override // com.yandex.mobile.ads.impl.g72
        /* JADX INFO: renamed from: a */
        public final void mo136616a() {
            wv0.this.f160668f.m135769b();
            C22035m2 c22035m2 = wv0.this.f160670h;
            if (c22035m2 != null) {
                c22035m2.m138759c();
            }
        }

        @Override // com.yandex.mobile.ads.impl.g72
        public final void onVideoCompleted() {
            wv0.m142573e(wv0.this);
            wv0.this.f160668f.m135769b();
            wv0.this.f160664b.m135716a(null);
            InterfaceC22615v7 interfaceC22615v7 = wv0.this.f160669g;
            if (interfaceC22615v7 != null) {
                interfaceC22615v7.mo135856c();
            }
        }

        @Override // com.yandex.mobile.ads.impl.g72
        public final void onVideoError() {
            wv0.this.f160668f.m135769b();
            wv0.this.f160664b.m135716a(null);
            C22035m2 c22035m2 = wv0.this.f160670h;
            if (c22035m2 != null) {
                c22035m2.m138759c();
            }
            InterfaceC22615v7 interfaceC22615v7 = wv0.this.f160669g;
            if (interfaceC22615v7 != null) {
                interfaceC22615v7.mo135854a();
            }
        }

        @Override // com.yandex.mobile.ads.impl.g72
        public final void onVideoPaused() {
            wv0.this.f160668f.m135769b();
        }

        @Override // com.yandex.mobile.ads.impl.g72
        public final void onVideoResumed() {
            wv0.this.f160668f.m135767a();
        }
    }

    @JvmOverloads
    public wv0(@NotNull Context context, @NotNull ei0 instreamAdPlaylist, @NotNull C22349r2 adBreakStatusController, @NotNull zh0 instreamAdPlayerController, @NotNull oi0 interfaceElementsManager, @NotNull si0 instreamAdViewsHolderManager, @NotNull i72 videoPlayerController, @NotNull e72 videoPlaybackController, @NotNull w32 videoAdCreativePlaybackProxyListener, @NotNull fd1 schedulerCreator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(instreamAdPlaylist, "instreamAdPlaylist");
        Intrinsics.m151744j(adBreakStatusController, "adBreakStatusController");
        Intrinsics.m151744j(instreamAdPlayerController, "instreamAdPlayerController");
        Intrinsics.m151744j(interfaceElementsManager, "interfaceElementsManager");
        Intrinsics.m151744j(instreamAdViewsHolderManager, "instreamAdViewsHolderManager");
        Intrinsics.m151744j(videoPlayerController, "videoPlayerController");
        Intrinsics.m151744j(videoPlaybackController, "videoPlaybackController");
        Intrinsics.m151744j(videoAdCreativePlaybackProxyListener, "videoAdCreativePlaybackProxyListener");
        Intrinsics.m151744j(schedulerCreator, "schedulerCreator");
        this.f160663a = adBreakStatusController;
        this.f160664b = videoPlaybackController;
        this.f160665c = videoAdCreativePlaybackProxyListener;
        this.f160666d = new vv0(context, adBreakStatusController, instreamAdPlayerController, interfaceElementsManager, instreamAdViewsHolderManager, videoAdCreativePlaybackProxyListener);
        this.f160667e = new C22717a();
        this.f160668f = schedulerCreator.m136139a(instreamAdPlaylist, this);
    }

    /* JADX INFO: renamed from: e */
    public static final void m142573e(wv0 wv0Var) {
        C22035m2 c22035m2 = wv0Var.f160670h;
        if (c22035m2 != null) {
            c22035m2.m138756a((InterfaceC22104n2) null);
        }
        C22035m2 c22035m3 = wv0Var.f160670h;
        if (c22035m3 != null) {
            c22035m3.m138761e();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22104n2
    /* JADX INFO: renamed from: a */
    public final void mo134991a() {
    }

    @Override // com.yandex.mobile.ads.impl.gd1
    /* JADX INFO: renamed from: a */
    public final void mo136673a(@NotNull C22577uq adBreak) {
        Intrinsics.m151744j(adBreak, "adBreak");
        C22035m2 c22035m2M142243a = this.f160666d.m142243a(adBreak);
        if (!Intrinsics.m151739e(c22035m2M142243a, this.f160670h)) {
            C22035m2 c22035m2 = this.f160670h;
            if (c22035m2 != null) {
                c22035m2.m138756a((InterfaceC22104n2) null);
            }
            C22035m2 c22035m3 = this.f160670h;
            if (c22035m3 != null) {
                c22035m3.m138761e();
            }
        }
        c22035m2M142243a.m138756a(this);
        c22035m2M142243a.m138763g();
        this.f160670h = c22035m2M142243a;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22544u7
    /* JADX INFO: renamed from: a */
    public final void mo135061a(@Nullable InterfaceC22615v7 interfaceC22615v7) {
        this.f160669g = interfaceC22615v7;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22544u7
    /* JADX INFO: renamed from: a */
    public final void mo135062a(@Nullable yj0 yj0Var) {
        this.f160665c.m142294a(yj0Var);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22104n2
    /* JADX INFO: renamed from: b */
    public final void mo134992b() {
    }

    @Override // com.yandex.mobile.ads.impl.gd1
    /* JADX INFO: renamed from: b */
    public final void mo136674b(@NotNull C22577uq adBreak) {
        Intrinsics.m151744j(adBreak, "adBreak");
        C22035m2 c22035m2M142243a = this.f160666d.m142243a(adBreak);
        if (!Intrinsics.m151739e(c22035m2M142243a, this.f160670h)) {
            C22035m2 c22035m2 = this.f160670h;
            if (c22035m2 != null) {
                c22035m2.m138756a((InterfaceC22104n2) null);
            }
            C22035m2 c22035m3 = this.f160670h;
            if (c22035m3 != null) {
                c22035m3.m138761e();
            }
        }
        c22035m2M142243a.m138756a(this);
        c22035m2M142243a.m138760d();
        this.f160670h = c22035m2M142243a;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22544u7
    /* JADX INFO: renamed from: c */
    public final void mo135063c() {
        this.f160668f.m135769b();
        C22035m2 c22035m2 = this.f160670h;
        if (c22035m2 != null) {
            c22035m2.m138758b();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22104n2
    /* JADX INFO: renamed from: d */
    public final void mo134993d() {
        this.f160664b.m135718c();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22104n2
    /* JADX INFO: renamed from: e */
    public final void mo134994e() {
        this.f160670h = null;
        this.f160664b.m135720e();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22544u7
    /* JADX INFO: renamed from: f */
    public final void mo135064f() {
        this.f160668f.m135769b();
        C22035m2 c22035m2 = this.f160670h;
        if (c22035m2 != null) {
            c22035m2.m138759c();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22104n2
    /* JADX INFO: renamed from: g */
    public final void mo134995g() {
        this.f160670h = null;
        this.f160664b.m135720e();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22544u7
    public final void prepare() {
        InterfaceC22615v7 interfaceC22615v7 = this.f160669g;
        if (interfaceC22615v7 != null) {
            interfaceC22615v7.mo135855b();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22544u7
    public final void resume() {
        Unit unit;
        C22035m2 c22035m2 = this.f160670h;
        if (c22035m2 != null) {
            if (this.f160663a.m140222a()) {
                this.f160664b.m135718c();
                c22035m2.m138762f();
            } else {
                this.f160664b.m135720e();
                c22035m2.m138760d();
            }
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.f160664b.m135720e();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22544u7
    public final void start() {
        this.f160664b.m135716a(this.f160667e);
        this.f160664b.m135720e();
    }
}
