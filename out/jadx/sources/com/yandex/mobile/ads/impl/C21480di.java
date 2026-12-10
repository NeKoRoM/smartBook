package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.di */
/* JADX INFO: loaded from: classes5.dex */
public class C21480di {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ms1 f151517a;

    protected C21480di(@NotNull ms1 sizeInfo) {
        Intrinsics.m151744j(sizeInfo, "sizeInfo");
        this.f151517a = sizeInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ms1 m135467a() {
        return this.f151517a;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof C21480di) && Intrinsics.m151739e(((C21480di) obj).f151517a, this.f151517a);
    }

    public final int hashCode() {
        return this.f151517a.hashCode();
    }

    @NotNull
    public final String toString() {
        return this.f151517a.toString();
    }
}
