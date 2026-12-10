package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class p60 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f156617a;

    public p60(@NotNull String value) {
        Intrinsics.m151744j(value, "value");
        this.f156617a = value;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m139749a() {
        return this.f156617a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p60) && Intrinsics.m151739e(this.f156617a, ((p60) obj).f156617a);
    }

    public final int hashCode() {
        return this.f156617a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "FeedSessionData(value=" + this.f156617a + ")";
    }
}
