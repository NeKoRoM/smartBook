package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class of0 {
    /* JADX INFO: renamed from: a */
    public static boolean m139428a(@NotNull mf0 imageValue, @NotNull Map images) {
        Intrinsics.m151744j(imageValue, "imageValue");
        Intrinsics.m151744j(images, "images");
        Bitmap bitmap = (Bitmap) images.get(imageValue.m138870e());
        return (bitmap != null && bitmap.getWidth() > 1 && bitmap.getHeight() > 1) || !imageValue.m138867b();
    }
}
