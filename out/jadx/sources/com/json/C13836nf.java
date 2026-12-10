package com.json;

import android.annotation.TargetApi;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.utils.Logger;

/* JADX INFO: renamed from: com.ironsource.nf */
/* JADX INFO: loaded from: classes10.dex */
public class C13836nf extends WebViewClient {

    /* JADX INFO: renamed from: b */
    private static final String f102306b = "nf";

    /* JADX INFO: renamed from: a */
    private final InterfaceC13552hg.a f102307a;

    public C13836nf(InterfaceC13552hg.a aVar) {
        this.f102307a = aVar;
    }

    /* JADX INFO: renamed from: a */
    private String m97101a(String str, String str2) {
        return "ISNAdViewWebClient | External Adunit failed to load." + str + " Status code: " + str2;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i3, String str, String str2) {
        try {
            this.f102307a.mo95170a(m97101a("onReceivedError", String.valueOf(i3)));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        super.onReceivedError(webView, i3, str, str2);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(23)
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        try {
            this.f102307a.mo95170a(m97101a("onReceivedErrorM", String.valueOf(webResourceError.getErrorCode())));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        try {
            this.f102307a.mo95170a(m97101a("onReceivedHttpError", String.valueOf(webResourceResponse.getStatusCode())));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(26)
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        try {
            Logger.m98224e(f102306b, "Chromium process crashed - detail.didCrash():" + renderProcessGoneDetail.didCrash());
            this.f102307a.mo95171b(renderProcessGoneDetail.didCrash() ? "Render process was observed to crash" : "Render process was killed by the system");
            return true;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return true;
        }
    }
}
