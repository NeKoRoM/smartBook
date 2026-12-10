package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Bitmap;
import com.monetization.ads.mediation.nativeads.MediatedNativeAdImage;
import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class xe0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final kf0 f160860a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final jf0 f160861b;

    public /* synthetic */ xe0(Context context, kf0 kf0Var) {
        this(context, kf0Var, new jf0(context));
    }

    @JvmOverloads
    public xe0(@NotNull Context context, @NotNull kf0 imageSizeValidator, @NotNull jf0 imageSizeTypeProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(imageSizeValidator, "imageSizeValidator");
        Intrinsics.m151744j(imageSizeTypeProvider, "imageSizeTypeProvider");
        this.f160860a = imageSizeValidator;
        this.f160861b = imageSizeTypeProvider;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final mf0 m142717a(@NotNull Map<String, Bitmap> imageValues, @Nullable MediatedNativeAdImage mediatedNativeAdImage) {
        Intrinsics.m151744j(imageValues, "imageValues");
        if (mediatedNativeAdImage == null) {
            return null;
        }
        String url = mediatedNativeAdImage.getUrl();
        int width = mediatedNativeAdImage.getWidth();
        int height = mediatedNativeAdImage.getHeight();
        this.f160860a.getClass();
        if (width > 0 && height > 0) {
            return new mf0(width, height, url, this.f160861b.m137759a(width, height), 48);
        }
        Bitmap bitmap = imageValues.get(url);
        if (bitmap == null) {
            return null;
        }
        int width2 = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        return new mf0(width2, height2, url, this.f160861b.m137759a(width2, height2), 48);
    }
}
