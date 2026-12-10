package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class fu1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final mf0 f152544a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f152545b;

    public fu1(@NotNull mf0 imageValue, @NotNull String title) {
        Intrinsics.m151744j(imageValue, "imageValue");
        Intrinsics.m151744j(title, "title");
        this.f152544a = imageValue;
        this.f152545b = title;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final mf0 m136464a() {
        return this.f152544a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m136465b() {
        return this.f152545b;
    }
}
