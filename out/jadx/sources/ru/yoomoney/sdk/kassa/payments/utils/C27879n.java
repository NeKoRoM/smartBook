package ru.yoomoney.sdk.kassa.payments.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.util.Log;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.utils.n */
/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class C27879n extends WebViewClient {

    /* JADX INFO: renamed from: a */
    public final String f194153a;

    /* JADX INFO: renamed from: b */
    public final WebViewFragment.InterfaceC27861b f194154b;

    /* JADX INFO: renamed from: c */
    public final WebTrustManager f194155c;

    public C27879n(String str, WebViewFragment.InterfaceC27861b interfaceC27861b, WebTrustManager webViewTrustManager) {
        Intrinsics.m151744j(webViewTrustManager, "webViewTrustManager");
        this.f194153a = str;
        this.f194154b = interfaceC27861b;
        this.f194155c = webViewTrustManager;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        WebViewFragment.InterfaceC27861b interfaceC27861b = this.f194154b;
        if (interfaceC27861b != null) {
            interfaceC27861b.mo167189a();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        WebViewFragment.InterfaceC27861b interfaceC27861b = this.f194154b;
        if (interfaceC27861b != null) {
            interfaceC27861b.mo167192c();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i3, String str, String str2) {
        WebViewFragment.InterfaceC27861b interfaceC27861b = this.f194154b;
        if (interfaceC27861b != null) {
            interfaceC27861b.mo167189a();
            if (i3 == -2 || i3 == -6) {
                interfaceC27861b = null;
            }
            if (interfaceC27861b != null) {
                interfaceC27861b.mo167190a(i3, str, str2);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView view, SslErrorHandler sslErrorHandler, SslError error) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(error, "error");
        WebTrustManager webTrustManager = this.f194155c;
        Context context = view.getContext();
        Intrinsics.m151743i(context, "view.context");
        if (!webTrustManager.checkCertificate(context, error)) {
            super.onReceivedSslError(view, sslErrorHandler, error);
        } else if (sslErrorHandler != null) {
            sslErrorHandler.proceed();
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView view, String url) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(url, "url");
        String str = this.f194153a;
        if (str == null) {
            throw new IllegalStateException("returnUrl should be present");
        }
        if (!StringsKt.m157971R(url, str, false, 2, null)) {
            view.loadUrl(url);
            return true;
        }
        Log.d("WebViewFragment", "success: " + url);
        WebViewFragment.InterfaceC27861b interfaceC27861b = this.f194154b;
        if (interfaceC27861b != null) {
            interfaceC27861b.onSuccess();
        }
        view.stopLoading();
        return true;
    }
}
