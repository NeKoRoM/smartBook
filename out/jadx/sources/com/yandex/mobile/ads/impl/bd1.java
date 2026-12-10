package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class bd1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22162o4 f150341a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final tj0 f150342b;

    public bd1(@NotNull C22162o4 playingAdInfo, @NotNull tj0 playingVideoAd) {
        Intrinsics.m151744j(playingAdInfo, "playingAdInfo");
        Intrinsics.m151744j(playingVideoAd, "playingVideoAd");
        this.f150341a = playingAdInfo;
        this.f150342b = playingVideoAd;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22162o4 m134350a() {
        return this.f150341a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final tj0 m134351b() {
        return this.f150342b;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final C22162o4 m134352c() {
        return this.f150341a;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final tj0 m134353d() {
        return this.f150342b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bd1)) {
            return false;
        }
        bd1 bd1Var = (bd1) obj;
        return Intrinsics.m151739e(this.f150341a, bd1Var.f150341a) && Intrinsics.m151739e(this.f150342b, bd1Var.f150342b);
    }

    public final int hashCode() {
        return this.f150342b.hashCode() + (this.f150341a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "PlayingAdData(playingAdInfo=" + this.f150341a + ", playingVideoAd=" + this.f150342b + ")";
    }
}
