package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class ka2 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<C21764i2> f154569a;

    public ka2(@NotNull String version, @NotNull ArrayList adBreaks, @NotNull ArrayList extensions) {
        Intrinsics.m151744j(version, "version");
        Intrinsics.m151744j(adBreaks, "adBreaks");
        Intrinsics.m151744j(extensions, "extensions");
        this.f154569a = adBreaks;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<C21764i2> m138110a() {
        return this.f154569a;
    }
}
