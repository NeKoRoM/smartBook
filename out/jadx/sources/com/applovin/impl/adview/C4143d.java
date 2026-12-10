package com.applovin.impl.adview;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;

/* JADX INFO: renamed from: com.applovin.impl.adview.d */
/* JADX INFO: loaded from: classes12.dex */
class C4143d {

    /* JADX INFO: renamed from: a */
    private final C5018j f52998a;

    /* JADX INFO: renamed from: b */
    private final WebViewRenderProcessClient f52999b = new a();

    /* JADX INFO: renamed from: com.applovin.impl.adview.d$a */
    /* JADX INFO: loaded from: classes14.dex */
    class a extends WebViewRenderProcessClient {
        a() {
        }

        @Override // android.webkit.WebViewRenderProcessClient
        public void onRenderProcessResponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
        }

        @Override // android.webkit.WebViewRenderProcessClient
        public void onRenderProcessUnresponsive(WebView webView, WebViewRenderProcess webViewRenderProcess) {
            if (webView instanceof C4139b) {
                AbstractC4963b currentAd = ((C4139b) webView).getCurrentAd();
                C4143d.this.f52998a.m52003I();
                if (C5030n.m52216a()) {
                    C4143d.this.f52998a.m52003I().m52230b("AdWebViewRenderProcessClient", "WebView render process unresponsive for ad: " + currentAd);
                }
            }
        }
    }

    C4143d(C5018j c5018j) {
        this.f52998a = c5018j;
    }

    /* JADX INFO: renamed from: a */
    WebViewRenderProcessClient m45993a() {
        return this.f52999b;
    }
}
