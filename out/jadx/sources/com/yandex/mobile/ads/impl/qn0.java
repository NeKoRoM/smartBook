package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class qn0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ht1 f157356a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21976l7<String> f157357b;

    public qn0(@NotNull ht1 sliderAd, @NotNull C21976l7<String> adResponse) {
        Intrinsics.m151744j(sliderAd, "sliderAd");
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f157356a = sliderAd;
        this.f157357b = adResponse;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21976l7<String> m140101a() {
        return this.f157357b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final ht1 m140102b() {
        return this.f157356a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qn0)) {
            return false;
        }
        qn0 qn0Var = (qn0) obj;
        return Intrinsics.m151739e(this.f157356a, qn0Var.f157356a) && Intrinsics.m151739e(this.f157357b, qn0Var.f157357b);
    }

    public final int hashCode() {
        return this.f157357b.hashCode() + (this.f157356a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "LoadedFeedItem(sliderAd=" + this.f157356a + ", adResponse=" + this.f157357b + ")";
    }
}
