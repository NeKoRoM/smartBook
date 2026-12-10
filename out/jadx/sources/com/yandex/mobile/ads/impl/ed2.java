package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.common.AdError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class ed2 implements AdError {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f151913a;

    public ed2(@NotNull String description) {
        Intrinsics.m151744j(description, "description");
        this.f151913a = description;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ed2) && Intrinsics.m151739e(this.f151913a, ((ed2) obj).f151913a);
    }

    @Override // com.yandex.mobile.ads.common.AdError
    @NotNull
    public final String getDescription() {
        return this.f151913a;
    }

    public final int hashCode() {
        return this.f151913a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "YandexAdError(description=" + this.f151913a + ")";
    }
}
