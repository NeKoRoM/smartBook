package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.util.LruCache;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class f12 implements o71.InterfaceC22168c {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final LruCache<String, Bitmap> f152257a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ze0 f152258b;

    public f12(@NotNull p71 bitmapLruCache, @NotNull ze0 imageCacheKeyGenerator) {
        Intrinsics.m151744j(bitmapLruCache, "bitmapLruCache");
        Intrinsics.m151744j(imageCacheKeyGenerator, "imageCacheKeyGenerator");
        this.f152257a = bitmapLruCache;
        this.f152258b = imageCacheKeyGenerator;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Bitmap m136069a(@NotNull String url) {
        Intrinsics.m151744j(url, "url");
        this.f152258b.getClass();
        return this.f152257a.get(ze0.m143539a(url));
    }

    @Override // com.yandex.mobile.ads.impl.o71.InterfaceC22168c
    /* JADX INFO: renamed from: a */
    public final void mo136070a(@NotNull String url, @NotNull Bitmap bitmap) {
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(bitmap, "bitmap");
        this.f152258b.getClass();
        this.f152257a.put(ze0.m143539a(url), bitmap);
    }
}
