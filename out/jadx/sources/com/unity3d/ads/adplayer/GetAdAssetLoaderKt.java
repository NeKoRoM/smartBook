package com.unity3d.ads.adplayer;

import android.content.Context;
import android.webkit.WebResourceResponse;
import androidx.webkit.WebViewAssetLoader;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.log.DeviceLog;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, m150671d2 = {"provideGetAdCacheAssetLoader", "Lcom/unity3d/ads/adplayer/GetAdAssetLoader;", "context", "Landroid/content/Context;", "unity-ads_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class GetAdAssetLoaderKt {
    @NotNull
    public static final GetAdAssetLoader provideGetAdCacheAssetLoader(@NotNull final Context context) {
        Intrinsics.m151744j(context, "context");
        return new GetAdAssetLoader() { // from class: com.unity3d.ads.adplayer.b
            @Override // com.unity3d.ads.adplayer.GetAdAssetLoader, kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GetAdAssetLoaderKt.provideGetAdCacheAssetLoader$lambda$1(context);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebViewAssetLoader provideGetAdCacheAssetLoader$lambda$1(final Context context) {
        Intrinsics.m151744j(context, "$context");
        WebViewAssetLoader webViewAssetLoaderM41455b = new WebViewAssetLoader.Builder().m41454a(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, new WebViewAssetLoader.PathHandler() { // from class: com.unity3d.ads.adplayer.c
            @Override // androidx.webkit.WebViewAssetLoader.PathHandler
            /* JADX INFO: renamed from: a */
            public final WebResourceResponse mo41453a(String str) {
                return GetAdAssetLoaderKt.provideGetAdCacheAssetLoader$lambda$1$lambda$0(context, str);
            }
        }).m41456c("cdn-creatives-cf-prd.acquire.unity3dusercontent.com").m41455b();
        Intrinsics.m151743i(webViewAssetLoaderM41455b, "Builder()\n        .addPa…_DOMAIN)\n        .build()");
        return webViewAssetLoaderM41455b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WebResourceResponse provideGetAdCacheAssetLoader$lambda$1$lambda$0(Context context, String path) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Intrinsics.m151744j(context, "$context");
        Intrinsics.m151744j(path, "path");
        try {
            return new WebResourceResponse(GetWebViewAssetLoaderKt.guessMimeType(path), null, new FileInputStream(new File(context.getFilesDir(), "unityads/" + path)));
        } catch (Exception unused) {
            DeviceLog.debug("Ad Asset not found: %s", path);
            return null;
        }
    }
}
