package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class qj0 implements b52<tj0> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final tj0 f157325a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final zh0 f157326b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private C22321a f157327c;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qj0$a */
    /* JADX INFO: loaded from: classes11.dex */
    private static final class C22321a implements InterfaceC22854yq {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final d52 f157328a;

        public C22321a(@NotNull t42 listener) {
            Intrinsics.m151744j(listener, "listener");
            this.f157328a = listener;
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
        /* JADX INFO: renamed from: a */
        public final void mo133981a(@NotNull tj0 videoAd) {
            Intrinsics.m151744j(videoAd, "videoAd");
            this.f157328a.mo134947a(videoAd.m141114f());
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
        /* JADX INFO: renamed from: a */
        public final void mo133982a(@NotNull tj0 videoAd, float f3) {
            Intrinsics.m151744j(videoAd, "videoAd");
            this.f157328a.mo134949a(videoAd.m141114f(), f3);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
        /* JADX INFO: renamed from: a */
        public final void mo133983a(@NotNull tj0 videoAd, @NotNull c52 error) {
            Intrinsics.m151744j(videoAd, "videoAd");
            Intrinsics.m151744j(error, "error");
            this.f157328a.mo134950a(videoAd.m141114f(), error);
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
        /* JADX INFO: renamed from: b */
        public final void mo133985b(@NotNull tj0 videoAd) {
            Intrinsics.m151744j(videoAd, "videoAd");
            this.f157328a.mo134951b(videoAd.m141114f());
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
        /* JADX INFO: renamed from: c */
        public final void mo133987c(@NotNull tj0 videoAd) {
            Intrinsics.m151744j(videoAd, "videoAd");
            this.f157328a.mo134957h(videoAd.m141114f());
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
        /* JADX INFO: renamed from: d */
        public final void mo133988d(@NotNull tj0 videoAd) {
            Intrinsics.m151744j(videoAd, "videoAd");
            this.f157328a.mo134956g(videoAd.m141114f());
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
        /* JADX INFO: renamed from: e */
        public final void mo133989e(@NotNull tj0 videoAd) {
            Intrinsics.m151744j(videoAd, "videoAd");
            this.f157328a.mo134954e(videoAd.m141114f());
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
        /* JADX INFO: renamed from: f */
        public final void mo133990f(@NotNull tj0 videoAd) {
            Intrinsics.m151744j(videoAd, "videoAd");
            this.f157328a.mo134948a((w42) videoAd.m141114f());
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
        /* JADX INFO: renamed from: g */
        public final void mo133991g(@NotNull tj0 videoAd) {
            Intrinsics.m151744j(videoAd, "videoAd");
            this.f157328a.mo134953d(videoAd.m141114f());
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
        /* JADX INFO: renamed from: h */
        public final void mo133992h(@NotNull tj0 videoAd) {
            Intrinsics.m151744j(videoAd, "videoAd");
            this.f157328a.mo134952c(videoAd.m141114f());
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22854yq
        /* JADX INFO: renamed from: i */
        public final void mo133993i(@NotNull tj0 videoAd) {
            Intrinsics.m151744j(videoAd, "videoAd");
            this.f157328a.mo134955f(videoAd.m141114f());
        }
    }

    public qj0(@NotNull tj0 instreamVideoAd, @NotNull zh0 instreamAdPlayerController) {
        Intrinsics.m151744j(instreamVideoAd, "instreamVideoAd");
        Intrinsics.m151744j(instreamAdPlayerController, "instreamAdPlayerController");
        this.f157325a = instreamVideoAd;
        this.f157326b = instreamAdPlayerController;
    }

    @Override // com.yandex.mobile.ads.impl.b52
    /* JADX INFO: renamed from: a */
    public final void mo134220a() {
        this.f157326b.m143575k(this.f157325a);
    }

    /* JADX INFO: renamed from: a */
    public final void m140081a(float f3) {
        this.f157326b.m143562a(this.f157325a, f3);
    }

    @Override // com.yandex.mobile.ads.impl.b52
    /* JADX INFO: renamed from: a */
    public final void mo134221a(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f157326b.m143571g(videoAdInfo.m137222d());
    }

    @Override // com.yandex.mobile.ads.impl.b52
    /* JADX INFO: renamed from: a */
    public final void mo134222a(@Nullable t42 t42Var) {
        C22321a c22321a = this.f157327c;
        if (c22321a != null) {
            this.f157326b.m143566b(this.f157325a, c22321a);
            this.f157327c = null;
        }
        if (t42Var != null) {
            C22321a c22321a2 = new C22321a(t42Var);
            this.f157326b.m143563a(this.f157325a, c22321a2);
            this.f157327c = c22321a2;
        }
    }

    @Override // com.yandex.mobile.ads.impl.b52
    /* JADX INFO: renamed from: b */
    public final long mo134223b() {
        return this.f157326b.m143560a(this.f157325a);
    }

    @Override // com.yandex.mobile.ads.impl.b52
    /* JADX INFO: renamed from: c */
    public final void mo134224c() {
        this.f157326b.m143570f(this.f157325a);
    }

    /* JADX INFO: renamed from: d */
    public final void m140082d() {
        this.f157326b.m143572h(this.f157325a);
    }

    /* JADX INFO: renamed from: e */
    public final void m140083e() {
        this.f157326b.m143574j(this.f157325a);
    }

    @Override // com.yandex.mobile.ads.impl.b52
    public final long getAdPosition() {
        return this.f157326b.m143564b(this.f157325a);
    }

    @Override // com.yandex.mobile.ads.impl.b52
    public final float getVolume() {
        return this.f157326b.m143567c(this.f157325a);
    }

    @Override // com.yandex.mobile.ads.impl.b52
    public final boolean isPlayingAd() {
        return this.f157326b.m143568d(this.f157325a);
    }

    @Override // com.yandex.mobile.ads.impl.b52
    public final void pauseAd() {
        this.f157326b.m143569e(this.f157325a);
    }

    @Override // com.yandex.mobile.ads.impl.b52
    public final void resumeAd() {
        this.f157326b.m143573i(this.f157325a);
    }
}
