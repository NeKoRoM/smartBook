package com.mbridge.msdk.mbsignalcommon.p285b;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16628b;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.b.a */
/* JADX INFO: loaded from: classes9.dex */
public class C16587a implements InterfaceC16628b {
    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
    /* JADX INFO: renamed from: a */
    public void mo113374a(WebView webView) {
        C16489af.m112964a("RVWindVaneWebView", "onRenderProcessGone");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
    /* JADX INFO: renamed from: a */
    public void mo113442a(WebView webView, int i3) {
        C16489af.m112964a("RVWindVaneWebView", "readyState");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
    /* JADX INFO: renamed from: a */
    public void mo113375a(WebView webView, int i3, String str, String str2) {
        C16489af.m112964a("RVWindVaneWebView", "onReceivedError");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
    /* JADX INFO: renamed from: a */
    public void mo113443a(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        C16489af.m112964a("RVWindVaneWebView", "onReceivedSslError");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
    /* JADX INFO: renamed from: a */
    public void mo113376a(WebView webView, String str) {
        C16489af.m112964a("RVWindVaneWebView", "onPageFinished");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
    /* JADX INFO: renamed from: a */
    public final void mo113444a(WebView webView, String str, Bitmap bitmap) {
        C16489af.m112964a("RVWindVaneWebView", "onPageStarted");
    }

    /* JADX INFO: renamed from: a */
    public void mo113445a(WebView webView, String str, String str2, int i3, int i4) {
        C16489af.m112964a("RVWindVaneWebView", "loadAds");
    }

    /* JADX INFO: renamed from: a */
    public void mo113446a(Object obj) {
        C16489af.m112964a("RVWindVaneWebView", "getEndScreenInfo");
    }

    /* JADX INFO: renamed from: a */
    public void mo113447a(Object obj, String str) {
        C16489af.m112964a("RVWindVaneWebView", "operateComponent");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
    /* JADX INFO: renamed from: b */
    public final void mo113448b(WebView webView, int i3) {
        C16489af.m112964a("RVWindVaneWebView", "onProgressChanged");
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
    /* JADX INFO: renamed from: b */
    public final boolean mo113449b(WebView webView, String str) {
        C16489af.m112964a("RVWindVaneWebView", "shouldOverrideUrlLoading");
        return true;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d
    /* JADX INFO: renamed from: c */
    public final void mo113450c(WebView webView, int i3) {
        C16489af.m112964a("RVWindVaneWebView", "loadingResourceStatus");
    }
}
