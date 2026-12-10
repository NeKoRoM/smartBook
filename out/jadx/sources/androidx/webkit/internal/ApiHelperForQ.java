package androidx.webkit.internal;

import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes13.dex */
@RequiresApi
public class ApiHelperForQ {
    @DoNotInline
    @Deprecated
    /* JADX INFO: renamed from: a */
    public static int m41526a(@NonNull WebSettings webSettings) {
        return webSettings.getForceDark();
    }

    @Nullable
    @DoNotInline
    /* JADX INFO: renamed from: b */
    public static WebViewRenderProcess m41527b(@NonNull WebView webView) {
        return webView.getWebViewRenderProcess();
    }

    @Nullable
    @DoNotInline
    /* JADX INFO: renamed from: c */
    public static WebViewRenderProcessClient m41528c(@NonNull WebView webView) {
        return webView.getWebViewRenderProcessClient();
    }

    @DoNotInline
    @Deprecated
    /* JADX INFO: renamed from: d */
    public static void m41529d(@NonNull WebSettings webSettings, int i3) {
        webSettings.setForceDark(i3);
    }

    @DoNotInline
    /* JADX INFO: renamed from: e */
    public static void m41530e(@NonNull WebView webView, @Nullable androidx.webkit.WebViewRenderProcessClient webViewRenderProcessClient) {
        webView.setWebViewRenderProcessClient(webViewRenderProcessClient != null ? new WebViewRenderProcessClientFrameworkAdapter(webViewRenderProcessClient) : null);
    }

    @DoNotInline
    /* JADX INFO: renamed from: f */
    public static void m41531f(@NonNull WebView webView, @NonNull Executor executor, @Nullable androidx.webkit.WebViewRenderProcessClient webViewRenderProcessClient) {
        webView.setWebViewRenderProcessClient(executor, webViewRenderProcessClient != null ? new WebViewRenderProcessClientFrameworkAdapter(webViewRenderProcessClient) : null);
    }

    @DoNotInline
    /* JADX INFO: renamed from: g */
    public static boolean m41532g(@NonNull WebViewRenderProcess webViewRenderProcess) {
        return webViewRenderProcess.terminate();
    }
}
