package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class jh1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Map<String, String> f154213a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f154214b;

    public jh1(@NotNull String body, @NotNull HashMap headers) {
        Intrinsics.m151744j(headers, "headers");
        Intrinsics.m151744j(body, "body");
        this.f154213a = headers;
        this.f154214b = body;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m137782a() {
        return this.f154214b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Map<String, String> m137783b() {
        return this.f154213a;
    }
}
