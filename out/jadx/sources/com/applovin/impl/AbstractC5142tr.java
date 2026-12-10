package com.applovin.impl;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import com.unity3d.ads.adplayer.AndroidWebViewClient;

/* JADX INFO: renamed from: com.applovin.impl.tr */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC5142tr {
    /* JADX INFO: renamed from: a */
    public static void m52726a(final WebView webView) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.n60
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC5142tr.m52729b(webView);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m52727a(final WebView webView, final String str) {
        if (webView == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.p60
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC5142tr.m52730b(webView, str);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m52728a(final WebView webView, final String str, String str2, C5018j c5018j) {
        if (webView == null) {
            return;
        }
        try {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52227a(str2, "Forwarding \"" + str + "\" to WebView");
            }
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.o60
                @Override // java.lang.Runnable
                public final void run() {
                    webView.loadUrl(str);
                }
            });
        } catch (Throwable th) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52228a(str2, "Unable to forward to WebView", th);
            }
            c5018j.m51997D().m49520a(str2, th, CollectionUtils.hashMap("operation", str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m52729b(WebView webView) {
        ViewParent parent = webView.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(webView);
        }
        webView.loadUrl(AndroidWebViewClient.BLANK_PAGE);
        webView.onPause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m52730b(WebView webView, String str) {
        if (AbstractC5340z3.m54351e()) {
            webView.evaluateJavascript(str, null);
            return;
        }
        webView.loadUrl("javascript:" + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m52731c(WebView webView) {
        m52726a(webView);
        webView.removeAllViews();
        webView.destroyDrawingCache();
        webView.destroy();
    }

    /* JADX INFO: renamed from: d */
    public static void m52733d(final WebView webView) {
        if (webView == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.q60
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC5142tr.m52731c(webView);
            }
        });
    }
}
