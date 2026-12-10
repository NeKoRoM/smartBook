package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class o11 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22422s6 f156128a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final p41 f156129b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final s41 f156130c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final vj1<s11> f156131d;

    /* JADX INFO: renamed from: e */
    private final int f156132e;

    public o11(@NotNull C22422s6 adRequestData, @NotNull p41 nativeResponseType, @NotNull s41 sourceType, @NotNull vj1<s11> requestPolicy, int i3) {
        Intrinsics.m151744j(adRequestData, "adRequestData");
        Intrinsics.m151744j(nativeResponseType, "nativeResponseType");
        Intrinsics.m151744j(sourceType, "sourceType");
        Intrinsics.m151744j(requestPolicy, "requestPolicy");
        this.f156128a = adRequestData;
        this.f156129b = nativeResponseType;
        this.f156130c = sourceType;
        this.f156131d = requestPolicy;
        this.f156132e = i3;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22422s6 m139328a() {
        return this.f156128a;
    }

    /* JADX INFO: renamed from: b */
    public final int m139329b() {
        return this.f156132e;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final p41 m139330c() {
        return this.f156129b;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final vj1<s11> m139331d() {
        return this.f156131d;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final s41 m139332e() {
        return this.f156130c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o11)) {
            return false;
        }
        o11 o11Var = (o11) obj;
        return Intrinsics.m151739e(this.f156128a, o11Var.f156128a) && this.f156129b == o11Var.f156129b && this.f156130c == o11Var.f156130c && Intrinsics.m151739e(this.f156131d, o11Var.f156131d) && this.f156132e == o11Var.f156132e;
    }

    public final int hashCode() {
        return this.f156132e + ((this.f156131d.hashCode() + ((this.f156130c.hashCode() + ((this.f156129b.hashCode() + (this.f156128a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "NativeAdRequestData(adRequestData=" + this.f156128a + ", nativeResponseType=" + this.f156129b + ", sourceType=" + this.f156130c + ", requestPolicy=" + this.f156131d + ", adsCount=" + this.f156132e + ")";
    }
}
