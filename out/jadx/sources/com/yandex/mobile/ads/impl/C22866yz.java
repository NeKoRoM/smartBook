package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.yz */
/* JADX INFO: loaded from: classes14.dex */
public final class C22866yz {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final EnumC22913zz f161716a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f161717b;

    public C22866yz(@NotNull EnumC22913zz type, @NotNull String assetName) {
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(assetName, "assetName");
        this.f161716a = type;
        this.f161717b = assetName;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m143458a() {
        return this.f161717b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final EnumC22913zz m143459b() {
        return this.f161716a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22866yz)) {
            return false;
        }
        C22866yz c22866yz = (C22866yz) obj;
        return this.f161716a == c22866yz.f161716a && Intrinsics.m151739e(this.f161717b, c22866yz.f161717b);
    }

    public final int hashCode() {
        return this.f161717b.hashCode() + (this.f161716a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "DivKitAsset(type=" + this.f161716a + ", assetName=" + this.f161717b + ")";
    }
}
