package com.yandex.mobile.ads.impl;

import android.view.TextureView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class q72 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final l61 f157156a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hf1 f157157b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q72$a */
    /* JADX INFO: loaded from: classes7.dex */
    private static final class RunnableC22299a implements Runnable {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final j61 f157158b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final l61 f157159c;

        public RunnableC22299a(@NotNull j61 nativeVideoView, @NotNull l61 controlsConfigurator) {
            Intrinsics.m151744j(nativeVideoView, "nativeVideoView");
            Intrinsics.m151744j(controlsConfigurator, "controlsConfigurator");
            this.f157158b = nativeVideoView;
            this.f157159c = controlsConfigurator;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f157159c.m138393a(this.f157158b.m137686a().m135232a());
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q72$b */
    private static final class RunnableC22300b implements Runnable {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final j61 f157160b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final hf1 f157161c;

        public RunnableC22300b(@NotNull j61 nativeVideoView, @NotNull hf1 progressBarConfigurator) {
            Intrinsics.m151744j(nativeVideoView, "nativeVideoView");
            Intrinsics.m151744j(progressBarConfigurator, "progressBarConfigurator");
            this.f157160b = nativeVideoView;
            this.f157161c = progressBarConfigurator;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c72 placeholderView = this.f157160b.m137687b();
            this.f157161c.getClass();
            Intrinsics.m151744j(placeholderView, "placeholderView");
            placeholderView.m134736a().setVisibility(8);
            this.f157160b.m137688c().setVisibility(0);
        }
    }

    public q72(@NotNull l61 controlsConfigurator, @NotNull hf1 progressBarConfigurator) {
        Intrinsics.m151744j(controlsConfigurator, "controlsConfigurator");
        Intrinsics.m151744j(progressBarConfigurator, "progressBarConfigurator");
        this.f157156a = controlsConfigurator;
        this.f157157b = progressBarConfigurator;
    }

    /* JADX INFO: renamed from: a */
    public final void m139988a(@NotNull j61 videoView) {
        Intrinsics.m151744j(videoView, "videoView");
        TextureView textureViewM137688c = videoView.m137688c();
        textureViewM137688c.setAlpha(0.0f);
        textureViewM137688c.animate().setDuration(500L).alpha(1.0f).withStartAction(new RunnableC22300b(videoView, this.f157157b)).withEndAction(new RunnableC22299a(videoView, this.f157156a)).start();
    }
}
