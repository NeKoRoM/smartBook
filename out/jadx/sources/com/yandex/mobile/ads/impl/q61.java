package com.yandex.mobile.ads.impl;

import com.monetization.ads.common.AdImpressionData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class q61 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<C22061me<?>> f157134a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<kr1> f157135b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<String> f157136c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final String f157137d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final AdImpressionData f157138e;

    public q61(@NotNull List assets, @NotNull ArrayList showNotices, @NotNull ArrayList renderTrackingUrls, @Nullable String str, @Nullable AdImpressionData adImpressionData) {
        Intrinsics.m151744j(assets, "assets");
        Intrinsics.m151744j(showNotices, "showNotices");
        Intrinsics.m151744j(renderTrackingUrls, "renderTrackingUrls");
        this.f157134a = assets;
        this.f157135b = showNotices;
        this.f157136c = renderTrackingUrls;
        this.f157137d = str;
        this.f157138e = adImpressionData;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m139974a() {
        return this.f157137d;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<C22061me<?>> m139975b() {
        return this.f157134a;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final AdImpressionData m139976c() {
        return this.f157138e;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final List<String> m139977d() {
        return this.f157136c;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final List<kr1> m139978e() {
        return this.f157135b;
    }
}
