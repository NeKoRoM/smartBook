package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class lj0 implements w42 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22645vq f155145a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f155146b;

    /* JADX INFO: renamed from: c */
    private final int f155147c;

    /* JADX INFO: renamed from: d */
    private final int f155148d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final String f155149e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final Integer f155150f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final String f155151g;

    public lj0(@NotNull C22645vq adBreakPosition, @NotNull String url, int i3, int i4, @Nullable String str, @Nullable Integer num, @Nullable String str2) {
        Intrinsics.m151744j(adBreakPosition, "adBreakPosition");
        Intrinsics.m151744j(url, "url");
        this.f155145a = adBreakPosition;
        this.f155146b = url;
        this.f155147c = i3;
        this.f155148d = i4;
        this.f155149e = str;
        this.f155150f = num;
        this.f155151g = str2;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22645vq m138593a() {
        return this.f155145a;
    }

    public final int getAdHeight() {
        return this.f155148d;
    }

    public final int getAdWidth() {
        return this.f155147c;
    }

    @Nullable
    public final String getApiFramework() {
        return this.f155151g;
    }

    @Nullable
    public final Integer getBitrate() {
        return this.f155150f;
    }

    @Nullable
    public final String getMediaType() {
        return this.f155149e;
    }

    @Override // com.yandex.mobile.ads.impl.w42
    @NotNull
    public final String getUrl() {
        return this.f155146b;
    }
}
