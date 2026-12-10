package com.bytedance.sdk.component.NjR;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebBackForwardList;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.component.sdk.annotation.RequiresApi;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.component.NjR.wN */
/* JADX INFO: loaded from: classes8.dex */
public class C5938wN extends WebViewClient {

    /* JADX INFO: renamed from: Sg */
    private final YFl.InterfaceC28273YFl f63940Sg;
    private final WebViewClient YFl;

    /* JADX INFO: renamed from: tN */
    private final List<String> f63941tN;

    public C5938wN(YFl.InterfaceC28273YFl interfaceC28273YFl, WebViewClient webViewClient, List<String> list) {
        this.f63940Sg = interfaceC28273YFl;
        this.YFl = webViewClient;
        this.f63941tN = list;
    }

    private int YFl(WebView webView) {
        try {
            WebBackForwardList webBackForwardListCopyBackForwardList = webView.copyBackForwardList();
            if (webBackForwardListCopyBackForwardList != null) {
                return webBackForwardListCopyBackForwardList.getCurrentIndex() + 1;
            }
            return -1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        this.YFl.onPageFinished(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        YFl.InterfaceC28273YFl interfaceC28273YFl = this.f63940Sg;
        if (interfaceC28273YFl != null) {
            interfaceC28273YFl.YFl(YFl(webView));
        }
        this.YFl.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i3, String str, String str2) {
        this.YFl.onReceivedError(webView, i3, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.YFl.onReceivedError(webView, webResourceRequest, webResourceError);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        if (Build.VERSION.SDK_INT >= 23) {
            this.YFl.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.YFl.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return Build.VERSION.SDK_INT >= 26 ? this.YFl.onRenderProcessGone(webView, renderProcessGoneDetail) : super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    @RequiresApi(api = 21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        YFl.InterfaceC28273YFl interfaceC28273YFl;
        if (C5931Sg.YFl(this.f63941tN, webResourceRequest.getUrl().toString()) && (interfaceC28273YFl = this.f63940Sg) != null) {
            interfaceC28273YFl.YFl();
        }
        return this.YFl.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return this.YFl.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        YFl.InterfaceC28273YFl interfaceC28273YFl = this.f63940Sg;
        if (interfaceC28273YFl != null) {
            interfaceC28273YFl.YFl();
        }
        return this.YFl.shouldOverrideUrlLoading(webView, str);
    }
}
