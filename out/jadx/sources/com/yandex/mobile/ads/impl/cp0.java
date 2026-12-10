package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class cp0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zh0 f151094a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hp0 f151095b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ip0 f151096c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final si0 f151097d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22035m2 f151098e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cp0$a */
    /* JADX INFO: loaded from: classes8.dex */
    private final class C21420a implements InterfaceC22104n2 {
        public C21420a() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22104n2
        /* JADX INFO: renamed from: a */
        public final void mo134991a() {
            cp0.this.f151095b.onInstreamAdBreakPrepared();
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22104n2
        /* JADX INFO: renamed from: b */
        public final void mo134992b() {
            cp0.this.f151095b.onInstreamAdBreakStarted();
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22104n2
        /* JADX INFO: renamed from: d */
        public final void mo134993d() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22104n2
        /* JADX INFO: renamed from: e */
        public final void mo134994e() {
            cp0.this.f151095b.onInstreamAdBreakCompleted();
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22104n2
        /* JADX INFO: renamed from: g */
        public final void mo134995g() {
            cp0.this.f151095b.onInstreamAdBreakError("Ad player returned error");
        }
    }

    @JvmOverloads
    public cp0(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull C22577uq instreamAdBreak, @NotNull zh0 instreamAdPlayerController, @NotNull C22349r2 adBreakStatusController, @NotNull hp0 manualPlaybackEventListener, @NotNull ip0 manualPlaybackManager, @NotNull si0 instreamAdViewsHolderManager, @NotNull C22035m2 adBreakPlaybackController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(instreamAdBreak, "instreamAdBreak");
        Intrinsics.m151744j(instreamAdPlayerController, "instreamAdPlayerController");
        Intrinsics.m151744j(adBreakStatusController, "adBreakStatusController");
        Intrinsics.m151744j(manualPlaybackEventListener, "manualPlaybackEventListener");
        Intrinsics.m151744j(manualPlaybackManager, "manualPlaybackManager");
        Intrinsics.m151744j(instreamAdViewsHolderManager, "instreamAdViewsHolderManager");
        Intrinsics.m151744j(adBreakPlaybackController, "adBreakPlaybackController");
        this.f151094a = instreamAdPlayerController;
        this.f151095b = manualPlaybackEventListener;
        this.f151096c = manualPlaybackManager;
        this.f151097d = instreamAdViewsHolderManager;
        this.f151098e = adBreakPlaybackController;
    }

    /* JADX INFO: renamed from: a */
    public final void m134985a() {
        this.f151098e.m138758b();
        this.f151094a.m143565b();
        this.f151097d.m140751b();
    }

    /* JADX INFO: renamed from: a */
    public final void m134986a(@NotNull a40 instreamAdView) {
        Intrinsics.m151744j(instreamAdView, "instreamAdView");
        cp0 cp0VarM137564a = this.f151096c.m137564a(instreamAdView);
        if (!Intrinsics.m151739e(this, cp0VarM137564a)) {
            if (cp0VarM137564a != null) {
                cp0VarM137564a.f151098e.m138759c();
                cp0VarM137564a.f151097d.m140751b();
            }
            if (this.f151096c.m137566a(this)) {
                this.f151098e.m138759c();
                this.f151097d.m140751b();
            }
            this.f151096c.m137565a(instreamAdView, this);
        }
        this.f151097d.m140750a(instreamAdView, CollectionsKt.m151042n());
        this.f151094a.m143561a();
        this.f151098e.m138763g();
    }

    /* JADX INFO: renamed from: a */
    public final void m134987a(@Nullable w32 w32Var) {
        this.f151098e.m138757a(w32Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m134988b() {
        ri0 ri0VarM140749a = this.f151097d.m140749a();
        if (ri0VarM140749a == null || ri0VarM140749a.m140343b() == null) {
            return;
        }
        this.f151098e.m138755a();
    }

    /* JADX INFO: renamed from: c */
    public final void m134989c() {
        this.f151094a.m143561a();
        this.f151098e.m138756a(new C21420a());
        this.f151098e.m138760d();
    }

    /* JADX INFO: renamed from: d */
    public final void m134990d() {
        ri0 ri0VarM140749a = this.f151097d.m140749a();
        if (ri0VarM140749a == null || ri0VarM140749a.m140343b() == null) {
            return;
        }
        this.f151098e.m138762f();
    }
}
