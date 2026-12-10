package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class f90 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f152326a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f152327b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final qo1 f152328c;

    public f90(@NotNull C21976l7<?> adResponse, @NotNull String htmlResponse, @NotNull qo1 sdkFullscreenHtmlAd) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(htmlResponse, "htmlResponse");
        Intrinsics.m151744j(sdkFullscreenHtmlAd, "sdkFullscreenHtmlAd");
        this.f152326a = adResponse;
        this.f152327b = htmlResponse;
        this.f152328c = sdkFullscreenHtmlAd;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21976l7<?> m136121a() {
        return this.f152326a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final qo1 m136122b() {
        return this.f152328c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f90)) {
            return false;
        }
        f90 f90Var = (f90) obj;
        return Intrinsics.m151739e(this.f152326a, f90Var.f152326a) && Intrinsics.m151739e(this.f152327b, f90Var.f152327b) && Intrinsics.m151739e(this.f152328c, f90Var.f152328c);
    }

    public final int hashCode() {
        return this.f152328c.hashCode() + C22159o3.m139341a(this.f152327b, this.f152326a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "FullScreenDataHolder(adResponse=" + this.f152326a + ", htmlResponse=" + this.f152327b + ", sdkFullscreenHtmlAd=" + this.f152328c + ")";
    }
}
