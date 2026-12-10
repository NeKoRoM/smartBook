package androidx.webkit.internal;

import android.webkit.WebView;
import androidx.webkit.WebViewRenderProcessClient;
import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface;

/* JADX INFO: loaded from: classes4.dex */
public class WebViewRenderProcessClientAdapter implements WebViewRendererClientBoundaryInterface {

    /* JADX INFO: renamed from: d */
    private static final String[] f48436d = {"WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE"};

    /* JADX INFO: renamed from: b */
    private final Executor f48437b;

    /* JADX INFO: renamed from: c */
    private final WebViewRenderProcessClient f48438c;

    @Override // org.chromium.support_lib_boundary.FeatureFlagHolderBoundaryInterface
    public final String[] getSupportedFeatures() {
        return f48436d;
    }

    @Override // org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface
    public final void onRendererResponsive(final WebView webView, InvocationHandler invocationHandler) {
        final WebViewRenderProcessImpl webViewRenderProcessImplM41576b = WebViewRenderProcessImpl.m41576b(invocationHandler);
        final WebViewRenderProcessClient webViewRenderProcessClient = this.f48438c;
        Executor executor = this.f48437b;
        if (executor == null) {
            webViewRenderProcessClient.m41470a(webView, webViewRenderProcessImplM41576b);
        } else {
            executor.execute(new Runnable() { // from class: androidx.webkit.internal.WebViewRenderProcessClientAdapter.2
                @Override // java.lang.Runnable
                public void run() {
                    webViewRenderProcessClient.m41470a(webView, webViewRenderProcessImplM41576b);
                }
            });
        }
    }

    @Override // org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface
    public final void onRendererUnresponsive(final WebView webView, InvocationHandler invocationHandler) {
        final WebViewRenderProcessImpl webViewRenderProcessImplM41576b = WebViewRenderProcessImpl.m41576b(invocationHandler);
        final WebViewRenderProcessClient webViewRenderProcessClient = this.f48438c;
        Executor executor = this.f48437b;
        if (executor == null) {
            webViewRenderProcessClient.m41471b(webView, webViewRenderProcessImplM41576b);
        } else {
            executor.execute(new Runnable() { // from class: androidx.webkit.internal.WebViewRenderProcessClientAdapter.1
                @Override // java.lang.Runnable
                public void run() {
                    webViewRenderProcessClient.m41471b(webView, webViewRenderProcessImplM41576b);
                }
            });
        }
    }
}
