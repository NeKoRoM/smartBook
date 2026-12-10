package com.iab.omid.library.mmadbridge.publisher;

import android.annotation.SuppressLint;
import android.webkit.WebView;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.publisher.a */
/* JADX INFO: loaded from: classes14.dex */
public class C12832a extends AdSessionStatePublisher {
    @SuppressLint({"SetJavaScriptEnabled"})
    public C12832a(String str, WebView webView) {
        super(str);
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        m90238a(webView);
    }
}
