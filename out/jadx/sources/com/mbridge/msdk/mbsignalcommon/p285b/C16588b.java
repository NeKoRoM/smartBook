package com.mbridge.msdk.mbsignalcommon.p285b;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.b.b */
/* JADX INFO: loaded from: classes2.dex */
public class C16588b implements InterfaceC16630d {
    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
    /* JADX INFO: renamed from: a */
    public void mo113374a(WebView webView) {
        C16489af.m112964a("WindVaneWebView", "onRenderProcessGone");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
    /* JADX INFO: renamed from: a */
    public void mo113442a(WebView webView, int i3) {
        C16489af.m112964a("WindVaneWebView", "readyState");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
    /* JADX INFO: renamed from: a */
    public void mo113375a(WebView webView, int i3, String str, String str2) {
        C16489af.m112964a("WindVaneWebView", "onReceivedError");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
    /* JADX INFO: renamed from: a */
    public void mo113443a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        C16489af.m112964a("WindVaneWebView", "onReceivedSslError");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
    /* JADX INFO: renamed from: a */
    public void mo113376a(WebView webView, String str) {
        C16489af.m112964a("WindVaneWebView", "onPageFinished");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
    /* JADX INFO: renamed from: a */
    public void mo113444a(WebView webView, String str, Bitmap bitmap) {
        C16489af.m112964a("WindVaneWebView", "onPageStarted");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
    /* JADX INFO: renamed from: b */
    public void mo113448b(WebView webView, int i3) {
        C16489af.m112964a("WindVaneWebView", "onProgressChanged");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
    /* JADX INFO: renamed from: b */
    public boolean mo113449b(WebView webView, String str) {
        C16489af.m112964a("WindVaneWebView", "shouldOverrideUrlLoading");
        return true;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
    /* JADX INFO: renamed from: c */
    public void mo113450c(WebView webView, int i3) {
        C16489af.m112964a("WindVaneWebView", "loadingResourceStatus");
    }
}
