package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class ti1 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ti1$a */
    /* JADX INFO: loaded from: classes12.dex */
    private static final class RunnableC22503a implements Runnable {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final j61 f158801b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final wi1 f158802c;

        public RunnableC22503a(@NotNull j61 nativeVideoView, @NotNull wi1 replayActionView) {
            Intrinsics.m151744j(nativeVideoView, "nativeVideoView");
            Intrinsics.m151744j(replayActionView, "replayActionView");
            this.f158801b = nativeVideoView;
            this.f158802c = replayActionView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f158801b.m137688c().setVisibility(4);
            this.f158802c.m142440a().setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ti1$b */
    private static final class RunnableC22504b implements Runnable {

        /* JADX INFO: renamed from: b */
        @NotNull
        private final wi1 f158803b;

        /* JADX INFO: renamed from: c */
        @NotNull
        private final Bitmap f158804c;

        public RunnableC22504b(@NotNull wi1 replayActionView, @NotNull Bitmap background) {
            Intrinsics.m151744j(replayActionView, "replayActionView");
            Intrinsics.m151744j(background, "background");
            this.f158803b = replayActionView;
            this.f158804c = background;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f158803b.setBackground(new BitmapDrawable(this.f158803b.getResources(), this.f158804c));
            this.f158803b.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m141106a(@NotNull j61 nativeVideoView, @NotNull wi1 replayActionView, @NotNull Bitmap background) {
        Intrinsics.m151744j(nativeVideoView, "nativeVideoView");
        Intrinsics.m151744j(replayActionView, "replayActionView");
        Intrinsics.m151744j(background, "background");
        replayActionView.setAlpha(0.0f);
        replayActionView.animate().alpha(1.0f).setDuration(700L).withStartAction(new RunnableC22504b(replayActionView, background)).withEndAction(new RunnableC22503a(nativeVideoView, replayActionView)).start();
    }
}
