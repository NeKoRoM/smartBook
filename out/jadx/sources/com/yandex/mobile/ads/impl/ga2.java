package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ga2 implements h52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final b52<?> f152733a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final y52 f152734b;

    public /* synthetic */ ga2(h51 h51Var, n61 n61Var) {
        this(h51Var, n61Var, new ey0(), ey0.m136030a(n61Var));
    }

    public ga2(@NotNull h51 videoAdPlayer, @NotNull n61 videoViewProvider, @NotNull ey0 mrcVideoAdViewValidatorFactory, @NotNull y52 videoAdVisibilityValidator) {
        Intrinsics.m151744j(videoAdPlayer, "videoAdPlayer");
        Intrinsics.m151744j(videoViewProvider, "videoViewProvider");
        Intrinsics.m151744j(mrcVideoAdViewValidatorFactory, "mrcVideoAdViewValidatorFactory");
        Intrinsics.m151744j(videoAdVisibilityValidator, "videoAdVisibilityValidator");
        this.f152733a = videoAdPlayer;
        this.f152734b = videoAdVisibilityValidator;
    }

    @Override // com.yandex.mobile.ads.impl.h52
    /* JADX INFO: renamed from: a */
    public final void mo134281a(long j3, long j4) {
        if (this.f152734b.mo141952a()) {
            if (this.f152733a.isPlayingAd()) {
                return;
            }
            this.f152733a.resumeAd();
        } else if (this.f152733a.isPlayingAd()) {
            this.f152733a.pauseAd();
        }
    }
}
