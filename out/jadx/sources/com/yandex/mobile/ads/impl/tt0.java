package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import com.monetization.ads.mediation.nativeads.MediatedNativeAdImage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class tt0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final a10 f158931a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final kf0 f158932b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Point f158933c;

    public /* synthetic */ tt0(Context context) {
        this(context, new a10(), new kf0());
    }

    @JvmOverloads
    public tt0(@NotNull Context context, @NotNull a10 drawableConverter, @NotNull kf0 imageSizeValidator) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(drawableConverter, "drawableConverter");
        Intrinsics.m151744j(imageSizeValidator, "imageSizeValidator");
        this.f158931a = drawableConverter;
        this.f158932b = imageSizeValidator;
        this.f158933c = kb1.m138119b(context);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final LinkedHashSet m141176a(@NotNull List images) {
        Intrinsics.m151744j(images, "images");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = images.iterator();
        while (it.hasNext()) {
            MediatedNativeAdImage mediatedNativeAdImage = (MediatedNativeAdImage) it.next();
            String url = mediatedNativeAdImage.getUrl();
            int width = mediatedNativeAdImage.getWidth();
            int height = mediatedNativeAdImage.getHeight();
            if (url.length() > 0) {
                this.f158932b.getClass();
                if (width <= 0 || height <= 0) {
                    Point point = this.f158933c;
                    linkedHashSet.add(new mf0(point.x, point.y, url, null, 56));
                }
            }
        }
        return linkedHashSet;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final LinkedHashMap m141177b(@NotNull List nativeAdImages) {
        Intrinsics.m151744j(nativeAdImages, "nativeAdImages");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = nativeAdImages.iterator();
        while (it.hasNext()) {
            MediatedNativeAdImage mediatedNativeAdImage = (MediatedNativeAdImage) it.next();
            Drawable drawable = mediatedNativeAdImage.getDrawable();
            String url = mediatedNativeAdImage.getUrl();
            if (drawable != null && url.length() > 0) {
                this.f158931a.getClass();
                Bitmap bitmapM133671a = a10.m133671a(drawable);
                if (bitmapM133671a != null) {
                    linkedHashMap.put(url, bitmapM133671a);
                }
            }
        }
        return linkedHashMap;
    }
}
