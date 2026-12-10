package com.yandex.div.svg;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.annotations.InternalApi;
import com.yandex.div.core.images.DivImageDownloadCallback;
import com.yandex.div.core.images.DivImageLoader;
import com.yandex.div.core.images.LoadReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p481t1.AbstractC27915a;

/* JADX INFO: loaded from: classes11.dex */
@InternalApi
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Lcom/yandex/div/svg/SvgLoadWrapper;", "Lcom/yandex/div/core/images/DivImageLoader;", "providedImageLoader", "<init>", "(Lcom/yandex/div/core/images/DivImageLoader;)V", "", "imageUrl", "a", "(Ljava/lang/String;)Lcom/yandex/div/core/images/DivImageLoader;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Z", "Lcom/yandex/div/core/images/DivImageDownloadCallback;", "callback", "Lcom/yandex/div/core/images/LoadReference;", "loadImage", "(Ljava/lang/String;Lcom/yandex/div/core/images/DivImageDownloadCallback;)Lcom/yandex/div/core/images/LoadReference;", "loadImageBytes", "Lcom/yandex/div/core/images/DivImageLoader;", "Lcom/yandex/div/svg/SvgDivImageLoader;", "Lcom/yandex/div/svg/SvgDivImageLoader;", "svgImageLoader", "div-svg_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class SvgLoadWrapper implements DivImageLoader {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivImageLoader providedImageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SvgDivImageLoader svgImageLoader;

    public SvgLoadWrapper(DivImageLoader providedImageLoader) {
        Intrinsics.m151744j(providedImageLoader, "providedImageLoader");
        this.providedImageLoader = providedImageLoader;
        this.svgImageLoader = !providedImageLoader.hasSvgSupport().booleanValue() ? new SvgDivImageLoader() : null;
    }

    /* JADX INFO: renamed from: a */
    private final DivImageLoader m124461a(String imageUrl) {
        return (this.svgImageLoader == null || !m124462b(imageUrl)) ? this.providedImageLoader : this.svgImageLoader;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m124462b(String imageUrl) {
        int iJ0 = StringsKt.m158033j0(imageUrl, '?', 0, false, 6, null);
        if (iJ0 == -1) {
            iJ0 = imageUrl.length();
        }
        String strSubstring = imageUrl.substring(0, iJ0);
        Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return StringsKt.m157980z(strSubstring, ".svg", false, 2, null);
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    public /* synthetic */ Boolean hasSvgSupport() {
        return AbstractC27915a.m167484a(this);
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    public LoadReference loadImage(String imageUrl, DivImageDownloadCallback callback) {
        Intrinsics.m151744j(imageUrl, "imageUrl");
        Intrinsics.m151744j(callback, "callback");
        LoadReference loadReferenceLoadImage = m124461a(imageUrl).loadImage(imageUrl, callback);
        Intrinsics.m151743i(loadReferenceLoadImage, "getProperLoader(imageUrl…Image(imageUrl, callback)");
        return loadReferenceLoadImage;
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    public /* synthetic */ LoadReference loadImage(String str, DivImageDownloadCallback divImageDownloadCallback, int i3) {
        return AbstractC27915a.m167485b(this, str, divImageDownloadCallback, i3);
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    public LoadReference loadImageBytes(String imageUrl, DivImageDownloadCallback callback) {
        Intrinsics.m151744j(imageUrl, "imageUrl");
        Intrinsics.m151744j(callback, "callback");
        LoadReference loadReferenceLoadImageBytes = m124461a(imageUrl).loadImageBytes(imageUrl, callback);
        Intrinsics.m151743i(loadReferenceLoadImageBytes, "getProperLoader(imageUrl…Bytes(imageUrl, callback)");
        return loadReferenceLoadImageBytes;
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    public /* synthetic */ LoadReference loadImageBytes(String str, DivImageDownloadCallback divImageDownloadCallback, int i3) {
        return AbstractC27915a.m167486c(this, str, divImageDownloadCallback, i3);
    }
}
