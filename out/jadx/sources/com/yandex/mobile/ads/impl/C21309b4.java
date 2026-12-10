package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.b4 */
/* JADX INFO: loaded from: classes12.dex */
public final class C21309b4 implements u42<tj0> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21712h3 f150195a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22653vs f150196b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private C22540u3 f150197c;

    public C21309b4(@NotNull C21712h3 adCreativePlaybackEventController, @NotNull InterfaceC22653vs currentAdCreativePlaybackEventListener) {
        Intrinsics.m151744j(adCreativePlaybackEventController, "adCreativePlaybackEventController");
        Intrinsics.m151744j(currentAdCreativePlaybackEventListener, "currentAdCreativePlaybackEventListener");
        this.f150195a = adCreativePlaybackEventController;
        this.f150196b = currentAdCreativePlaybackEventListener;
    }

    /* JADX INFO: renamed from: h */
    private final boolean m134180h(i42<tj0> i42Var) {
        C22540u3 c22540u3 = this.f150197c;
        return Intrinsics.m151739e(c22540u3 != null ? c22540u3.m141345b() : null, i42Var);
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: a */
    public final void mo134181a(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f150195a.m136888f(videoAdInfo.m137222d());
        if (m134180h(videoAdInfo)) {
            this.f150196b.mo133822a(videoAdInfo);
        }
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: a */
    public final void mo134182a(@NotNull i42<tj0> videoAdInfo, float f3) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f150195a.m136883a(videoAdInfo.m137222d(), f3);
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: a */
    public final void mo134183a(@NotNull i42<tj0> videoAdInfo, @NotNull c52 videoAdPlayerError) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoAdPlayerError, "videoAdPlayerError");
        this.f150195a.m136884b(videoAdInfo.m137222d());
        if (m134180h(videoAdInfo)) {
            this.f150196b.mo133823a(videoAdInfo, videoAdPlayerError);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m134184a(@Nullable C22540u3 c22540u3) {
        this.f150197c = c22540u3;
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: b */
    public final void mo134185b(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f150195a.m136885c(videoAdInfo.m137222d());
        if (m134180h(videoAdInfo)) {
            this.f150196b.mo133824b(videoAdInfo);
        }
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: c */
    public final void mo134186c(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f150195a.m136889g(videoAdInfo.m137222d());
        if (m134180h(videoAdInfo)) {
            this.f150196b.mo133825c(videoAdInfo);
        }
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: d */
    public final void mo134187d(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f150195a.m136886d(videoAdInfo.m137222d());
        if (m134180h(videoAdInfo)) {
            this.f150196b.mo133826d(videoAdInfo);
        }
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: e */
    public final void mo134188e(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f150195a.m136890h(videoAdInfo.m137222d());
        if (m134180h(videoAdInfo)) {
            this.f150196b.mo133827e(videoAdInfo);
        }
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: f */
    public final void mo134189f(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f150195a.m136887e(videoAdInfo.m137222d());
        if (m134180h(videoAdInfo)) {
            this.f150196b.mo133828f(videoAdInfo);
        }
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: g */
    public final void mo134190g(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f150195a.m136882a(videoAdInfo.m137222d());
        if (m134180h(videoAdInfo)) {
            this.f150196b.mo133829g(videoAdInfo);
        }
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: i */
    public final void mo134191i(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        this.f150195a.m136891i(videoAdInfo.m137222d());
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: j */
    public final void mo134192j(@NotNull i42<tj0> videoAdInfo) {
        C21450d4 c21450d4M141343a;
        rj0 rj0VarM135221a;
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        C22540u3 c22540u3 = this.f150197c;
        if (c22540u3 != null && (c21450d4M141343a = c22540u3.m141343a(videoAdInfo)) != null && (rj0VarM135221a = c21450d4M141343a.m135221a()) != null) {
            rj0VarM135221a.m140348e();
        }
        this.f150195a.m136881a();
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: k */
    public final void mo134193k(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
    }

    @Override // com.yandex.mobile.ads.impl.u42
    /* JADX INFO: renamed from: l */
    public final void mo134194l(@NotNull i42<tj0> videoAdInfo) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
    }
}
