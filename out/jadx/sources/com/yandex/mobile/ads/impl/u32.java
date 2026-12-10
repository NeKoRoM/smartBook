package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class u32 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<i42<v51>> f159108a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final b82 f159109b;

    public u32(@NotNull ArrayList videoAdsInfo, @Nullable b82 b82Var) {
        Intrinsics.m151744j(videoAdsInfo, "videoAdsInfo");
        this.f159108a = videoAdsInfo;
        this.f159109b = b82Var;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final i42<v51> m141350a() {
        return (i42) CollectionsKt.m151148u0(this.f159108a);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<i42<v51>> m141351b() {
        return this.f159108a;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final b82 m141352c() {
        return this.f159109b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u32)) {
            return false;
        }
        u32 u32Var = (u32) obj;
        return Intrinsics.m151739e(this.f159108a, u32Var.f159108a) && Intrinsics.m151739e(this.f159109b, u32Var.f159109b);
    }

    public final int hashCode() {
        int iHashCode = this.f159108a.hashCode() * 31;
        b82 b82Var = this.f159109b;
        return iHashCode + (b82Var == null ? 0 : b82Var.hashCode());
    }

    @NotNull
    public final String toString() {
        return "Video(videoAdsInfo=" + this.f159108a + ", videoSettings=" + this.f159109b + ")";
    }
}
