package com.yandex.div.svg;

import android.graphics.drawable.PictureDrawable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lcom/yandex/div/svg/SvgCacheManager;", "", "<init>", "()V", "", "imageUrl", "Landroid/graphics/drawable/PictureDrawable;", "a", "(Ljava/lang/String;)Landroid/graphics/drawable/PictureDrawable;", "pictureDrawable", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Landroid/graphics/drawable/PictureDrawable;)V", "Ljava/util/WeakHashMap;", "Ljava/util/WeakHashMap;", "cache", "div-svg_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class SvgCacheManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final WeakHashMap cache = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public final PictureDrawable m124449a(String imageUrl) {
        Intrinsics.m151744j(imageUrl, "imageUrl");
        return (PictureDrawable) this.cache.get(imageUrl);
    }

    /* JADX INFO: renamed from: b */
    public final void m124450b(String imageUrl, PictureDrawable pictureDrawable) {
        Intrinsics.m151744j(imageUrl, "imageUrl");
        Intrinsics.m151744j(pictureDrawable, "pictureDrawable");
        this.cache.put(imageUrl, pictureDrawable);
    }
}
