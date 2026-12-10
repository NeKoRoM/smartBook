package com.yandex.mobile.ads.impl;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes7.dex */
final class qg2 implements Runnable {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ WebView f157307b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ String f157308c;

    qg2(WebView webView, String str) {
        this.f157307b = webView;
        this.f157308c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f157307b.loadUrl(this.f157308c);
    }
}
