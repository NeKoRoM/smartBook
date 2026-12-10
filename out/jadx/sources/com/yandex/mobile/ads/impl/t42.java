package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class t42<T> implements d52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final i42<T> f158623a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final b52<T> f158624b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final l52 f158625c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final o52 f158626d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final v52 f158627e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C22874z4 f158628f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final n82 f158629g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final u42<T> f158630h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private a52 f158631i;

    /* JADX INFO: renamed from: j */
    private boolean f158632j;

    public t42(@NotNull i42 videoAdInfo, @NotNull b52 videoAdPlayer, @NotNull l52 progressTrackingManager, @NotNull o52 videoAdRenderingController, @NotNull v52 videoAdStatusController, @NotNull C22874z4 adLoadingPhasesManager, @NotNull o82 videoTracker, @NotNull u42 playbackEventsListener) {
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoAdPlayer, "videoAdPlayer");
        Intrinsics.m151744j(progressTrackingManager, "progressTrackingManager");
        Intrinsics.m151744j(videoAdRenderingController, "videoAdRenderingController");
        Intrinsics.m151744j(videoAdStatusController, "videoAdStatusController");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(playbackEventsListener, "playbackEventsListener");
        this.f158623a = videoAdInfo;
        this.f158624b = videoAdPlayer;
        this.f158625c = progressTrackingManager;
        this.f158626d = videoAdRenderingController;
        this.f158627e = videoAdStatusController;
        this.f158628f = adLoadingPhasesManager;
        this.f158629g = videoTracker;
        this.f158630h = playbackEventsListener;
    }

    @Override // com.yandex.mobile.ads.impl.d52
    /* JADX INFO: renamed from: a */
    public final void mo134947a(@NotNull lj0 playbackInfo) {
        Intrinsics.m151744j(playbackInfo, "playbackInfo");
        this.f158629g.mo137452e();
        this.f158632j = false;
        this.f158627e.m141916b(u52.f159127f);
        this.f158625c.m138391b();
        this.f158626d.m139363d();
        this.f158630h.mo134181a(this.f158623a);
        this.f158624b.mo134222a((t42) null);
        this.f158630h.mo134192j(this.f158623a);
    }

    @Override // com.yandex.mobile.ads.impl.d52
    /* JADX INFO: renamed from: a */
    public final void mo134948a(@NotNull w42 playbackInfo) {
        Intrinsics.m151744j(playbackInfo, "playbackInfo");
        this.f158632j = false;
        this.f158627e.m141916b(u52.f159128g);
        this.f158629g.mo137449b();
        this.f158625c.m138391b();
        this.f158626d.m139362c();
        this.f158630h.mo134190g(this.f158623a);
        this.f158624b.mo134222a((t42) null);
        this.f158630h.mo134192j(this.f158623a);
    }

    @Override // com.yandex.mobile.ads.impl.d52
    /* JADX INFO: renamed from: a */
    public final void mo134949a(@NotNull w42 playbackInfo, float f3) {
        Intrinsics.m151744j(playbackInfo, "playbackInfo");
        this.f158629g.mo137443a(f3);
        a52 a52Var = this.f158631i;
        if (a52Var != null) {
            a52Var.m133840a(f3);
        }
        this.f158630h.mo134182a(this.f158623a, f3);
    }

    @Override // com.yandex.mobile.ads.impl.d52
    /* JADX INFO: renamed from: a */
    public final void mo134950a(@NotNull w42 playbackInfo, @NotNull c52 videoAdPlayerError) {
        Intrinsics.m151744j(playbackInfo, "playbackInfo");
        Intrinsics.m151744j(videoAdPlayerError, "videoAdPlayerError");
        this.f158632j = false;
        this.f158627e.m141916b(this.f158627e.m141914a(u52.f159125d) ? u52.f159131j : u52.f159132k);
        this.f158625c.m138391b();
        this.f158626d.m139359a(videoAdPlayerError);
        this.f158629g.mo137446a(videoAdPlayerError);
        this.f158630h.mo134183a(this.f158623a, videoAdPlayerError);
        this.f158624b.mo134222a((t42) null);
        this.f158630h.mo134192j(this.f158623a);
    }

    @Override // com.yandex.mobile.ads.impl.d52
    /* JADX INFO: renamed from: b */
    public final void mo134951b(@NotNull w42 playbackInfo) {
        Intrinsics.m151744j(playbackInfo, "playbackInfo");
        this.f158627e.m141916b(u52.f159129h);
        if (this.f158632j) {
            this.f158629g.mo137451d();
        }
        this.f158630h.mo134185b(this.f158623a);
    }

    @Override // com.yandex.mobile.ads.impl.d52
    /* JADX INFO: renamed from: c */
    public final void mo134952c(@NotNull w42 playbackInfo) {
        Intrinsics.m151744j(playbackInfo, "playbackInfo");
        if (this.f158632j) {
            this.f158627e.m141916b(u52.f159126e);
            this.f158629g.mo137457j();
        }
    }

    @Override // com.yandex.mobile.ads.impl.d52
    /* JADX INFO: renamed from: d */
    public final void mo134953d(@NotNull w42 playbackInfo) {
        Intrinsics.m151744j(playbackInfo, "playbackInfo");
        this.f158627e.m141916b(u52.f159125d);
        this.f158628f.m143497a(EnumC22809y4.f161273t);
        this.f158630h.mo134187d(this.f158623a);
    }

    @Override // com.yandex.mobile.ads.impl.d52
    /* JADX INFO: renamed from: e */
    public final void mo134954e(@NotNull w42 playbackInfo) {
        Intrinsics.m151744j(playbackInfo, "playbackInfo");
        this.f158629g.mo137454g();
        this.f158632j = false;
        this.f158627e.m141916b(u52.f159127f);
        this.f158625c.m138391b();
        this.f158626d.m139363d();
        this.f158630h.mo134188e(this.f158623a);
        this.f158624b.mo134222a((t42) null);
        this.f158630h.mo134192j(this.f158623a);
    }

    @Override // com.yandex.mobile.ads.impl.d52
    /* JADX INFO: renamed from: f */
    public final void mo134955f(@NotNull w42 playbackInfo) {
        Intrinsics.m151744j(playbackInfo, "playbackInfo");
        if (this.f158632j) {
            this.f158627e.m141916b(u52.f159130i);
            this.f158629g.mo137453f();
        }
    }

    @Override // com.yandex.mobile.ads.impl.d52
    /* JADX INFO: renamed from: g */
    public final void mo134956g(@NotNull w42 playbackInfo) {
        Intrinsics.m151744j(playbackInfo, "playbackInfo");
        this.f158627e.m141916b(u52.f159126e);
        if (this.f158632j) {
            this.f158629g.mo137450c();
        }
        this.f158625c.m138390a();
        this.f158630h.mo134189f(this.f158623a);
    }

    @Override // com.yandex.mobile.ads.impl.d52
    /* JADX INFO: renamed from: h */
    public final void mo134957h(@NotNull w42 playbackInfo) {
        Intrinsics.m151744j(playbackInfo, "playbackInfo");
        this.f158632j = true;
        this.f158627e.m141916b(u52.f159126e);
        this.f158625c.m138390a();
        this.f158631i = new a52(this.f158624b, this.f158629g);
        this.f158630h.mo134186c(this.f158623a);
    }
}
