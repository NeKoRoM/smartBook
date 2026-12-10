package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class ed1 implements tf1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final s72 f151908a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final nh1 f151909b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final mh1 f151910c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final gd1 f151911d;

    /* JADX INFO: renamed from: e */
    private boolean f151912e;

    public ed1(@NotNull s72 videoProgressMonitoringManager, @NotNull nh1 readyToPrepareProvider, @NotNull mh1 readyToPlayProvider, @NotNull gd1 playlistSchedulerListener) {
        Intrinsics.m151744j(videoProgressMonitoringManager, "videoProgressMonitoringManager");
        Intrinsics.m151744j(readyToPrepareProvider, "readyToPrepareProvider");
        Intrinsics.m151744j(readyToPlayProvider, "readyToPlayProvider");
        Intrinsics.m151744j(playlistSchedulerListener, "playlistSchedulerListener");
        this.f151908a = videoProgressMonitoringManager;
        this.f151909b = readyToPrepareProvider;
        this.f151910c = readyToPlayProvider;
        this.f151911d = playlistSchedulerListener;
    }

    /* JADX INFO: renamed from: a */
    public final void m135767a() {
        if (this.f151912e) {
            return;
        }
        this.f151912e = true;
        this.f151908a.m140663a(this);
        this.f151908a.m140662a();
    }

    @Override // com.yandex.mobile.ads.impl.tf1
    /* JADX INFO: renamed from: a */
    public final void mo135768a(long j3) {
        C22577uq c22577uqM138894a = this.f151910c.m138894a(j3);
        if (c22577uqM138894a != null) {
            this.f151911d.mo136673a(c22577uqM138894a);
            return;
        }
        C22577uq c22577uqM139128a = this.f151909b.m139128a(j3);
        if (c22577uqM139128a != null) {
            this.f151911d.mo136674b(c22577uqM139128a);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m135769b() {
        if (this.f151912e) {
            this.f151908a.m140663a((tf1) null);
            this.f151908a.m140664b();
            this.f151912e = false;
        }
    }
}
