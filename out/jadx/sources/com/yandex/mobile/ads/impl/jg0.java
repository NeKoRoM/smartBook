package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class jg0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final dj1.EnumC21483b f154195a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final dj1.EnumC21483b f154196b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final dj1.EnumC21483b f154197c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final dj1.EnumC21483b f154198d;

    public jg0(@NotNull dj1.EnumC21483b impressionTrackingSuccessReportType, @NotNull dj1.EnumC21483b impressionTrackingStartReportType, @NotNull dj1.EnumC21483b impressionTrackingFailureReportType, @NotNull dj1.EnumC21483b forcedImpressionTrackingFailureReportType) {
        Intrinsics.m151744j(impressionTrackingSuccessReportType, "impressionTrackingSuccessReportType");
        Intrinsics.m151744j(impressionTrackingStartReportType, "impressionTrackingStartReportType");
        Intrinsics.m151744j(impressionTrackingFailureReportType, "impressionTrackingFailureReportType");
        Intrinsics.m151744j(forcedImpressionTrackingFailureReportType, "forcedImpressionTrackingFailureReportType");
        this.f154195a = impressionTrackingSuccessReportType;
        this.f154196b = impressionTrackingStartReportType;
        this.f154197c = impressionTrackingFailureReportType;
        this.f154198d = forcedImpressionTrackingFailureReportType;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final dj1.EnumC21483b m137762a() {
        return this.f154198d;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final dj1.EnumC21483b m137763b() {
        return this.f154197c;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final dj1.EnumC21483b m137764c() {
        return this.f154196b;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final dj1.EnumC21483b m137765d() {
        return this.f154195a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jg0)) {
            return false;
        }
        jg0 jg0Var = (jg0) obj;
        return this.f154195a == jg0Var.f154195a && this.f154196b == jg0Var.f154196b && this.f154197c == jg0Var.f154197c && this.f154198d == jg0Var.f154198d;
    }

    public final int hashCode() {
        return this.f154198d.hashCode() + ((this.f154197c.hashCode() + ((this.f154196b.hashCode() + (this.f154195a.hashCode() * 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "ImpressionTrackingReportTypes(impressionTrackingSuccessReportType=" + this.f154195a + ", impressionTrackingStartReportType=" + this.f154196b + ", impressionTrackingFailureReportType=" + this.f154197c + ", forcedImpressionTrackingFailureReportType=" + this.f154198d + ")";
    }
}
