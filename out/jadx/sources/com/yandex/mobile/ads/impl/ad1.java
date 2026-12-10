package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ad1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22107n4 f149912a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final tj0 f149913b;

    public ad1(@NotNull C22107n4 playingAdInfo, @NotNull tj0 playingVideoAd) {
        Intrinsics.m151744j(playingAdInfo, "playingAdInfo");
        Intrinsics.m151744j(playingVideoAd, "playingVideoAd");
        this.f149912a = playingAdInfo;
        this.f149913b = playingVideoAd;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22107n4 m133921a() {
        return this.f149912a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final tj0 m133922b() {
        return this.f149913b;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final C22107n4 m133923c() {
        return this.f149912a;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final tj0 m133924d() {
        return this.f149913b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ad1)) {
            return false;
        }
        ad1 ad1Var = (ad1) obj;
        return Intrinsics.m151739e(this.f149912a, ad1Var.f149912a) && Intrinsics.m151739e(this.f149913b, ad1Var.f149913b);
    }

    public final int hashCode() {
        return this.f149913b.hashCode() + (this.f149912a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "PlayingAdData(playingAdInfo=" + this.f149912a + ", playingVideoAd=" + this.f149913b + ")";
    }
}
