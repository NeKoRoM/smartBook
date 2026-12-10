package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class q20 implements InterfaceC22776xq {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22113n8 f157060a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final uf1 f157061b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22605v5 f157062c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22483t5 f157063d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22353r5 f157064e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final tc1 f157065f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final xc1 f157066g;

    public q20(@NotNull C22113n8 adStateHolder, @NotNull rc1 playerStateController, @NotNull lf1 progressProvider, @NotNull C22605v5 prepareController, @NotNull C22483t5 playController, @NotNull C22353r5 adPlayerEventsController, @NotNull tc1 playerStateHolder, @NotNull xc1 playerVolumeController) {
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(progressProvider, "progressProvider");
        Intrinsics.m151744j(prepareController, "prepareController");
        Intrinsics.m151744j(playController, "playController");
        Intrinsics.m151744j(adPlayerEventsController, "adPlayerEventsController");
        Intrinsics.m151744j(playerStateHolder, "playerStateHolder");
        Intrinsics.m151744j(playerVolumeController, "playerVolumeController");
        this.f157060a = adStateHolder;
        this.f157061b = progressProvider;
        this.f157062c = prepareController;
        this.f157063d = playController;
        this.f157064e = adPlayerEventsController;
        this.f157065f = playerStateHolder;
        this.f157066g = playerVolumeController;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: a */
    public final long mo134883a(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        return this.f157061b.mo138392a().m134869b();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: a */
    public final void mo134884a(@Nullable ai0 ai0Var) {
        this.f157064e.m140246a(ai0Var);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: a */
    public final void mo134885a(@NotNull tj0 videoAd, float f3) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f157066g.m142706a(f3);
        this.f157064e.mo133982a(videoAd, f3);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: b */
    public final long mo134886b(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        return this.f157061b.mo138392a().m134870c();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: c */
    public final void mo134887c(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        try {
            this.f157063d.m140978b(videoAd);
        } catch (RuntimeException e3) {
            dl0.m135497b(e3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: d */
    public final void mo134888d(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        try {
            this.f157062c.m141908a(videoAd);
        } catch (RuntimeException e3) {
            dl0.m135497b(e3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: e */
    public final void mo134889e(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: f */
    public final void mo134890f(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        try {
            this.f157063d.m140977a(videoAd);
        } catch (RuntimeException e3) {
            dl0.m135497b(e3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: g */
    public final void mo134891g(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        try {
            this.f157063d.m140979c(videoAd);
        } catch (RuntimeException e3) {
            dl0.m135497b(e3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: h */
    public final void mo134892h(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        try {
            this.f157063d.m140980d(videoAd);
        } catch (RuntimeException e3) {
            dl0.m135497b(e3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: i */
    public final void mo134893i(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        try {
            this.f157063d.m140981e(videoAd);
        } catch (RuntimeException e3) {
            dl0.m135497b(e3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: j */
    public final boolean mo134894j(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        return this.f157060a.m139072a(videoAd) != li0.f155133b && this.f157065f.m141049c();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: k */
    public final float mo134895k(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        Float fM142705a = this.f157066g.m142705a();
        if (fM142705a != null) {
            return fM142705a.floatValue();
        }
        return 0.0f;
    }
}
