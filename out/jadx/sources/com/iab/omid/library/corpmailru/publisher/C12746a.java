package com.iab.omid.library.corpmailru.publisher;

import android.annotation.SuppressLint;
import android.webkit.WebView;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.publisher.a */
/* JADX INFO: loaded from: classes14.dex */
public class C12746a extends AdSessionStatePublisher {
    @SuppressLint({"SetJavaScriptEnabled"})
    public C12746a(WebView webView) {
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        m89813a(webView);
    }
}
