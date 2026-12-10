package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class n01 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22351r4 f155760a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final l01 f155761b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final p61 f155762c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final rs0 f155763d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final iz1 f155764e;

    public n01(@NotNull InterfaceC22351r4 adInfoReportDataProviderFactory, @NotNull l01 eventControllerFactory, @NotNull p61 nativeViewRendererFactory, @NotNull rs0 mediaViewAdapterFactory, @NotNull iz1 trackingManagerFactory) {
        Intrinsics.m151744j(adInfoReportDataProviderFactory, "adInfoReportDataProviderFactory");
        Intrinsics.m151744j(eventControllerFactory, "eventControllerFactory");
        Intrinsics.m151744j(nativeViewRendererFactory, "nativeViewRendererFactory");
        Intrinsics.m151744j(mediaViewAdapterFactory, "mediaViewAdapterFactory");
        Intrinsics.m151744j(trackingManagerFactory, "trackingManagerFactory");
        this.f155760a = adInfoReportDataProviderFactory;
        this.f155761b = eventControllerFactory;
        this.f155762c = nativeViewRendererFactory;
        this.f155763d = mediaViewAdapterFactory;
        this.f155764e = trackingManagerFactory;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final InterfaceC22351r4 m139006a() {
        return this.f155760a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final l01 m139007b() {
        return this.f155761b;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final rs0 m139008c() {
        return this.f155763d;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final p61 m139009d() {
        return this.f155762c;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final iz1 m139010e() {
        return this.f155764e;
    }
}
