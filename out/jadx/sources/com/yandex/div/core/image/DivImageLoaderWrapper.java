package com.yandex.div.core.image;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.images.DivImageDownloadCallback;
import com.yandex.div.core.images.DivImageLoader;
import com.yandex.div.core.images.LoadReference;
import com.yandex.div.svg.SvgLoadWrapper;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p481t1.AbstractC27915a;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0011R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m150671d2 = {"Lcom/yandex/div/core/image/DivImageLoaderWrapper;", "Lcom/yandex/div/core/images/DivImageLoader;", "providedImageLoader", "<init>", "(Lcom/yandex/div/core/images/DivImageLoader;)V", "", "initialUrl", "a", "(Ljava/lang/String;)Ljava/lang/String;", "imageUrl", "Lcom/yandex/div/core/images/DivImageDownloadCallback;", "callback", "Lcom/yandex/div/core/images/LoadReference;", "loadImage", "(Ljava/lang/String;Lcom/yandex/div/core/images/DivImageDownloadCallback;)Lcom/yandex/div/core/images/LoadReference;", "loadImageBytes", "Lcom/yandex/div/svg/SvgLoadWrapper;", "Lcom/yandex/div/svg/SvgLoadWrapper;", "imageLoader", "", "Lcom/yandex/div/core/image/DivImageUrlModifier;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "modifiers", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivImageLoaderWrapper implements DivImageLoader {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SvgLoadWrapper imageLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List modifiers;

    public DivImageLoaderWrapper(DivImageLoader providedImageLoader) {
        Intrinsics.m151744j(providedImageLoader, "providedImageLoader");
        this.imageLoader = new SvgLoadWrapper(providedImageLoader);
        this.modifiers = CollectionsKt.m151033e(new DivImageAssetUrlModifier());
    }

    /* JADX INFO: renamed from: a */
    private final String m120516a(String initialUrl) {
        Iterator it = this.modifiers.iterator();
        while (it.hasNext()) {
            initialUrl = ((DivImageUrlModifier) it.next()).mo120515a(initialUrl);
        }
        return initialUrl;
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    public /* synthetic */ Boolean hasSvgSupport() {
        return AbstractC27915a.m167484a(this);
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    public LoadReference loadImage(String imageUrl, DivImageDownloadCallback callback) {
        Intrinsics.m151744j(imageUrl, "imageUrl");
        Intrinsics.m151744j(callback, "callback");
        return this.imageLoader.loadImage(m120516a(imageUrl), callback);
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    public /* synthetic */ LoadReference loadImage(String str, DivImageDownloadCallback divImageDownloadCallback, int i3) {
        return AbstractC27915a.m167485b(this, str, divImageDownloadCallback, i3);
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    public LoadReference loadImageBytes(String imageUrl, DivImageDownloadCallback callback) {
        Intrinsics.m151744j(imageUrl, "imageUrl");
        Intrinsics.m151744j(callback, "callback");
        return this.imageLoader.loadImageBytes(m120516a(imageUrl), callback);
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    public /* synthetic */ LoadReference loadImageBytes(String str, DivImageDownloadCallback divImageDownloadCallback, int i3) {
        return AbstractC27915a.m167486c(this, str, divImageDownloadCallback, i3);
    }
}
