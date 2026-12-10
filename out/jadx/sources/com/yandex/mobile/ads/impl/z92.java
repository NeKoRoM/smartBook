package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class z92 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<String> f161857a;

    public z92(@NotNull ArrayList viewableUrls) {
        Intrinsics.m151744j(viewableUrls, "viewableUrls");
        this.f161857a = viewableUrls;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<String> m143529a() {
        return this.f161857a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z92) && Intrinsics.m151739e(this.f161857a, ((z92) obj).f161857a);
    }

    public final int hashCode() {
        return this.f161857a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "ViewableImpression(viewableUrls=" + this.f161857a + ")";
    }
}
