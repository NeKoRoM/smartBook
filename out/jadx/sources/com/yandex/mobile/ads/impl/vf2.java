package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes.dex */
public final class vf2 extends AbstractC21456d8 {
    @SuppressLint({"SetJavaScriptEnabled"})
    public vf2(WebView webView) {
        if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        m135252a(webView);
    }
}
