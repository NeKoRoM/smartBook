package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class cp1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hj1 f151100a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ww1 f151101b;

    public /* synthetic */ cp1(hj1 hj1Var) {
        this(hj1Var, new ww1());
    }

    public cp1(@NotNull hj1 reporter, @NotNull ww1 systemCurrentTimeProvider) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(systemCurrentTimeProvider, "systemCurrentTimeProvider");
        this.f151100a = reporter;
        this.f151101b = systemCurrentTimeProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m134996a(@NotNull C22224p3 adRequestError) {
        Intrinsics.m151744j(adRequestError, "adRequestError");
        hj1 hj1Var = this.f151100a;
        dj1.EnumC21483b reportType = dj1.EnumC21483b.f151551Y;
        Map reportData = MapsKt.m151196g(TuplesKt.m150704a("failure_reason", adRequestError.m139731c()));
        Intrinsics.m151744j(reportType, "reportType");
        Intrinsics.m151744j(reportData, "reportData");
        hj1Var.mo137040a(new dj1(reportType.m135479a(), (Map<String, Object>) MapsKt.m151205F(reportData), (C21576f) null));
    }

    /* JADX INFO: renamed from: a */
    public final void m134997a(@NotNull un1 sdkConfiguration) {
        Intrinsics.m151744j(sdkConfiguration, "sdkConfiguration");
        hj1 hj1Var = this.f151100a;
        dj1.EnumC21483b reportType = dj1.EnumC21483b.f151550X;
        this.f151101b.getClass();
        Map reportData = MapsKt.m151210o(TuplesKt.m150704a("creation_date", Long.valueOf(System.currentTimeMillis())), TuplesKt.m150704a("startup_version", sdkConfiguration.m141501F()), TuplesKt.m150704a("user_consent", sdkConfiguration.m141551o0()));
        Intrinsics.m151744j(reportType, "reportType");
        Intrinsics.m151744j(reportData, "reportData");
        hj1Var.mo137040a(new dj1(reportType.m135479a(), (Map<String, Object>) MapsKt.m151205F(reportData), (C21576f) null));
    }
}
