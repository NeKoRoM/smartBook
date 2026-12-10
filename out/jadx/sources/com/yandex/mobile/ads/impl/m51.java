package com.yandex.mobile.ads.impl;

import android.view.TextureView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class m51 implements r51 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final f51 f155387a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final j61 f155388b;

    public m51(@NotNull f51 player, @NotNull j61 videoView) {
        Intrinsics.m151744j(player, "player");
        Intrinsics.m151744j(videoView, "videoView");
        this.f155387a = player;
        this.f155388b = videoView;
    }

    @Override // com.yandex.mobile.ads.impl.r51
    /* JADX INFO: renamed from: a */
    public final void mo138806a() {
        this.f155388b.m137687b().m134736a().clearAnimation();
        this.f155387a.mo136092a((TextureView) null);
    }

    @Override // com.yandex.mobile.ads.impl.r51
    /* JADX INFO: renamed from: b */
    public final void mo138807b() {
        this.f155387a.mo136092a(this.f155388b.m137688c());
    }
}
