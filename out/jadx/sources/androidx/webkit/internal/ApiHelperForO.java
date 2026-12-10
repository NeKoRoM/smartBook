package androidx.webkit.internal;

import android.content.pm.PackageInfo;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes11.dex */
@RequiresApi
public class ApiHelperForO {
    @NonNull
    @DoNotInline
    /* JADX INFO: renamed from: a */
    public static PackageInfo m41508a() {
        return WebView.getCurrentWebViewPackage();
    }

    @DoNotInline
    /* JADX INFO: renamed from: b */
    public static boolean m41509b(@NonNull WebSettings webSettings) {
        return webSettings.getSafeBrowsingEnabled();
    }

    @Nullable
    @DoNotInline
    /* JADX INFO: renamed from: c */
    public static WebChromeClient m41510c(@NonNull WebView webView) {
        return webView.getWebChromeClient();
    }

    @Nullable
    @DoNotInline
    /* JADX INFO: renamed from: d */
    public static WebViewClient m41511d(@NonNull WebView webView) {
        return webView.getWebViewClient();
    }

    @DoNotInline
    /* JADX INFO: renamed from: e */
    public static void m41512e(@NonNull WebSettings webSettings, boolean z2) {
        webSettings.setSafeBrowsingEnabled(z2);
    }
}
