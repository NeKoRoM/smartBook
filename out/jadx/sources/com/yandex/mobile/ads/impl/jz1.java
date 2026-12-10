package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class jz1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f154348a;

    /* JADX INFO: renamed from: b */
    private final long f154349b;

    /* JADX INFO: renamed from: c */
    private final int f154350c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final lr1 f154351d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private Long f154352e;

    public jz1(int i3, long j3, @NotNull lr1 showNoticeType, @NotNull String url) {
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(showNoticeType, "showNoticeType");
        this.f154348a = url;
        this.f154349b = j3;
        this.f154350c = i3;
        this.f154351d = showNoticeType;
    }

    /* JADX INFO: renamed from: a */
    public final long m137881a() {
        return this.f154349b;
    }

    /* JADX INFO: renamed from: a */
    public final void m137882a(@Nullable Long l2) {
        this.f154352e = l2;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final Long m137883b() {
        return this.f154352e;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final lr1 m137884c() {
        return this.f154351d;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m137885d() {
        return this.f154348a;
    }

    /* JADX INFO: renamed from: e */
    public final int m137886e() {
        return this.f154350c;
    }
}
