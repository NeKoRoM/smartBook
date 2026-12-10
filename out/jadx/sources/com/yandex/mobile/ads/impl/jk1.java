package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class jk1 {

    /* JADX INFO: renamed from: a */
    private final int f154234a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final nk1 f154235b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Map<String, String> f154236c;

    public jk1(int i3, @NotNull nk1 body, @NotNull Map<String, String> headers) {
        Intrinsics.m151744j(body, "body");
        Intrinsics.m151744j(headers, "headers");
        this.f154234a = i3;
        this.f154235b = body;
        this.f154236c = headers;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final nk1 m137793a() {
        return this.f154235b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Map<String, String> m137794b() {
        return this.f154236c;
    }

    /* JADX INFO: renamed from: c */
    public final int m137795c() {
        return this.f154234a;
    }
}
