package com.yandex.mobile.ads.impl;

import com.monetization.ads.common.AdImpressionData;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class s11 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<fz0> f158168a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<C22061me<?>> f158169b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<String> f158170c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final AdImpressionData f158171d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final Map<String, Object> f158172e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final List<d00> f158173f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final List<kr1> f158174g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private final String f158175h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private final er1 f158176i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private final C22875z5 f158177j;

    /* JADX WARN: Multi-variable type inference failed */
    public s11(@NotNull List<fz0> nativeAds, @NotNull List<? extends C22061me<?>> assets, @NotNull List<String> renderTrackingUrls, @Nullable AdImpressionData adImpressionData, @NotNull Map<String, ? extends Object> properties, @NotNull List<d00> divKitDesigns, @NotNull List<kr1> showNotices, @Nullable String str, @Nullable er1 er1Var, @Nullable C22875z5 c22875z5) {
        Intrinsics.m151744j(nativeAds, "nativeAds");
        Intrinsics.m151744j(assets, "assets");
        Intrinsics.m151744j(renderTrackingUrls, "renderTrackingUrls");
        Intrinsics.m151744j(properties, "properties");
        Intrinsics.m151744j(divKitDesigns, "divKitDesigns");
        Intrinsics.m151744j(showNotices, "showNotices");
        this.f158168a = nativeAds;
        this.f158169b = assets;
        this.f158170c = renderTrackingUrls;
        this.f158171d = adImpressionData;
        this.f158172e = properties;
        this.f158173f = divKitDesigns;
        this.f158174g = showNotices;
        this.f158175h = str;
        this.f158176i = er1Var;
        this.f158177j = c22875z5;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final C22875z5 m140595a() {
        return this.f158177j;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<C22061me<?>> m140596b() {
        return this.f158169b;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<d00> m140597c() {
        return this.f158173f;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final AdImpressionData m140598d() {
        return this.f158171d;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final List<fz0> m140599e() {
        return this.f158168a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s11)) {
            return false;
        }
        s11 s11Var = (s11) obj;
        return Intrinsics.m151739e(this.f158168a, s11Var.f158168a) && Intrinsics.m151739e(this.f158169b, s11Var.f158169b) && Intrinsics.m151739e(this.f158170c, s11Var.f158170c) && Intrinsics.m151739e(this.f158171d, s11Var.f158171d) && Intrinsics.m151739e(this.f158172e, s11Var.f158172e) && Intrinsics.m151739e(this.f158173f, s11Var.f158173f) && Intrinsics.m151739e(this.f158174g, s11Var.f158174g) && Intrinsics.m151739e(this.f158175h, s11Var.f158175h) && Intrinsics.m151739e(this.f158176i, s11Var.f158176i) && Intrinsics.m151739e(this.f158177j, s11Var.f158177j);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final Map<String, Object> m140600f() {
        return this.f158172e;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final List<String> m140601g() {
        return this.f158170c;
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public final er1 m140602h() {
        return this.f158176i;
    }

    public final int hashCode() {
        int iM142350a = C22677w8.m142350a(this.f158170c, C22677w8.m142350a(this.f158169b, this.f158168a.hashCode() * 31, 31), 31);
        AdImpressionData adImpressionData = this.f158171d;
        int iM142350a2 = C22677w8.m142350a(this.f158174g, C22677w8.m142350a(this.f158173f, (this.f158172e.hashCode() + ((iM142350a + (adImpressionData == null ? 0 : adImpressionData.hashCode())) * 31)) * 31, 31), 31);
        String str = this.f158175h;
        int iHashCode = (iM142350a2 + (str == null ? 0 : str.hashCode())) * 31;
        er1 er1Var = this.f158176i;
        int iHashCode2 = (iHashCode + (er1Var == null ? 0 : er1Var.hashCode())) * 31;
        C22875z5 c22875z5 = this.f158177j;
        return iHashCode2 + (c22875z5 != null ? c22875z5.hashCode() : 0);
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    public final List<kr1> m140603i() {
        return this.f158174g;
    }

    @NotNull
    public final String toString() {
        return "NativeAdResponse(nativeAds=" + this.f158168a + ", assets=" + this.f158169b + ", renderTrackingUrls=" + this.f158170c + ", impressionData=" + this.f158171d + ", properties=" + this.f158172e + ", divKitDesigns=" + this.f158173f + ", showNotices=" + this.f158174g + ", version=" + this.f158175h + ", settings=" + this.f158176i + ", adPod=" + this.f158177j + ")";
    }
}
