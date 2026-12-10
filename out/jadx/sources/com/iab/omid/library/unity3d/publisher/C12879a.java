package com.iab.omid.library.unity3d.publisher;

import android.annotation.SuppressLint;
import android.webkit.WebView;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.publisher.a */
/* JADX INFO: loaded from: classes8.dex */
public class C12879a extends AdSessionStatePublisher {
    @SuppressLint({"SetJavaScriptEnabled"})
    public C12879a(String str, WebView webView) {
        super(str);
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        m90480a(webView);
    }
}
