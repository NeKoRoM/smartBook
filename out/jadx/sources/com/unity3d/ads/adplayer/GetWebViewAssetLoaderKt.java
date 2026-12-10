package com.unity3d.ads.adplayer;

import android.content.Context;
import android.webkit.WebResourceResponse;
import androidx.webkit.WebViewAssetLoader;
import com.json.C13474fc;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.log.DeviceLog;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m150671d2 = {"guessMimeType", "", C13474fc.c.f100191c, "provideGetWebViewCacheAssetLoader", "Lcom/unity3d/ads/adplayer/GetWebViewCacheAssetLoader;", "context", "Landroid/content/Context;", "unity-ads_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class GetWebViewAssetLoaderKt {
    @NotNull
    public static final String guessMimeType(@NotNull String filePath) {
        Intrinsics.m151744j(filePath, "filePath");
        String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(filePath);
        Intrinsics.m151743i(strGuessContentTypeFromName, "guessContentTypeFromName(filePath)");
        return strGuessContentTypeFromName;
    }

    @NotNull
    public static final GetWebViewCacheAssetLoader provideGetWebViewCacheAssetLoader(@NotNull final Context context) {
        Intrinsics.m151744j(context, "context");
        return new GetWebViewCacheAssetLoader() { // from class: com.unity3d.ads.adplayer.d
            @Override // com.unity3d.ads.adplayer.GetWebViewCacheAssetLoader, kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GetWebViewAssetLoaderKt.provideGetWebViewCacheAssetLoader$lambda$1(context);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebViewAssetLoader provideGetWebViewCacheAssetLoader$lambda$1(final Context context) {
        Intrinsics.m151744j(context, "$context");
        WebViewAssetLoader webViewAssetLoaderM41455b = new WebViewAssetLoader.Builder().m41454a(UnityAdsConstants.DefaultUrls.WEBVIEW_ASSET_PATH, new WebViewAssetLoader.PathHandler() { // from class: com.unity3d.ads.adplayer.e
            @Override // androidx.webkit.WebViewAssetLoader.PathHandler
            /* JADX INFO: renamed from: a */
            public final WebResourceResponse mo41453a(String str) {
                return GetWebViewAssetLoaderKt.provideGetWebViewCacheAssetLoader$lambda$1$lambda$0(context, str);
            }
        }).m41456c(UnityAdsConstants.DefaultUrls.WEBVIEW_DOMAIN).m41455b();
        Intrinsics.m151743i(webViewAssetLoaderM41455b, "Builder()\n        .addPa…_DOMAIN)\n        .build()");
        return webViewAssetLoaderM41455b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebResourceResponse provideGetWebViewCacheAssetLoader$lambda$1$lambda$0(Context context, String path) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Intrinsics.m151744j(context, "$context");
        Intrinsics.m151744j(path, "path");
        try {
            InputStream inputStreamOpen = context.getAssets().open(path);
            Intrinsics.m151743i(inputStreamOpen, "context.assets.open(path)");
            return new WebResourceResponse(guessMimeType(path), null, inputStreamOpen);
        } catch (Exception unused) {
            DeviceLog.debug("Webview Asset not found: %s", path);
            return null;
        }
    }
}
