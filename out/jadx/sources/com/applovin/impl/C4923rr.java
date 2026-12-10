package com.applovin.impl;

import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebView;
import com.applovin.impl.adview.C4159l;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.applovin.impl.rr */
/* JADX INFO: loaded from: classes4.dex */
public class C4923rr extends C4834pi {

    /* JADX INFO: renamed from: a */
    private final C5030n f57888a;

    /* JADX INFO: renamed from: b */
    private WeakReference f57889b;

    /* JADX INFO: renamed from: com.applovin.impl.rr$a */
    /* JADX INFO: loaded from: classes12.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo51318a(Uri uri, C4159l c4159l);

        /* JADX INFO: renamed from: a */
        void mo51319a(C4159l c4159l);

        /* JADX INFO: renamed from: a */
        void mo51320a(C4159l c4159l, Bundle bundle);

        /* JADX INFO: renamed from: b */
        void mo51321b(Uri uri, C4159l c4159l);

        /* JADX INFO: renamed from: b */
        void mo51322b(C4159l c4159l);

        /* JADX INFO: renamed from: c */
        void mo51323c(C4159l c4159l);

        /* JADX INFO: renamed from: d */
        void mo51324d(C4159l c4159l);
    }

    public C4923rr(C5018j c5018j) {
        this.f57888a = c5018j.m52003I();
    }

    /* JADX INFO: renamed from: a */
    private void m51316a(WebView webView, String str) {
        if (C5030n.m52216a()) {
            this.f57888a.m52231d("WebViewButtonClient", "Processing click on ad URL \"" + str + "\"");
        }
        if (str == null || !(webView instanceof C4159l)) {
            return;
        }
        C4159l c4159l = (C4159l) webView;
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        String host = uri.getHost();
        String path = uri.getPath();
        a aVar = (a) this.f57889b.get();
        if ("applovin".equalsIgnoreCase(scheme) && "com.applovin.sdk".equalsIgnoreCase(host) && aVar != null) {
            if ("/track_click".equals(path)) {
                aVar.mo51322b(c4159l);
                return;
            }
            if ("/close_ad".equals(path)) {
                aVar.mo51319a(c4159l);
                return;
            }
            if ("/skip_ad".equals(path)) {
                aVar.mo51324d(c4159l);
                return;
            }
            if ("/direct_download".equals(path)) {
                aVar.mo51320a(c4159l, AbstractC5140tp.m52718a(uri));
                return;
            }
            if ("/load_url".equals(path)) {
                aVar.mo51318a(uri, c4159l);
                return;
            }
            if ("/template_error".equals(path)) {
                aVar.mo51321b(uri, c4159l);
                return;
            }
            if ("/fully_watched".equals(path)) {
                aVar.mo51323c(c4159l);
                return;
            }
            if (C5030n.m52216a()) {
                this.f57888a.m52234k("WebViewButtonClient", "Unknown URL: " + str);
            }
            if (C5030n.m52216a()) {
                this.f57888a.m52234k("WebViewButtonClient", "Path: " + path);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51317a(WeakReference weakReference) {
        this.f57889b = weakReference;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        m51316a(webView, str);
        return true;
    }
}
