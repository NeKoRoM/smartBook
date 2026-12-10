package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zh0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22776xq f161917a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ai0 f161918b;

    public /* synthetic */ zh0(InterfaceC22776xq interfaceC22776xq) {
        this(interfaceC22776xq, new ai0());
    }

    @JvmOverloads
    public zh0(@NotNull InterfaceC22776xq instreamAdPlayer, @NotNull ai0 instreamAdPlayerEventsObservable) {
        Intrinsics.m151744j(instreamAdPlayer, "instreamAdPlayer");
        Intrinsics.m151744j(instreamAdPlayerEventsObservable, "instreamAdPlayerEventsObservable");
        this.f161917a = instreamAdPlayer;
        this.f161918b = instreamAdPlayerEventsObservable;
    }

    /* JADX INFO: renamed from: a */
    public final long m143560a(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        return this.f161917a.mo134883a(videoAd);
    }

    /* JADX INFO: renamed from: a */
    public final void m143561a() {
        this.f161917a.mo134884a(this.f161918b);
    }

    /* JADX INFO: renamed from: a */
    public final void m143562a(@NotNull tj0 videoAd, float f3) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f161917a.mo134885a(videoAd, f3);
    }

    /* JADX INFO: renamed from: a */
    public final void m143563a(@NotNull tj0 videoAd, @NotNull InterfaceC22854yq listener) {
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(listener, "listener");
        this.f161918b.m133984a(videoAd, listener);
    }

    /* JADX INFO: renamed from: b */
    public final long m143564b(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        return this.f161917a.mo134886b(videoAd);
    }

    /* JADX INFO: renamed from: b */
    public final void m143565b() {
        this.f161917a.mo134884a((ai0) null);
        this.f161918b.m133980a();
    }

    /* JADX INFO: renamed from: b */
    public final void m143566b(@NotNull tj0 videoAd, @NotNull InterfaceC22854yq listener) {
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(listener, "listener");
        this.f161918b.m133986b(videoAd, listener);
    }

    /* JADX INFO: renamed from: c */
    public final float m143567c(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        return this.f161917a.mo134895k(videoAd);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m143568d(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        return this.f161917a.mo134894j(videoAd);
    }

    /* JADX INFO: renamed from: e */
    public final void m143569e(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f161917a.mo134890f(videoAd);
    }

    /* JADX INFO: renamed from: f */
    public final void m143570f(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f161917a.mo134887c(videoAd);
    }

    /* JADX INFO: renamed from: g */
    public final void m143571g(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f161917a.mo134888d(videoAd);
    }

    /* JADX INFO: renamed from: h */
    public final void m143572h(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f161917a.mo134889e(videoAd);
    }

    /* JADX INFO: renamed from: i */
    public final void m143573i(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f161917a.mo134891g(videoAd);
    }

    /* JADX INFO: renamed from: j */
    public final void m143574j(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f161917a.mo134892h(videoAd);
    }

    /* JADX INFO: renamed from: k */
    public final void m143575k(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f161917a.mo134893i(videoAd);
    }
}
