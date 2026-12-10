package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class du1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final fn0 f151671a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f151672b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final fu1 f151673c;

    public du1(@NotNull fn0 link, @NotNull String name, @NotNull fu1 value) {
        Intrinsics.m151744j(link, "link");
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(value, "value");
        this.f151671a = link;
        this.f151672b = name;
        this.f151673c = value;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final fn0 m135572a() {
        return this.f151671a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m135573b() {
        return this.f151672b;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final fu1 m135574c() {
        return this.f151673c;
    }
}
