package com.mbridge.msdk.mbsignalcommon.base;

import android.net.http.SslError;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbsignalcommon.windvane.InterfaceC16630d;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import java.io.File;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.base.b */
/* JADX INFO: loaded from: classes10.dex */
public class C16592b extends WebViewClient {

    /* JADX INFO: renamed from: a */
    private InterfaceC16591a f124029a;

    /* JADX INFO: renamed from: b */
    private InterfaceC16630d f124030b;

    /* JADX INFO: renamed from: a */
    public final void m113456a(InterfaceC16591a interfaceC16591a) {
        this.f124029a = interfaceC16591a;
    }

    /* JADX INFO: renamed from: a */
    public final void m113457a(InterfaceC16630d interfaceC16630d) {
        this.f124030b = interfaceC16630d;
    }

    /* JADX INFO: renamed from: a */
    protected final boolean m113458a(String str, String str2) {
        try {
            return new File(str).getCanonicalFile().getPath().startsWith(new File(str2).getCanonicalFile().getPath());
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC16591a m113459b() {
        return this.f124029a;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        InterfaceC16630d interfaceC16630d = this.f124030b;
        if (interfaceC16630d != null) {
            interfaceC16630d.mo113376a(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i3, String str, String str2) {
        super.onReceivedError(webView, i3, str, str2);
        InterfaceC16630d interfaceC16630d = this.f124030b;
        if (interfaceC16630d != null) {
            interfaceC16630d.mo113375a(webView, i3, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        InterfaceC16630d interfaceC16630d = this.f124030b;
        if (interfaceC16630d != null) {
            interfaceC16630d.mo113443a(webView, sslErrorHandler, sslError);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        C16489af.m112967b("BaseWebViewClient", "WebView called onRenderProcessGone");
        if (webView != null) {
            try {
                ViewGroup viewGroup = (ViewGroup) webView.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(webView);
                }
                if (webView instanceof WindVaneWebView) {
                    ((WindVaneWebView) webView).release();
                } else {
                    webView.destroy();
                }
            } catch (Throwable th) {
                C16489af.m112967b("BaseWebViewClient", th.getMessage());
                return true;
            }
        }
        InterfaceC16630d interfaceC16630d = this.f124030b;
        if (interfaceC16630d != null) {
            interfaceC16630d.mo113374a(webView);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        InterfaceC16591a interfaceC16591a = this.f124029a;
        if (interfaceC16591a != null && interfaceC16591a.mo113455a(str)) {
            return true;
        }
        InterfaceC16630d interfaceC16630d = this.f124030b;
        if (interfaceC16630d != null) {
            interfaceC16630d.mo113449b(webView, str);
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
