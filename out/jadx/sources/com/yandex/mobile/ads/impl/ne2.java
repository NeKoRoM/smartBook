package com.yandex.mobile.ads.impl;

import android.graphics.Bitmap;
import com.yandex.mobile.ads.nativeads.NativeAdImage;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ne2 implements NativeAdImage {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21685gr f155892a;

    public ne2(@NotNull C21685gr image) {
        Intrinsics.m151744j(image, "image");
        this.f155892a = image;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ne2) && Intrinsics.m151739e(this.f155892a, ((ne2) obj).f155892a);
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAdImage
    @Nullable
    public final Bitmap getBitmap() {
        return this.f155892a.m136789a();
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAdImage
    public final int getHeight() {
        return this.f155892a.m136790b();
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAdImage
    public final int getWidth() {
        return this.f155892a.m136792d();
    }

    public final int hashCode() {
        return this.f155892a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "YandexNativeAdImageAdapter(image=" + this.f155892a + ")";
    }
}
