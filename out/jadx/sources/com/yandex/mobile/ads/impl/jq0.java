package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import com.monetization.ads.mediation.nativeads.MediatedNativeAdImage;
import com.monetization.ads.mediation.nativeads.MediatedNativeAdMedia;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@SourceDebugExtension
public final class jq0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final xe0 f154266a;

    public jq0(@NotNull xe0 imageAssetConverter) {
        Intrinsics.m151744j(imageAssetConverter, "imageAssetConverter");
        this.f154266a = imageAssetConverter;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final ms0 m137819a(@NotNull Map<String, Bitmap> imageValues, @Nullable MediatedNativeAdImage mediatedNativeAdImage, @Nullable MediatedNativeAdMedia mediatedNativeAdMedia) {
        Intrinsics.m151744j(imageValues, "imageValues");
        fq0 fq0Var = mediatedNativeAdMedia != null ? new fq0(null, mediatedNativeAdMedia.getAspectRatio()) : null;
        mf0 mf0VarM142717a = this.f154266a.m142717a(imageValues, mediatedNativeAdImage);
        List listT = mf0VarM142717a != null ? CollectionsKt.m151048t(mf0VarM142717a) : null;
        if (fq0Var == null && listT == null) {
            return null;
        }
        return new ms0(fq0Var, null, listT);
    }
}
