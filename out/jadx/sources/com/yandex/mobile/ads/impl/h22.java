package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class h22 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f153069a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<v32> f153070b;

    public h22(@NotNull String version, @NotNull List<v32> videoAds) {
        Intrinsics.m151744j(version, "version");
        Intrinsics.m151744j(videoAds, "videoAds");
        this.f153069a = version;
        this.f153070b = videoAds;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m136879a() {
        return this.f153069a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<v32> m136880b() {
        return this.f153070b;
    }
}
