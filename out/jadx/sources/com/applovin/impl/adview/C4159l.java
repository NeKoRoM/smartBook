package com.applovin.impl.adview;

import android.content.Context;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.impl.AbstractC4496j3;
import com.applovin.impl.AbstractC5340z3;
import com.applovin.impl.C4923rr;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;

/* JADX INFO: renamed from: com.applovin.impl.adview.l */
/* JADX INFO: loaded from: classes5.dex */
public class C4159l extends AbstractC4496j3 {

    /* JADX INFO: renamed from: c */
    private final String f53033c;

    public C4159l(String str, AbstractC4963b abstractC4963b, C4923rr c4923rr, Context context) {
        super(context);
        this.f53033c = str;
        setBackgroundColor(0);
        WebSettings settings = getSettings();
        settings.setSupportMultipleWindows(false);
        settings.setJavaScriptEnabled(true);
        if (abstractC4963b.m51715P0()) {
            applySettings(abstractC4963b);
        } else {
            settings.setAllowFileAccess(true);
            if (AbstractC5340z3.m54351e() && abstractC4963b.m51708L0()) {
                WebView.setWebContentsDebuggingEnabled(true);
            }
        }
        setWebViewClient(c4923rr);
        setWebChromeClient(new WebChromeClient());
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setScrollBarStyle(33554432);
    }

    /* JADX INFO: renamed from: a */
    public void m46022a(String str) {
        loadDataWithBaseURL(this.f53033c, str, "text/html", null, "");
    }
}
