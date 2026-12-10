package com.yandex.mobile.ads.impl;

import android.view.ContextThemeWrapper;
import com.yandex.div.core.Div2Context;
import com.yandex.div.core.DivConfiguration;
import com.yandex.div2.DivData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class n50 extends Div2Context {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final kt1 f155799a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n50(@NotNull ContextThemeWrapper baseContext, @NotNull DivConfiguration configuration, @NotNull kt1 sliderAdsBindingExtensionHandler) {
        super(baseContext, configuration, 0, 4, null);
        Intrinsics.m151744j(baseContext, "baseContext");
        Intrinsics.m151744j(configuration, "configuration");
        Intrinsics.m151744j(sliderAdsBindingExtensionHandler, "sliderAdsBindingExtensionHandler");
        this.f155799a = sliderAdsBindingExtensionHandler;
    }

    /* JADX INFO: renamed from: a */
    public final void m139035a(@NotNull DivData divData, @NotNull ht1 nativeAdPrivate) {
        Intrinsics.m151744j(divData, "divData");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        this.f155799a.m138313a(divData, nativeAdPrivate);
    }
}
