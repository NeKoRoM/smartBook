package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class kk0 implements h52 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final b52<tj0> f154705a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final v52 f154706b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final v82 f154707c;

    public /* synthetic */ kk0(qj0 qj0Var, ik0 ik0Var, v52 v52Var) {
        this(qj0Var, ik0Var, v52Var, new ey0());
    }

    public kk0(@NotNull qj0 videoAdPlayer, @NotNull ik0 videoViewProvider, @NotNull v52 videoAdStatusController, @NotNull ey0 mrcVideoAdViewValidatorFactory) {
        Intrinsics.m151744j(videoAdPlayer, "videoAdPlayer");
        Intrinsics.m151744j(videoViewProvider, "videoViewProvider");
        Intrinsics.m151744j(videoAdStatusController, "videoAdStatusController");
        Intrinsics.m151744j(mrcVideoAdViewValidatorFactory, "mrcVideoAdViewValidatorFactory");
        this.f154705a = videoAdPlayer;
        this.f154706b = videoAdStatusController;
        mrcVideoAdViewValidatorFactory.getClass();
        this.f154707c = ey0.m136030a(videoViewProvider);
    }

    @Override // com.yandex.mobile.ads.impl.h52
    /* JADX INFO: renamed from: a */
    public final void mo134281a(long j3, long j4) {
        boolean zMo141952a = this.f154707c.mo141952a();
        if (this.f154706b.m141913a() != u52.f159130i) {
            if (zMo141952a) {
                if (this.f154705a.isPlayingAd()) {
                    return;
                }
                this.f154705a.resumeAd();
            } else if (this.f154705a.isPlayingAd()) {
                this.f154705a.pauseAd();
            }
        }
    }
}
