package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class i72 implements zc1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22905zr f153653a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final h82 f153654b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final n72 f153655c;

    public /* synthetic */ i72(InterfaceC22905zr interfaceC22905zr) {
        this(interfaceC22905zr, new h82(), new n72());
    }

    @JvmOverloads
    public i72(@NotNull InterfaceC22905zr videoPlayer, @NotNull h82 statusController, @NotNull n72 videoPlayerEventsController) {
        Intrinsics.m151744j(videoPlayer, "videoPlayer");
        Intrinsics.m151744j(statusController, "statusController");
        Intrinsics.m151744j(videoPlayerEventsController, "videoPlayerEventsController");
        this.f153653a = videoPlayer;
        this.f153654b = statusController;
        this.f153655c = videoPlayerEventsController;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final h82 m137368a() {
        return this.f153654b;
    }

    /* JADX INFO: renamed from: a */
    public final void m137369a(@NotNull e72 listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f153655c.m139070a(listener);
    }

    /* JADX INFO: renamed from: b */
    public final long m137370b() {
        return this.f153653a.getVideoDuration();
    }

    /* JADX INFO: renamed from: c */
    public final long m137371c() {
        return this.f153653a.getVideoPosition();
    }

    /* JADX INFO: renamed from: d */
    public final void m137372d() {
        this.f153653a.pauseVideo();
    }

    /* JADX INFO: renamed from: e */
    public final void m137373e() {
        this.f153653a.prepareVideo();
    }

    /* JADX INFO: renamed from: f */
    public final void m137374f() {
        this.f153653a.resumeVideo();
    }

    /* JADX INFO: renamed from: g */
    public final void m137375g() {
        this.f153653a.mo136788a(this.f153655c);
    }

    @Override // com.yandex.mobile.ads.impl.zc1
    public final float getVolume() {
        return this.f153653a.getVolume();
    }

    /* JADX INFO: renamed from: h */
    public final void m137376h() {
        this.f153653a.mo136788a(null);
        this.f153655c.m139071b();
    }
}
