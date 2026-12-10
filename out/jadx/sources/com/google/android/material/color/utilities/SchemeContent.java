package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes14.dex */
@RestrictTo
public class SchemeContent extends DynamicScheme {
    public SchemeContent(Hct hct, boolean z2, double d3) {
        super(hct, Variant.CONTENT, z2, d3, TonalPalette.m76271c(hct.m75972d(), hct.m75971c()), TonalPalette.m76271c(hct.m75972d(), Math.max(hct.m75971c() - 32.0d, hct.m75971c() * 0.5d)), TonalPalette.m76270b(DislikeAnalyzer.m75958a((Hct) new TemperatureCache(hct).m76267b(3, 6).get(2))), TonalPalette.m76271c(hct.m75972d(), hct.m75971c() / 8.0d), TonalPalette.m76271c(hct.m75972d(), (hct.m75971c() / 8.0d) + 4.0d));
    }
}
