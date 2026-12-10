package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class xm1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22375rj f161001a;

    public /* synthetic */ xm1() {
        this(new C22375rj());
    }

    public xm1(@NotNull C22375rj bitmapProvider) {
        Intrinsics.m151744j(bitmapProvider, "bitmapProvider");
        this.f161001a = bitmapProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Bitmap m142799a(@NotNull Drawable drawable) {
        Bitmap bitmapCreateBitmap;
        Intrinsics.m151744j(drawable, "drawable");
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            C22375rj c22375rj = this.f161001a;
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            c22375rj.getClass();
            Intrinsics.m151744j(config, "config");
            bitmapCreateBitmap = Bitmap.createBitmap(1, 1, config);
            Intrinsics.m151743i(bitmapCreateBitmap, "createBitmap(...)");
        } else {
            C22375rj c22375rj2 = this.f161001a;
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            c22375rj2.getClass();
            Intrinsics.m151744j(config2, "config");
            bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, config2);
            Intrinsics.m151743i(bitmapCreateBitmap, "createBitmap(...)");
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }
}
