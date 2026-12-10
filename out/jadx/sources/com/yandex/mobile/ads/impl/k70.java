package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class k70 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<ch0> f154426a;

    public k70(@NotNull ArrayList installedPackages) {
        Intrinsics.m151744j(installedPackages, "installedPackages");
        this.f154426a = installedPackages;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k70) && Intrinsics.m151739e(this.f154426a, ((k70) obj).f154426a);
    }

    public final int hashCode() {
        return this.f154426a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "FilteringRule(installedPackages=" + this.f154426a + ")";
    }
}
