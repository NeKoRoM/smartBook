package com.yandex.mobile.ads.impl;

import com.yandex.div.core.view2.Div2View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class te1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final d00 f158747a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Div2View f158748b;

    public te1(@NotNull d00 divKitDesign, @NotNull Div2View preloadedDivView) {
        Intrinsics.m151744j(divKitDesign, "divKitDesign");
        Intrinsics.m151744j(preloadedDivView, "preloadedDivView");
        this.f158747a = divKitDesign;
        this.f158748b = preloadedDivView;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final d00 m141068a() {
        return this.f158747a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final Div2View m141069b() {
        return this.f158748b;
    }
}
