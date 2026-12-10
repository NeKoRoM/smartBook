package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lv */
/* JADX INFO: loaded from: classes5.dex */
public final class C22022lv {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f155237a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22092mv f155238b;

    public C22022lv(@NotNull String sdkVersion, @NotNull C22092mv sdkIntegrationStatusData) {
        Intrinsics.m151744j(sdkVersion, "sdkVersion");
        Intrinsics.m151744j(sdkIntegrationStatusData, "sdkIntegrationStatusData");
        this.f155237a = sdkVersion;
        this.f155238b = sdkIntegrationStatusData;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22092mv m138657a() {
        return this.f155238b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m138658b() {
        return this.f155237a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22022lv)) {
            return false;
        }
        C22022lv c22022lv = (C22022lv) obj;
        return Intrinsics.m151739e(this.f155237a, c22022lv.f155237a) && Intrinsics.m151739e(this.f155238b, c22022lv.f155238b);
    }

    public final int hashCode() {
        return this.f155238b.hashCode() + (this.f155237a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelSdkIntegrationData(sdkVersion=" + this.f155237a + ", sdkIntegrationStatusData=" + this.f155238b + ")";
    }
}
