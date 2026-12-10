package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class cj1 implements s42 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final f51 f151043a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final i42<v51> f151044b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final l52 f151045c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21412a f151046d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private y42 f151047e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cj1$a */
    /* JADX INFO: loaded from: classes.dex */
    private final class C21412a implements d52 {
        public C21412a() {
        }

        @Override // com.yandex.mobile.ads.impl.d52
        /* JADX INFO: renamed from: a */
        public final void mo134947a(@NotNull lj0 playbackInfo) {
            Intrinsics.m151744j(playbackInfo, "playbackInfo");
            cj1.this.f151045c.m138391b();
            cj1.this.f151043a.mo136094a((d52) null);
        }

        @Override // com.yandex.mobile.ads.impl.d52
        /* JADX INFO: renamed from: a */
        public final void mo134948a(@NotNull w42 playbackInfo) {
            Intrinsics.m151744j(playbackInfo, "playbackInfo");
            cj1.this.f151045c.m138391b();
            cj1.this.f151043a.mo136094a((d52) null);
            y42 y42Var = cj1.this.f151047e;
            if (y42Var != null) {
                y42Var.mo142392b();
            }
        }

        @Override // com.yandex.mobile.ads.impl.d52
        /* JADX INFO: renamed from: a */
        public final void mo134949a(@NotNull w42 playbackInfo, float f3) {
            Intrinsics.m151744j(playbackInfo, "playbackInfo");
        }

        @Override // com.yandex.mobile.ads.impl.d52
        /* JADX INFO: renamed from: a */
        public final void mo134950a(@NotNull w42 playbackInfo, @NotNull c52 videoAdPlayerError) {
            Intrinsics.m151744j(playbackInfo, "playbackInfo");
            Intrinsics.m151744j(videoAdPlayerError, "videoAdPlayerError");
            cj1.this.f151045c.m138391b();
            cj1.this.f151043a.mo136094a((d52) null);
            cj1.this.f151043a.mo136093a(videoAdPlayerError);
        }

        @Override // com.yandex.mobile.ads.impl.d52
        /* JADX INFO: renamed from: b */
        public final void mo134951b(@NotNull w42 playbackInfo) {
            Intrinsics.m151744j(playbackInfo, "playbackInfo");
        }

        @Override // com.yandex.mobile.ads.impl.d52
        /* JADX INFO: renamed from: c */
        public final void mo134952c(@NotNull w42 playbackInfo) {
            Intrinsics.m151744j(playbackInfo, "playbackInfo");
        }

        @Override // com.yandex.mobile.ads.impl.d52
        /* JADX INFO: renamed from: d */
        public final void mo134953d(@NotNull w42 playbackInfo) {
            Intrinsics.m151744j(playbackInfo, "playbackInfo");
            cj1.this.f151043a.mo136098c();
        }

        @Override // com.yandex.mobile.ads.impl.d52
        /* JADX INFO: renamed from: e */
        public final void mo134954e(@NotNull w42 playbackInfo) {
            Intrinsics.m151744j(playbackInfo, "playbackInfo");
            cj1.this.f151045c.m138391b();
            cj1.this.f151043a.mo136094a((d52) null);
        }

        @Override // com.yandex.mobile.ads.impl.d52
        /* JADX INFO: renamed from: f */
        public final void mo134955f(@NotNull w42 playbackInfo) {
            Intrinsics.m151744j(playbackInfo, "playbackInfo");
        }

        @Override // com.yandex.mobile.ads.impl.d52
        /* JADX INFO: renamed from: g */
        public final void mo134956g(@NotNull w42 playbackInfo) {
            Intrinsics.m151744j(playbackInfo, "playbackInfo");
        }

        @Override // com.yandex.mobile.ads.impl.d52
        /* JADX INFO: renamed from: h */
        public final void mo134957h(@NotNull w42 playbackInfo) {
            Intrinsics.m151744j(playbackInfo, "playbackInfo");
            cj1.this.f151045c.m138390a();
            y42 y42Var = cj1.this.f151047e;
            if (y42Var != null) {
                y42Var.mo142393c();
            }
        }
    }

    public /* synthetic */ cj1(f51 f51Var, i42 i42Var, i52 i52Var) {
        h51 h51Var = new h51(f51Var);
        this(f51Var, i42Var, i52Var, h51Var, new l52(h51Var, i52Var));
    }

    @JvmOverloads
    public cj1(@NotNull f51 nativeVideoAdPlayer, @NotNull i42<v51> videoAdInfo, @NotNull i52 videoAdProgressEventsObservable, @NotNull b52<?> videoAdPlayer, @NotNull l52 videoAdProgressTrackingManager) {
        Intrinsics.m151744j(nativeVideoAdPlayer, "nativeVideoAdPlayer");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoAdProgressEventsObservable, "videoAdProgressEventsObservable");
        Intrinsics.m151744j(videoAdPlayer, "videoAdPlayer");
        Intrinsics.m151744j(videoAdProgressTrackingManager, "videoAdProgressTrackingManager");
        this.f151043a = nativeVideoAdPlayer;
        this.f151044b = videoAdInfo;
        this.f151045c = videoAdProgressTrackingManager;
        this.f151046d = new C21412a();
    }

    @Override // com.yandex.mobile.ads.impl.s42
    /* JADX INFO: renamed from: a */
    public final void mo134946a(@Nullable y42 y42Var) {
        this.f151047e = y42Var;
    }

    @Override // com.yandex.mobile.ads.impl.s42
    public final void play() {
        this.f151043a.mo136094a(this.f151046d);
        this.f151043a.mo136095a(this.f151044b.m137222d());
    }

    @Override // com.yandex.mobile.ads.impl.s42
    public final void stop() {
        this.f151045c.m138391b();
        this.f151043a.pauseAd();
        this.f151043a.mo136091a();
    }
}
