package com.yandex.div.core.util;

import android.graphics.drawable.PictureDrawable;
import android.net.Uri;
import androidx.core.graphics.drawable.DrawableKt;
import com.yandex.div.core.images.BitmapSource;
import com.yandex.div.core.images.CachedBitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Landroid/graphics/drawable/PictureDrawable;", "Landroid/net/Uri;", "imageUrl", "", "bytes", "Lcom/yandex/div/core/images/CachedBitmap;", "a", "(Landroid/graphics/drawable/PictureDrawable;Landroid/net/Uri;[B)Lcom/yandex/div/core/images/CachedBitmap;", "div_release"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class ImageUtilsKt {
    /* JADX INFO: renamed from: a */
    public static final CachedBitmap m120805a(PictureDrawable pictureDrawable, Uri imageUrl, byte[] bArr) {
        Intrinsics.m151744j(pictureDrawable, "<this>");
        Intrinsics.m151744j(imageUrl, "imageUrl");
        return new CachedBitmap(DrawableKt.m27212b(pictureDrawable, 0, 0, null, 7, null), bArr, imageUrl, BitmapSource.MEMORY);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ CachedBitmap m120806b(PictureDrawable pictureDrawable, Uri uri, byte[] bArr, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            bArr = null;
        }
        return m120805a(pictureDrawable, uri, bArr);
    }
}
