package com.yandex.mobile.ads.impl;

import android.view.TextureView;
import com.monetization.ads.exo.metadata.Metadata;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class p30 implements f51 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final u20 f156567a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final is0 f156568b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final o72 f156569c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final e51 f156570d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final x72 f156571e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C22225a f156572f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final g30 f156573g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private v51 f156574h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private d52 f156575i;

    /* JADX INFO: renamed from: j */
    private boolean f156576j;

    /* JADX INFO: renamed from: k */
    private boolean f156577k;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.p30$a */
    /* JADX INFO: loaded from: classes11.dex */
    private final class C22225a implements gc1.InterfaceC21664b {

        /* JADX INFO: renamed from: a */
        private boolean f156578a;

        /* JADX INFO: renamed from: b */
        private boolean f156579b;

        /* JADX INFO: renamed from: c */
        private boolean f156580c;

        public C22225a() {
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo136652a(int i3) {
            sk2.m140755a(this, i3);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo136653a(Metadata metadata) {
            sk2.m140756b(this, metadata);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo136654a(ac1 ac1Var) {
            sk2.m140757c(this, ac1Var);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo136655a(d82 d82Var) {
            sk2.m140758d(this, d82Var);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo136656a(gc1.C21663a c21663a) {
            sk2.m140759e(this, c21663a);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo136657a(gc1.C21665c c21665c, gc1.C21665c c21665c2, int i3) {
            sk2.m140760f(this, c21665c, c21665c2, i3);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo136658a(C22280py c22280py) {
            sk2.m140761g(this, c22280py);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo136659a(rr0 rr0Var, int i3) {
            sk2.m140762h(this, rr0Var, i3);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo136660a(sz1 sz1Var) {
            sk2.m140763i(this, sz1Var);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo136661a(t20 t20Var) {
            sk2.m140764j(this, t20Var);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo136662a(ur0 ur0Var) {
            sk2.m140765k(this, ur0Var);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo136663a(C22580us c22580us) {
            sk2.m140766l(this, c22580us);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo136664a(boolean z2, int i3) {
            sk2.m140767m(this, z2, i3);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        /* JADX INFO: renamed from: b */
        public final void mo136665b(@NotNull t20 error) {
            Intrinsics.m151744j(error, "error");
            this.f156578a = false;
            p30.this.f156573g.m136580b();
            p30.this.f156567a.stop();
            p30.this.f156569c.m139377a(error.getMessage());
            d52 d52Var = p30.this.f156575i;
            w42 w42Var = p30.this.f156574h;
            if (d52Var == null || w42Var == null) {
                return;
            }
            p30.this.f156570d.getClass();
            d52Var.mo134950a(w42Var, e51.m135697a(error));
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        public /* synthetic */ void onCues(List list) {
            sk2.m140769o(this, list);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        public /* synthetic */ void onIsLoadingChanged(boolean z2) {
            sk2.m140770p(this, z2);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        public final void onIsPlayingChanged(boolean z2) {
            if (!z2) {
                if (this.f156579b) {
                    return;
                }
                this.f156580c = true;
                d52 d52Var = p30.this.f156575i;
                w42 w42Var = p30.this.f156574h;
                if (d52Var == null || w42Var == null) {
                    return;
                }
                d52Var.mo134951b(w42Var);
                return;
            }
            if (!this.f156578a) {
                d52 d52Var2 = p30.this.f156575i;
                w42 w42Var2 = p30.this.f156574h;
                if (d52Var2 == null || w42Var2 == null) {
                    return;
                }
                this.f156578a = true;
                d52Var2.mo134957h(w42Var2);
                return;
            }
            if (this.f156580c) {
                this.f156580c = false;
                d52 d52Var3 = p30.this.f156575i;
                w42 w42Var3 = p30.this.f156574h;
                if (d52Var3 == null || w42Var3 == null) {
                    return;
                }
                d52Var3.mo134956g(w42Var3);
            }
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        public /* synthetic */ void onPlayWhenReadyChanged(boolean z2, int i3) {
            sk2.m140772r(this, z2, i3);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        public final void onPlaybackStateChanged(int i3) {
            if (i3 == 2) {
                this.f156579b = true;
                d52 d52Var = p30.this.f156575i;
                w42 w42Var = p30.this.f156574h;
                if (d52Var == null || w42Var == null) {
                    return;
                }
                d52Var.mo134955f(w42Var);
                return;
            }
            if (i3 != 3) {
                if (i3 != 4) {
                    return;
                }
                this.f156578a = false;
                d52 d52Var2 = p30.this.f156575i;
                w42 w42Var2 = p30.this.f156574h;
                if (d52Var2 == null || w42Var2 == null) {
                    return;
                }
                d52Var2.mo134948a(w42Var2);
                return;
            }
            p30.this.f156573g.m136580b();
            d52 d52Var3 = p30.this.f156575i;
            w42 w42Var3 = p30.this.f156574h;
            if (d52Var3 != null && w42Var3 != null) {
                d52Var3.mo134953d(w42Var3);
            }
            if (this.f156579b) {
                this.f156579b = false;
                d52 d52Var4 = p30.this.f156575i;
                w42 w42Var4 = p30.this.f156574h;
                if (d52Var4 == null || w42Var4 == null) {
                    return;
                }
                d52Var4.mo134952c(w42Var4);
            }
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i3) {
            sk2.m140774t(this, i3);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        public /* synthetic */ void onPlayerStateChanged(boolean z2, int i3) {
            sk2.m140775u(this, z2, i3);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        public /* synthetic */ void onRenderedFirstFrame() {
            sk2.m140776v(this);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z2) {
            sk2.m140777w(this, z2);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        public /* synthetic */ void onSurfaceSizeChanged(int i3, int i4) {
            sk2.m140778x(this, i3, i4);
        }

        @Override // com.yandex.mobile.ads.impl.gc1.InterfaceC21664b
        public /* synthetic */ void onVolumeChanged(float f3) {
            sk2.m140779y(this, f3);
        }
    }

    public p30(@NotNull u20 exoPlayer, @NotNull is0 mediaSourceProvider, @NotNull o72 playerEventsReporter, @NotNull e51 videoAdPlayerErrorConverter, @NotNull x72 videoScaleController) {
        Intrinsics.m151744j(exoPlayer, "exoPlayer");
        Intrinsics.m151744j(mediaSourceProvider, "mediaSourceProvider");
        Intrinsics.m151744j(playerEventsReporter, "playerEventsReporter");
        Intrinsics.m151744j(videoAdPlayerErrorConverter, "videoAdPlayerErrorConverter");
        Intrinsics.m151744j(videoScaleController, "videoScaleController");
        this.f156567a = exoPlayer;
        this.f156568b = mediaSourceProvider;
        this.f156569c = playerEventsReporter;
        this.f156570d = videoAdPlayerErrorConverter;
        this.f156571e = videoScaleController;
        C22225a c22225a = new C22225a();
        this.f156572f = c22225a;
        this.f156573g = new g30(c22225a);
        exoPlayer.mo136643b(c22225a);
        exoPlayer.mo136643b(videoScaleController);
        C22731x5.m142662a(this);
    }

    @Override // com.yandex.mobile.ads.impl.f51
    /* JADX INFO: renamed from: a */
    public final void mo136091a() {
        if (this.f156576j) {
            return;
        }
        d52 d52Var = this.f156575i;
        v51 v51Var = this.f156574h;
        if (d52Var != null && v51Var != null) {
            d52Var.mo134954e(v51Var);
        }
        this.f156576j = true;
        this.f156577k = false;
        this.f156573g.m136580b();
        this.f156567a.setVideoTextureView(null);
        this.f156571e.m142674a((TextureView) null);
        this.f156567a.mo136642a(this.f156572f);
        this.f156567a.mo136642a(this.f156571e);
        this.f156567a.release();
    }

    @Override // com.yandex.mobile.ads.impl.f51
    /* JADX INFO: renamed from: a */
    public final void mo136092a(@Nullable TextureView textureView) {
        if (this.f156576j) {
            return;
        }
        this.f156571e.m142674a(textureView);
        this.f156567a.setVideoTextureView(textureView);
    }

    @Override // com.yandex.mobile.ads.impl.f51
    /* JADX INFO: renamed from: a */
    public final void mo136093a(@NotNull c52 error) {
        Intrinsics.m151744j(error, "error");
        if (this.f156576j) {
            return;
        }
        this.f156576j = true;
        this.f156577k = false;
        this.f156573g.m136580b();
        this.f156567a.setVideoTextureView(null);
        this.f156571e.m142674a((TextureView) null);
        this.f156567a.mo136642a(this.f156572f);
        this.f156567a.mo136642a(this.f156571e);
        this.f156567a.release();
    }

    @Override // com.yandex.mobile.ads.impl.f51
    /* JADX INFO: renamed from: a */
    public final void mo136094a(@Nullable d52 d52Var) {
        this.f156575i = d52Var;
    }

    @Override // com.yandex.mobile.ads.impl.f51
    /* JADX INFO: renamed from: a */
    public final void mo136095a(@NotNull v51 playbackInfo) {
        Intrinsics.m151744j(playbackInfo, "playbackInfo");
        this.f156574h = playbackInfo;
        if (this.f156576j) {
            return;
        }
        zf1 zf1VarM137591a = this.f156568b.m137591a(playbackInfo);
        this.f156567a.setPlayWhenReady(false);
        this.f156567a.mo141327a(zf1VarM137591a);
        this.f156567a.prepare();
        this.f156573g.m136579a();
    }

    @Override // com.yandex.mobile.ads.impl.f51
    /* JADX INFO: renamed from: a */
    public final void mo136096a(@Nullable z72 z72Var) {
        if (this.f156576j) {
            return;
        }
        this.f156571e.m142675a(z72Var);
    }

    @Override // com.yandex.mobile.ads.impl.f51
    /* JADX INFO: renamed from: b */
    public final long mo136097b() {
        return this.f156567a.getDuration();
    }

    @Override // com.yandex.mobile.ads.impl.f51
    /* JADX INFO: renamed from: c */
    public final void mo136098c() {
        if (!this.f156576j) {
            this.f156567a.setPlayWhenReady(true);
        }
        if (this.f156577k) {
            pauseAd();
        }
    }

    @Override // com.yandex.mobile.ads.impl.j80
    /* JADX INFO: renamed from: d */
    public final void mo137701d() {
        this.f156577k = false;
    }

    @Override // com.yandex.mobile.ads.impl.f51
    /* JADX INFO: renamed from: e */
    public final boolean mo136099e() {
        return this.f156576j;
    }

    @Override // com.yandex.mobile.ads.impl.j80
    /* JADX INFO: renamed from: f */
    public final void mo137702f() {
        this.f156577k = true;
        pauseAd();
    }

    @Override // com.yandex.mobile.ads.impl.f51
    public final long getAdPosition() {
        return this.f156567a.getCurrentPosition();
    }

    @Override // com.yandex.mobile.ads.impl.f51
    public final float getVolume() {
        return this.f156567a.getVolume();
    }

    @Override // com.yandex.mobile.ads.impl.f51
    public final boolean isPlayingAd() {
        return ((AbstractC22251pi) this.f156567a).m139830b();
    }

    @Override // com.yandex.mobile.ads.impl.f51
    public final void pauseAd() {
        if (this.f156576j) {
            return;
        }
        this.f156567a.setPlayWhenReady(false);
    }

    @Override // com.yandex.mobile.ads.impl.f51
    public final void resumeAd() {
        if (this.f156576j || this.f156577k) {
            return;
        }
        this.f156567a.setPlayWhenReady(true);
    }

    @Override // com.yandex.mobile.ads.impl.f51
    public final void setVolume(float f3) {
        if (this.f156576j) {
            return;
        }
        this.f156567a.setVolume(f3);
        d52 d52Var = this.f156575i;
        v51 v51Var = this.f156574h;
        if (d52Var == null || v51Var == null) {
            return;
        }
        d52Var.mo134949a(v51Var, f3);
    }
}
