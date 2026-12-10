package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class v51 implements w42 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f159756a;

    /* JADX INFO: renamed from: b */
    private final int f159757b;

    /* JADX INFO: renamed from: c */
    private final int f159758c;

    public v51(@NotNull String url, int i3, int i4) {
        Intrinsics.m151744j(url, "url");
        this.f159756a = url;
        this.f159757b = i3;
        this.f159758c = i4;
    }

    public final int getAdHeight() {
        return this.f159758c;
    }

    public final int getAdWidth() {
        return this.f159757b;
    }

    @Override // com.yandex.mobile.ads.impl.w42
    @NotNull
    public final String getUrl() {
        return this.f159756a;
    }
}
