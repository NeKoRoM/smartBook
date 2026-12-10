package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class r20 implements InterfaceC22776xq {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22169o8 f157527a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final vf1 f157528b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22673w5 f157529c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22542u5 f157530d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22421s5 f157531e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final uc1 f157532f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final yc1 f157533g;

    public r20(@NotNull C22169o8 adStateHolder, @NotNull sc1 playerStateController, @NotNull mf1 progressProvider, @NotNull C22673w5 prepareController, @NotNull C22542u5 playController, @NotNull C22421s5 adPlayerEventsController, @NotNull uc1 playerStateHolder, @NotNull yc1 playerVolumeController) {
        Intrinsics.m151744j(adStateHolder, "adStateHolder");
        Intrinsics.m151744j(playerStateController, "playerStateController");
        Intrinsics.m151744j(progressProvider, "progressProvider");
        Intrinsics.m151744j(prepareController, "prepareController");
        Intrinsics.m151744j(playController, "playController");
        Intrinsics.m151744j(adPlayerEventsController, "adPlayerEventsController");
        Intrinsics.m151744j(playerStateHolder, "playerStateHolder");
        Intrinsics.m151744j(playerVolumeController, "playerVolumeController");
        this.f157527a = adStateHolder;
        this.f157528b = progressProvider;
        this.f157529c = prepareController;
        this.f157530d = playController;
        this.f157531e = adPlayerEventsController;
        this.f157532f = playerStateHolder;
        this.f157533g = playerVolumeController;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: a */
    public final long mo134883a(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        return this.f157528b.mo138808a().m134316b();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: a */
    public final void mo134884a(@Nullable ai0 ai0Var) {
        this.f157531e.m140618a(ai0Var);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: a */
    public final void mo134885a(@NotNull tj0 videoAd, float f3) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f157533g.m143176a(f3);
        this.f157531e.mo133982a(videoAd, f3);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: b */
    public final long mo134886b(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        return this.f157528b.mo138808a().m134317c();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: c */
    public final void mo134887c(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        try {
            this.f157530d.m141358b(videoAd);
        } catch (RuntimeException e3) {
            dl0.m135497b(e3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: d */
    public final void mo134888d(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        try {
            this.f157529c.m142295a(videoAd);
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
            this.f157530d.m141357a(videoAd);
        } catch (RuntimeException e3) {
            dl0.m135497b(e3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: g */
    public final void mo134891g(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        try {
            this.f157530d.m141359c(videoAd);
        } catch (RuntimeException e3) {
            dl0.m135497b(e3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: h */
    public final void mo134892h(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        try {
            this.f157530d.m141360d(videoAd);
        } catch (RuntimeException e3) {
            dl0.m135497b(e3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: i */
    public final void mo134893i(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        try {
            this.f157530d.m141361e(videoAd);
        } catch (RuntimeException e3) {
            dl0.m135497b(e3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: j */
    public final boolean mo134894j(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        return this.f157527a.m139378a(videoAd) != mi0.f155540b && this.f157532f.m141391c();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22776xq
    /* JADX INFO: renamed from: k */
    public final float mo134895k(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        Float fM143175a = this.f157533g.m143175a();
        if (fM143175a != null) {
            return fM143175a.floatValue();
        }
        return 0.0f;
    }
}
