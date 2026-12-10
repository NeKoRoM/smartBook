package com.yandex.mobile.ads.impl;

import com.monetization.ads.common.AdImpressionData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class fz0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final tk1 f152570a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private List<? extends C22061me<?>> f152571b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final String f152572c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f152573d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final fn0 f152574e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final AdImpressionData f152575f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final k70 f152576g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private final k70 f152577h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final List<String> f152578i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final List<kr1> f152579j;

    public fz0(@NotNull tk1 responseNativeType, @NotNull List<? extends C22061me<?>> assets, @Nullable String str, @Nullable String str2, @Nullable fn0 fn0Var, @Nullable AdImpressionData adImpressionData, @Nullable k70 k70Var, @Nullable k70 k70Var2, @NotNull List<String> renderTrackingUrls, @NotNull List<kr1> showNotices) {
        Intrinsics.m151744j(responseNativeType, "responseNativeType");
        Intrinsics.m151744j(assets, "assets");
        Intrinsics.m151744j(renderTrackingUrls, "renderTrackingUrls");
        Intrinsics.m151744j(showNotices, "showNotices");
        this.f152570a = responseNativeType;
        this.f152571b = assets;
        this.f152572c = str;
        this.f152573d = str2;
        this.f152574e = fn0Var;
        this.f152575f = adImpressionData;
        this.f152576g = k70Var;
        this.f152577h = k70Var2;
        this.f152578i = renderTrackingUrls;
        this.f152579j = showNotices;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m136489a() {
        return this.f152572c;
    }

    /* JADX INFO: renamed from: a */
    public final void m136490a(@NotNull ArrayList arrayList) {
        Intrinsics.m151744j(arrayList, "<set-?>");
        this.f152571b = arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<C22061me<?>> m136491b() {
        return this.f152571b;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final AdImpressionData m136492c() {
        return this.f152575f;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m136493d() {
        return this.f152573d;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final fn0 m136494e() {
        return this.f152574e;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fz0)) {
            return false;
        }
        fz0 fz0Var = (fz0) obj;
        return this.f152570a == fz0Var.f152570a && Intrinsics.m151739e(this.f152571b, fz0Var.f152571b) && Intrinsics.m151739e(this.f152572c, fz0Var.f152572c) && Intrinsics.m151739e(this.f152573d, fz0Var.f152573d) && Intrinsics.m151739e(this.f152574e, fz0Var.f152574e) && Intrinsics.m151739e(this.f152575f, fz0Var.f152575f) && Intrinsics.m151739e(this.f152576g, fz0Var.f152576g) && Intrinsics.m151739e(this.f152577h, fz0Var.f152577h) && Intrinsics.m151739e(this.f152578i, fz0Var.f152578i) && Intrinsics.m151739e(this.f152579j, fz0Var.f152579j);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final List<String> m136495f() {
        return this.f152578i;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final tk1 m136496g() {
        return this.f152570a;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final List<kr1> m136497h() {
        return this.f152579j;
    }

    public final int hashCode() {
        int iM142350a = C22677w8.m142350a(this.f152571b, this.f152570a.hashCode() * 31, 31);
        String str = this.f152572c;
        int iHashCode = (iM142350a + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f152573d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        fn0 fn0Var = this.f152574e;
        int iHashCode3 = (iHashCode2 + (fn0Var == null ? 0 : fn0Var.hashCode())) * 31;
        AdImpressionData adImpressionData = this.f152575f;
        int iHashCode4 = (iHashCode3 + (adImpressionData == null ? 0 : adImpressionData.hashCode())) * 31;
        k70 k70Var = this.f152576g;
        int iHashCode5 = (iHashCode4 + (k70Var == null ? 0 : k70Var.hashCode())) * 31;
        k70 k70Var2 = this.f152577h;
        return this.f152579j.hashCode() + C22677w8.m142350a(this.f152578i, (iHashCode5 + (k70Var2 != null ? k70Var2.hashCode() : 0)) * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "Native(responseNativeType=" + this.f152570a + ", assets=" + this.f152571b + ", adId=" + this.f152572c + ", info=" + this.f152573d + ", link=" + this.f152574e + ", impressionData=" + this.f152575f + ", hideConditions=" + this.f152576g + ", showConditions=" + this.f152577h + ", renderTrackingUrls=" + this.f152578i + ", showNotices=" + this.f152579j + ")";
    }
}
