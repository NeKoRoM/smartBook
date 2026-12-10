package com.yandex.mobile.ads.impl;

import android.widget.ImageView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class ps1 extends ff0 {

    /* JADX INFO: renamed from: g */
    @NotNull
    private final ze0 f156866g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ps1(@NotNull wj1 queue, @NotNull o71.C22167b imageCache, @NotNull ze0 imageCacheKeyGenerator) {
        super(queue, imageCache);
        Intrinsics.m151744j(queue, "queue");
        Intrinsics.m151744j(imageCache, "imageCache");
        Intrinsics.m151744j(imageCacheKeyGenerator, "imageCacheKeyGenerator");
        this.f156866g = imageCacheKeyGenerator;
    }

    @Override // com.yandex.mobile.ads.impl.ff0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo136156a(@NotNull String url, int i3, int i4, @NotNull ImageView.ScaleType scaleType) {
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(scaleType, "scaleType");
        this.f156866g.getClass();
        return ze0.m143541b(url, scaleType);
    }
}
