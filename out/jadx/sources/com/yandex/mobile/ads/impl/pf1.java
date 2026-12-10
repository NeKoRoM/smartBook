package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class pf1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f156705a;

    /* JADX INFO: renamed from: b */
    private final long f156706b;

    public pf1(@NotNull String trackingUrl, long j3) {
        Intrinsics.m151744j(trackingUrl, "trackingUrl");
        this.f156705a = trackingUrl;
        this.f156706b = j3;
    }

    /* JADX INFO: renamed from: a */
    public final long m139788a() {
        return this.f156706b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m139789b() {
        return this.f156705a;
    }
}
