package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class t51 implements s42 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final f51 f158640a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final w62 f158641b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final v42 f158642c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final i22<v51> f158643d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private y42 f158644e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.t51$a */
    /* JADX INFO: loaded from: classes3.dex */
    private final class C22484a implements u42<v51> {
        public C22484a() {
        }

        /* JADX INFO: renamed from: a */
        private final void m140987a() {
            y42 y42Var = t51.this.f158644e;
            if (y42Var != null) {
                y42Var.mo142392b();
            }
        }

        @Override // com.yandex.mobile.ads.impl.u42
        /* JADX INFO: renamed from: a */
        public final void mo134181a(@NotNull i42<v51> videoAdPlaybackInfo) {
            Intrinsics.m151744j(videoAdPlaybackInfo, "videoAdPlaybackInfo");
            m140987a();
        }

        @Override // com.yandex.mobile.ads.impl.u42
        /* JADX INFO: renamed from: a */
        public final void mo134182a(@NotNull i42<v51> videoAdPlaybackInfo, float f3) {
            Intrinsics.m151744j(videoAdPlaybackInfo, "videoAdPlaybackInfo");
        }

        @Override // com.yandex.mobile.ads.impl.u42
        /* JADX INFO: renamed from: a */
        public final void mo134183a(@NotNull i42<v51> videoAdPlaybackInfo, @NotNull c52 videoAdPlayerError) {
            Intrinsics.m151744j(videoAdPlaybackInfo, "videoAdPlaybackInfo");
            Intrinsics.m151744j(videoAdPlayerError, "videoAdPlayerError");
            t51.this.f158640a.mo136093a(videoAdPlayerError);
            y42 y42Var = t51.this.f158644e;
            if (y42Var != null) {
                y42Var.mo142390a();
            }
        }

        @Override // com.yandex.mobile.ads.impl.u42
        /* JADX INFO: renamed from: b */
        public final void mo134185b(@NotNull i42<v51> videoAdPlaybackInfo) {
            Intrinsics.m151744j(videoAdPlaybackInfo, "videoAdPlaybackInfo");
        }

        @Override // com.yandex.mobile.ads.impl.u42
        /* JADX INFO: renamed from: c */
        public final void mo134186c(@NotNull i42<v51> videoAdPlaybackInfo) {
            Intrinsics.m151744j(videoAdPlaybackInfo, "videoAdPlaybackInfo");
            t51.this.f158642c.m141907b();
            y42 y42Var = t51.this.f158644e;
            if (y42Var != null) {
                y42Var.mo142393c();
            }
        }

        @Override // com.yandex.mobile.ads.impl.u42
        /* JADX INFO: renamed from: d */
        public final void mo134187d(@NotNull i42<v51> videoAdPlaybackInfo) {
            Intrinsics.m151744j(videoAdPlaybackInfo, "videoAdPlaybackInfo");
            t51.this.f158643d.m137202c();
        }

        @Override // com.yandex.mobile.ads.impl.u42
        /* JADX INFO: renamed from: e */
        public final void mo134188e(@NotNull i42<v51> videoAdPlaybackInfo) {
            Intrinsics.m151744j(videoAdPlaybackInfo, "videoAdPlaybackInfo");
            m140987a();
        }

        @Override // com.yandex.mobile.ads.impl.u42
        /* JADX INFO: renamed from: f */
        public final void mo134189f(@NotNull i42<v51> videoAdPlaybackInfo) {
            Intrinsics.m151744j(videoAdPlaybackInfo, "videoAdPlaybackInfo");
        }

        @Override // com.yandex.mobile.ads.impl.u42
        /* JADX INFO: renamed from: g */
        public final void mo134190g(@NotNull i42<v51> videoAdPlaybackInfo) {
            Intrinsics.m151744j(videoAdPlaybackInfo, "videoAdPlaybackInfo");
            t51.this.f158642c.m141906a();
            m140987a();
        }

        @Override // com.yandex.mobile.ads.impl.u42
        /* JADX INFO: renamed from: i */
        public final void mo134191i(@NotNull i42<v51> videoAdPlaybackInfo) {
            Intrinsics.m151744j(videoAdPlaybackInfo, "videoAdPlaybackInfo");
        }

        @Override // com.yandex.mobile.ads.impl.u42
        /* JADX INFO: renamed from: j */
        public final void mo134192j(@NotNull i42<v51> videoAdInfo) {
            Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        }

        @Override // com.yandex.mobile.ads.impl.u42
        /* JADX INFO: renamed from: k */
        public final void mo134193k(@NotNull i42<v51> videoAdPlaybackInfo) {
            Intrinsics.m151744j(videoAdPlaybackInfo, "videoAdPlaybackInfo");
            t51.this.f158641b.mo135458h();
        }

        @Override // com.yandex.mobile.ads.impl.u42
        /* JADX INFO: renamed from: l */
        public final void mo134194l(@NotNull i42<v51> videoAdPlaybackInfo) {
            Intrinsics.m151744j(videoAdPlaybackInfo, "videoAdPlaybackInfo");
            t51.this.f158641b.mo135454d();
        }
    }

    public /* synthetic */ t51(Context context, C21976l7 c21976l7, C21645g3 c21645g3, f51 f51Var, i42 i42Var, n61 n61Var, z42 z42Var, o82 o82Var, i52 i52Var, w62 w62Var) {
        this(context, c21976l7, c21645g3, f51Var, i42Var, n61Var, z42Var, o82Var, i52Var, w62Var, new v42(context, c21645g3, z42Var));
    }

    public t51(@NotNull Context context, @NotNull C21976l7 adResponse, @NotNull C21645g3 adConfiguration, @NotNull f51 videoAdPlayer, @NotNull i42 videoAdInfo, @NotNull n61 videoViewProvider, @NotNull z42 playbackParametersProvider, @NotNull o82 videoTracker, @NotNull i52 progressEventsObservable, @NotNull w62 videoImpressionTrackingListener, @NotNull v42 playbackEventsReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(videoAdPlayer, "videoAdPlayer");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoViewProvider, "videoViewProvider");
        Intrinsics.m151744j(playbackParametersProvider, "playbackParametersProvider");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(progressEventsObservable, "progressEventsObservable");
        Intrinsics.m151744j(videoImpressionTrackingListener, "videoImpressionTrackingListener");
        Intrinsics.m151744j(playbackEventsReporter, "playbackEventsReporter");
        this.f158640a = videoAdPlayer;
        this.f158641b = videoImpressionTrackingListener;
        this.f158642c = playbackEventsReporter;
        i22<v51> i22Var = new i22<>(context, adConfiguration, new h51(videoAdPlayer), videoViewProvider, videoAdInfo, new a61(videoViewProvider), new v52(), videoTracker, progressEventsObservable, new C22484a(), adResponse);
        this.f158643d = i22Var;
        i22Var.m137200a(playbackParametersProvider);
    }

    @Override // com.yandex.mobile.ads.impl.s42
    /* JADX INFO: renamed from: a */
    public final void mo134946a(@Nullable y42 y42Var) {
        this.f158644e = y42Var;
    }

    @Override // com.yandex.mobile.ads.impl.s42
    public final void play() {
        this.f158643d.m137203d();
    }

    @Override // com.yandex.mobile.ads.impl.s42
    public final void stop() {
        this.f158643d.m137201b();
        this.f158640a.mo136091a();
    }
}
