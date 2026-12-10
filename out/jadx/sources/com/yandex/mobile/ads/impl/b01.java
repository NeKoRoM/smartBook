package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Bitmap;
import com.monetization.ads.mediation.nativeads.MediatedNativeAd;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b01 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lz0 f150167a;

    public /* synthetic */ b01(Context context) {
        this(context, new lz0(context));
    }

    public b01(@NotNull Context context, @NotNull lz0 nativeAdAssetsConverter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAdAssetsConverter, "nativeAdAssetsConverter");
        this.f150167a = nativeAdAssetsConverter;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21976l7<s11> m134144a(@NotNull MediatedNativeAd mediatedNativeAd, @NotNull Map<String, Bitmap> imageValues, @NotNull tk1 responseNativeType) {
        Intrinsics.m151744j(mediatedNativeAd, "mediatedNativeAd");
        Intrinsics.m151744j(imageValues, "imageValues");
        Intrinsics.m151744j(responseNativeType, "responseNativeType");
        return new C21976l7.a().m138438a(new s11(CollectionsKt.m151033e(new fz0(responseNativeType, this.f150167a.m138684a(mediatedNativeAd.getMediatedNativeAdAssets(), imageValues), null, null, null, null, null, null, CollectionsKt.m151042n(), CollectionsKt.m151042n())), CollectionsKt.m151042n(), CollectionsKt.m151042n(), null, new HashMap(), CollectionsKt.m151042n(), CollectionsKt.m151042n(), null, null, null)).m138439a();
    }
}
