package com.yandex.mobile.ads.impl;

import android.view.TextureView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class k61 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final f51 f154416a;

    public k61(@NotNull f51 videoAdPlayer) {
        Intrinsics.m151744j(videoAdPlayer, "videoAdPlayer");
        this.f154416a = videoAdPlayer;
    }

    /* JADX INFO: renamed from: a */
    public final void m137935a(@NotNull j61 nativeVideoView) {
        Intrinsics.m151744j(nativeVideoView, "nativeVideoView");
        TextureView textureViewM137688c = nativeVideoView.m137688c();
        this.f154416a.mo136092a(textureViewM137688c);
        textureViewM137688c.setVisibility(4);
        nativeVideoView.m137686a().setVisibility(0);
        nativeVideoView.m137687b().setVisibility(0);
    }

    /* JADX INFO: renamed from: b */
    public final void m137936b(@NotNull j61 nativeVideoView) {
        Intrinsics.m151744j(nativeVideoView, "nativeVideoView");
        TextureView textureViewM137688c = nativeVideoView.m137688c();
        this.f154416a.mo136092a((TextureView) null);
        textureViewM137688c.setVisibility(8);
        nativeVideoView.m137686a().setVisibility(8);
        nativeVideoView.m137687b().setVisibility(8);
    }
}
