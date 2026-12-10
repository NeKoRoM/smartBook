package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.h3 */
/* JADX INFO: loaded from: classes12.dex */
public final class C21712h3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final oi0 f153071a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final yj0 f153072b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ph0 f153073c;

    public /* synthetic */ C21712h3(oi0 oi0Var, w32 w32Var) {
        this(oi0Var, w32Var, new ph0());
    }

    @JvmOverloads
    public C21712h3(@NotNull oi0 instreamAdUiElementsManager, @NotNull w32 adCreativePlaybackListener, @NotNull ph0 creativePlaybackFactory) {
        Intrinsics.m151744j(instreamAdUiElementsManager, "instreamAdUiElementsManager");
        Intrinsics.m151744j(adCreativePlaybackListener, "adCreativePlaybackListener");
        Intrinsics.m151744j(creativePlaybackFactory, "creativePlaybackFactory");
        this.f153071a = instreamAdUiElementsManager;
        this.f153072b = adCreativePlaybackListener;
        this.f153073c = creativePlaybackFactory;
    }

    /* JADX INFO: renamed from: a */
    public final void m136881a() {
        this.f153071a.m139473b();
    }

    /* JADX INFO: renamed from: a */
    public final void m136882a(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f153072b.mo137019f(videoAd);
    }

    /* JADX INFO: renamed from: a */
    public final void m136883a(@NotNull tj0 videoAd, float f3) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f153072b.mo137014a(videoAd, f3);
    }

    /* JADX INFO: renamed from: b */
    public final void m136884b(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f153072b.mo137020g(videoAd);
    }

    /* JADX INFO: renamed from: c */
    public final void m136885c(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f153072b.mo137015b(videoAd);
    }

    /* JADX INFO: renamed from: d */
    public final void m136886d(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        ph0 ph0Var = this.f153073c;
        oi0 instreamAdUiElementsManager = this.f153071a;
        ph0Var.getClass();
        Intrinsics.m151744j(instreamAdUiElementsManager, "instreamAdUiElementsManager");
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f153072b.mo137012a(new oh0(instreamAdUiElementsManager, videoAd));
    }

    /* JADX INFO: renamed from: e */
    public final void m136887e(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f153072b.mo137017d(videoAd);
    }

    /* JADX INFO: renamed from: f */
    public final void m136888f(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f153072b.mo137013a(videoAd);
    }

    /* JADX INFO: renamed from: g */
    public final void m136889g(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f153072b.mo137016c(videoAd);
    }

    /* JADX INFO: renamed from: h */
    public final void m136890h(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f153072b.mo137018e(videoAd);
    }

    /* JADX INFO: renamed from: i */
    public final void m136891i(@NotNull tj0 videoAd) {
        Intrinsics.m151744j(videoAd, "videoAd");
        this.f153072b.mo137022i(videoAd);
    }
}
