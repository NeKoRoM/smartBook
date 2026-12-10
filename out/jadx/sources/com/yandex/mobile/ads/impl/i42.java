package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class i42<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21625fs f153460a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final v32 f153461b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final mr0 f153462c;

    /* JADX INFO: renamed from: d */
    private final T f153463d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final mu1 f153464e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final String f153465f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final C22488t8 f153466g;

    /* JADX WARN: Multi-variable type inference failed */
    public i42(@NotNull C21625fs creative, @NotNull v32 vastVideoAd, @NotNull mr0 mediaFile, Object obj, @Nullable mu1 mu1Var, @NotNull String preloadRequestId, @Nullable C22488t8 c22488t8) {
        Intrinsics.m151744j(creative, "creative");
        Intrinsics.m151744j(vastVideoAd, "vastVideoAd");
        Intrinsics.m151744j(mediaFile, "mediaFile");
        Intrinsics.m151744j(preloadRequestId, "preloadRequestId");
        this.f153460a = creative;
        this.f153461b = vastVideoAd;
        this.f153462c = mediaFile;
        this.f153463d = obj;
        this.f153464e = mu1Var;
        this.f153465f = preloadRequestId;
        this.f153466g = c22488t8;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22488t8 m137219a() {
        return this.f153466g;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C21625fs m137220b() {
        return this.f153460a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final mr0 m137221c() {
        return this.f153462c;
    }

    /* JADX INFO: renamed from: d */
    public final T m137222d() {
        return this.f153463d;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final String m137223e() {
        return this.f153465f;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final mu1 m137224f() {
        return this.f153464e;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final v32 m137225g() {
        return this.f153461b;
    }
}
