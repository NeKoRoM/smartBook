package com.yandex.mobile.ads.nativeads;

import com.monetization.ads.nativeads.CustomizableMediaView;
import com.yandex.mobile.ads.impl.e21;
import com.yandex.mobile.ads.impl.z21;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.nativeads.g */
/* JADX INFO: loaded from: classes8.dex */
public final class C22922g {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static e21 m143654a(@NotNull NativeAdViewBinder binder) {
        Intrinsics.m151744j(binder, "binder");
        return new e21(new e21.C21516a(binder.getNativeAdView(), z21.f161762c, MapsKt.m151206k()).m135655a(binder.getAgeView()).m135661b(binder.getBodyView()).m135664c(binder.getCallToActionView()).m135667d(binder.getDomainView()).m135653a(binder.getFaviconView()).m135660b(binder.getFeedbackView()).m135663c(binder.getIconView()).m135656a((CustomizableMediaView) binder.getMediaView()).m135668e(binder.getPriceView()).m135651a(binder.getRatingView()).m135671f(binder.getReviewCountView()).m135672g(binder.getSponsoredView()).m135673h(binder.getTitleView()).m135674i(binder.getWarningView()), 0);
    }
}
