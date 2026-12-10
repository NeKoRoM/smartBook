package com.iab.omid.library.applovin.publisher;

import android.annotation.SuppressLint;
import android.webkit.WebView;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.publisher.a */
/* JADX INFO: loaded from: classes6.dex */
public class C12647a extends AdSessionStatePublisher {
    @SuppressLint({"SetJavaScriptEnabled"})
    public C12647a(String str, WebView webView) {
        super(str);
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        m89311a(webView);
    }
}
