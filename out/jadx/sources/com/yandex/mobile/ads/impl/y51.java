package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class y51 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final z62 f161294a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final s82 f161295b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final u51 f161296c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final er1 f161297d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final g51 f161298e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final hf1 f161299f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final k61 f161300g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final wb1 f161301h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final wb1 f161302i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final vi1 f161303j;

    /* JADX INFO: renamed from: k */
    @NotNull
    private final C22814a f161304k;

    /* JADX INFO: renamed from: l */
    @NotNull
    private final so0 f161305l;

    /* JADX INFO: renamed from: m */
    @Nullable
    private wb1 f161306m;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y51$a */
    /* JADX INFO: loaded from: classes12.dex */
    final class C22814a implements y42 {
        public C22814a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m143095a(y51 this$0) {
            Intrinsics.m151744j(this$0, "this$0");
            y51.m143085a(this$0, this$0.f161301h);
        }

        @Override // com.yandex.mobile.ads.impl.y42
        /* JADX INFO: renamed from: a */
        public final void mo142390a() {
            y51.this.f161296c.mo134726a();
        }

        @Override // com.yandex.mobile.ads.impl.y42
        /* JADX INFO: renamed from: b */
        public final void mo142392b() {
            y51.this.f161306m = null;
            er1 er1Var = y51.this.f161297d;
            if (er1Var == null || !er1Var.m135952c()) {
                y51.this.f161303j.m142010a();
            } else {
                so0 so0Var = y51.this.f161305l;
                final y51 y51Var = y51.this;
                so0Var.m140795a(new Runnable() { // from class: com.yandex.mobile.ads.impl.ly2
                    @Override // java.lang.Runnable
                    public final void run() {
                        y51.C22814a.m143095a(y51Var);
                    }
                });
            }
            y51.this.f161296c.mo134728b();
        }

        @Override // com.yandex.mobile.ads.impl.y42
        /* JADX INFO: renamed from: c */
        public final void mo142393c() {
            j61 j61VarM142356b = y51.this.f161295b.m142356b();
            if (j61VarM142356b != null) {
                j61VarM142356b.setClickable(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.y51$b */
    private final class C22815b implements bj1 {
        public C22815b() {
        }

        @Override // com.yandex.mobile.ads.impl.bj1
        /* JADX INFO: renamed from: a */
        public final void mo134511a(@NotNull j61 nativeVideoView) {
            Intrinsics.m151744j(nativeVideoView, "nativeVideoView");
            y51 y51Var = y51.this;
            y51.m143085a(y51Var, y51Var.f161301h);
        }
    }

    public y51(@NotNull Context context, @NotNull C21976l7 adResponse, @NotNull C21645g3 adConfiguration, @NotNull f51 videoAdPlayer, @NotNull i42 videoAdInfo, @NotNull z62 videoOptions, @NotNull s82 videoViewAdapter, @NotNull z42 playbackParametersProvider, @NotNull o82 videoTracker, @NotNull w62 impressionTrackingListener, @NotNull u51 nativeVideoPlaybackEventListener, @Nullable er1 er1Var) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(videoAdPlayer, "videoAdPlayer");
        Intrinsics.m151744j(videoAdInfo, "videoAdInfo");
        Intrinsics.m151744j(videoOptions, "videoOptions");
        Intrinsics.m151744j(videoViewAdapter, "videoViewAdapter");
        Intrinsics.m151744j(playbackParametersProvider, "playbackParametersProvider");
        Intrinsics.m151744j(videoTracker, "videoTracker");
        Intrinsics.m151744j(impressionTrackingListener, "impressionTrackingListener");
        Intrinsics.m151744j(nativeVideoPlaybackEventListener, "nativeVideoPlaybackEventListener");
        this.f161294a = videoOptions;
        this.f161295b = videoViewAdapter;
        this.f161296c = nativeVideoPlaybackEventListener;
        this.f161297d = er1Var;
        this.f161303j = new vi1(videoViewAdapter, new C22815b());
        this.f161304k = new C22814a();
        this.f161305l = new so0();
        n61 n61Var = new n61(videoViewAdapter);
        this.f161298e = new g51(videoAdPlayer);
        this.f161300g = new k61(videoAdPlayer);
        i52 i52Var = new i52();
        new k51(videoViewAdapter, videoAdPlayer, n61Var, nativeVideoPlaybackEventListener).m137931a(i52Var);
        t51 t51Var = new t51(context, adResponse, adConfiguration, videoAdPlayer, videoAdInfo, n61Var, playbackParametersProvider, videoTracker, i52Var, impressionTrackingListener);
        cj1 cj1Var = new cj1(videoAdPlayer, videoAdInfo, i52Var);
        l61 l61Var = new l61(videoAdPlayer, videoOptions);
        hf1 hf1Var = new hf1();
        this.f161299f = hf1Var;
        this.f161302i = new wb1(videoViewAdapter, t51Var, l61Var, hf1Var);
        this.f161301h = new wb1(videoViewAdapter, cj1Var, l61Var, hf1Var);
    }

    /* JADX INFO: renamed from: a */
    public static final void m143085a(y51 y51Var, wb1 wb1Var) {
        y51Var.f161306m = wb1Var;
        if (wb1Var != null) {
            wb1Var.m142389a(y51Var.f161304k);
        }
        wb1 wb1Var2 = y51Var.f161306m;
        if (wb1Var2 != null) {
            wb1Var2.m142387a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m143092a() {
        j61 j61VarM142356b = this.f161295b.m142356b();
        if (j61VarM142356b != null) {
            j61VarM142356b.setClickable(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m143093a(@NotNull j61 nativeVideoView) {
        Intrinsics.m151744j(nativeVideoView, "nativeVideoView");
        this.f161298e.m136598a(this.f161294a);
        this.f161300g.m137935a(nativeVideoView);
        c72 placeholderView = nativeVideoView.m137687b();
        this.f161299f.getClass();
        Intrinsics.m151744j(placeholderView, "placeholderView");
        placeholderView.m134736a().setVisibility(0);
        wb1 wb1Var = this.f161302i;
        this.f161306m = wb1Var;
        if (wb1Var != null) {
            wb1Var.m142389a(this.f161304k);
        }
        wb1 wb1Var2 = this.f161306m;
        if (wb1Var2 != null) {
            wb1Var2.m142387a();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m143094b(@NotNull j61 nativeVideoView) {
        Intrinsics.m151744j(nativeVideoView, "nativeVideoView");
        wb1 wb1Var = this.f161306m;
        if (wb1Var != null) {
            wb1Var.m142388a(nativeVideoView);
        }
        this.f161300g.m137936b(nativeVideoView);
    }
}
