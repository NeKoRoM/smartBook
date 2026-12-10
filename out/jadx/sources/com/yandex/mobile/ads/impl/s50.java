package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class s50 extends n60 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ht1 f158199a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21976l7<String> f158200b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<te1> f158201c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s50(@NotNull ht1 sliderAd, @NotNull C21976l7 adResponse, @NotNull ArrayList preloadedDivKitDesigns) {
        super(0);
        Intrinsics.m151744j(sliderAd, "sliderAd");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(preloadedDivKitDesigns, "preloadedDivKitDesigns");
        this.f158199a = sliderAd;
        this.f158200b = adResponse;
        this.f158201c = preloadedDivKitDesigns;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21976l7<String> m140619a() {
        return this.f158200b;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<te1> m140620b() {
        return this.f158201c;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final ht1 m140621c() {
        return this.f158199a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s50)) {
            return false;
        }
        s50 s50Var = (s50) obj;
        return Intrinsics.m151739e(this.f158199a, s50Var.f158199a) && Intrinsics.m151739e(this.f158200b, s50Var.f158200b) && Intrinsics.m151739e(this.f158201c, s50Var.f158201c);
    }

    public final int hashCode() {
        return this.f158201c.hashCode() + ((this.f158200b.hashCode() + (this.f158199a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "FeedItem(sliderAd=" + this.f158199a + ", adResponse=" + this.f158200b + ", preloadedDivKitDesigns=" + this.f158201c + ")";
    }
}
