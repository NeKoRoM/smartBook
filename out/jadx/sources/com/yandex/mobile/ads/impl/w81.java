package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class w81 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ao0 f160450a;

    public w81(@NotNull ao0 localStorage) {
        Intrinsics.m151744j(localStorage, "localStorage");
        this.f160450a = localStorage;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m142352a() {
        return this.f160450a.mo134058d("YmadOmSdkJs");
    }

    /* JADX INFO: renamed from: a */
    public final void m142353a(@Nullable String str) {
        this.f160450a.mo134051a("YmadOmSdkJs", str);
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m142354b() {
        return this.f160450a.mo134058d("YmadOmSdkJsUrl");
    }

    /* JADX INFO: renamed from: b */
    public final void m142355b(@Nullable String str) {
        this.f160450a.mo134051a("YmadOmSdkJsUrl", str);
    }
}
