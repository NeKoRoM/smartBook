package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uq */
/* JADX INFO: loaded from: classes13.dex */
public final class C22577uq {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f159485a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<i42<tj0>> f159486b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<tj0> f159487c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final String f159488d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C21764i2 f159489e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C22645vq f159490f;

    /* JADX INFO: renamed from: g */
    private final long f159491g;

    public C22577uq(@NotNull lo1 sdkEnvironmentModule, @NotNull ArrayList videoAdInfoList, @NotNull ArrayList videoAds, @NotNull String type, @NotNull C21764i2 adBreak, @NotNull C22645vq adBreakPosition, long j3) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(videoAdInfoList, "videoAdInfoList");
        Intrinsics.m151744j(videoAds, "videoAds");
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(adBreak, "adBreak");
        Intrinsics.m151744j(adBreakPosition, "adBreakPosition");
        this.f159485a = sdkEnvironmentModule;
        this.f159486b = videoAdInfoList;
        this.f159487c = videoAds;
        this.f159488d = type;
        this.f159489e = adBreak;
        this.f159490f = adBreakPosition;
        this.f159491g = j3;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21764i2 m141647a() {
        return this.f159489e;
    }

    /* JADX INFO: renamed from: a */
    public final void m141648a(@Nullable C21704gx c21704gx) {
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C22645vq m141649b() {
        return this.f159490f;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final C21704gx m141650c() {
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final lo1 m141651d() {
        return this.f159485a;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final String m141652e() {
        return this.f159488d;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final List<i42<tj0>> m141653f() {
        return this.f159486b;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final List<tj0> m141654g() {
        return this.f159487c;
    }

    @NotNull
    public final String toString() {
        return "ad_break_#" + this.f159491g;
    }
}
