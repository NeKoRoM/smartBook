package p481t1;

import com.yandex.div.core.images.DivImageDownloadCallback;
import com.yandex.div.core.images.DivImageLoader;
import com.yandex.div.core.images.LoadReference;

/* JADX INFO: renamed from: t1.a */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC27915a {
    /* JADX INFO: renamed from: a */
    public static Boolean m167484a(DivImageLoader divImageLoader) {
        return Boolean.FALSE;
    }

    /* JADX INFO: renamed from: b */
    public static LoadReference m167485b(DivImageLoader divImageLoader, String str, DivImageDownloadCallback divImageDownloadCallback, int i3) {
        return divImageLoader.loadImage(str, divImageDownloadCallback);
    }

    /* JADX INFO: renamed from: c */
    public static LoadReference m167486c(DivImageLoader divImageLoader, String str, DivImageDownloadCallback divImageDownloadCallback, int i3) {
        return divImageLoader.loadImageBytes(str, divImageDownloadCallback);
    }
}
