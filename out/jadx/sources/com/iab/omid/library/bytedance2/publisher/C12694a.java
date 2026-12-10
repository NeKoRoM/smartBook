package com.iab.omid.library.bytedance2.publisher;

import android.annotation.SuppressLint;
import android.webkit.WebView;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.publisher.a */
/* JADX INFO: loaded from: classes3.dex */
public class C12694a extends AdSessionStatePublisher {
    @SuppressLint({"SetJavaScriptEnabled"})
    public C12694a(WebView webView) {
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        m89549a(webView);
    }
}
