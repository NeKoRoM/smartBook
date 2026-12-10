package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class we1 implements hf0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22765xk f160495a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private Map<String, Bitmap> f160496b;

    public /* synthetic */ we1(Context context) {
        this(context, new C22765xk(context));
    }

    public we1(@NotNull Context context, @NotNull C22765xk cacheImageProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(cacheImageProvider, "cacheImageProvider");
        this.f160495a = cacheImageProvider;
        this.f160496b = MapsKt.m151206k();
    }

    @Override // com.yandex.mobile.ads.impl.hf0
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Bitmap mo136987a(@NotNull mf0 imageValue) {
        Intrinsics.m151744j(imageValue, "imageValue");
        Bitmap bitmap = this.f160496b.get(imageValue.m138870e());
        return bitmap == null ? this.f160495a.mo136987a(imageValue) : bitmap;
    }

    @Override // com.yandex.mobile.ads.impl.hf0
    /* JADX INFO: renamed from: a */
    public final void mo136988a(@NotNull Map<String, Bitmap> images) {
        Intrinsics.m151744j(images, "images");
        this.f160496b = MapsKt.m151216u(this.f160496b, images);
    }
}
