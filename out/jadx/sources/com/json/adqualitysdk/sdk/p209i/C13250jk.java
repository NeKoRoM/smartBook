package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Bitmap;
import android.webkit.JsPromptResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.RequiresApi;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jk */
/* JADX INFO: loaded from: classes10.dex */
public class C13250jk implements InterfaceC13252jm {

    /* JADX INFO: renamed from: ﻛ */
    private static Map<WebView, C13250jk> f98901 = new WeakHashMap();

    /* JADX INFO: renamed from: ﻐ */
    private String f98902;

    /* JADX INFO: renamed from: ｋ */
    private Set<InterfaceC13252jm> f98903 = new HashSet();

    /* JADX INFO: renamed from: ﾇ */
    private C13254jo f98904;

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jk$1, reason: invalid class name */
    final class AnonymousClass1 extends WebChromeClient {

        /* JADX INFO: renamed from: ﾇ */
        private boolean f98906 = false;

        AnonymousClass1() {
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            C13250jk.this.mo90795(webView, str2);
            return false;
        }

        @Override // android.webkit.WebChromeClient
        public final void onProgressChanged(WebView webView, int i3) {
            if (i3 != 100 || this.f98906) {
                return;
            }
            this.f98906 = true;
            C13250jk.this.mo90796(webView);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.jk$4, reason: invalid class name */
    /* JADX INFO: loaded from: classes8.dex */
    final class AnonymousClass4 extends WebViewClient {

        /* JADX INFO: renamed from: ｋ */
        private boolean f98908 = false;

        /* JADX INFO: renamed from: ﾇ */
        private boolean f98909 = false;

        /* JADX INFO: renamed from: ﻐ */
        private String f98907 = null;

        AnonymousClass4() {
        }

        /* JADX INFO: renamed from: ｋ */
        private boolean m93110(WebView webView, String str) {
            if (!str.startsWith(C13250jk.this.f98902)) {
                return false;
            }
            this.f98907 = webView.getOriginalUrl();
            String strSubstring = str.substring(C13250jk.this.f98902.length());
            C13250jk c13250jk = C13250jk.this;
            c13250jk.mo90794(webView, c13250jk.f98902, strSubstring);
            return true;
        }

        /* JADX INFO: renamed from: ﾒ */
        private boolean m93111(WebView webView) {
            if (this.f98908 && this.f98909) {
                return true;
            }
            return (webView.getOriginalUrl() == null || this.f98907 == null || webView.getOriginalUrl().equals(this.f98907)) ? false : true;
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            C13250jk.this.mo90796(webView);
            this.f98908 = false;
            this.f98909 = true;
            if (this.f98907 == null) {
                this.f98907 = webView.getOriginalUrl();
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            C13250jk.this.mo90796(webView);
            this.f98908 = true;
        }

        @Override // android.webkit.WebViewClient
        @RequiresApi
        public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (m93110(webView, str)) {
                return true;
            }
            if (this.f98907 == null) {
                this.f98907 = webView.getOriginalUrl();
            }
            C13250jk.this.mo90793(webView, str, m93111(webView));
            this.f98909 = true;
            this.f98908 = false;
            return false;
        }
    }

    private C13250jk(WebView webView, String str) {
        this.f98902 = str;
        C13254jo c13254jo = new C13254jo(webView);
        this.f98904 = c13254jo;
        c13254jo.m93122(new AnonymousClass4());
        this.f98904.m93121(new AnonymousClass1());
    }

    /* JADX INFO: renamed from: ﻐ */
    public static C13250jk m93101(WebView webView, String str) {
        C13250jk c13250jk = f98901.get(webView);
        if (c13250jk != null) {
            return c13250jk;
        }
        C13250jk c13250jk2 = new C13250jk(webView, str);
        f98901.put(webView, c13250jk2);
        return c13250jk2;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final void m93103() {
        this.f98904.m93121(new AnonymousClass1());
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13252jm
    /* JADX INFO: renamed from: ﻛ */
    public final void mo90793(WebView webView, String str, boolean z2) {
        for (InterfaceC13252jm interfaceC13252jm : new HashSet(this.f98903)) {
            if (interfaceC13252jm != null) {
                interfaceC13252jm.mo90793(webView, str, z2);
            }
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m93104(InterfaceC13252jm interfaceC13252jm) {
        this.f98903.remove(interfaceC13252jm);
    }

    /* JADX INFO: renamed from: ﻛ */
    public final boolean m93105() {
        return this.f98904.m93123();
    }

    /* JADX INFO: renamed from: ｋ */
    public final C13017au.c m93106() {
        return this.f98904.m93124();
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13252jm
    /* JADX INFO: renamed from: ｋ */
    public final void mo90794(WebView webView, String str, String str2) {
        for (InterfaceC13252jm interfaceC13252jm : new HashSet(this.f98903)) {
            if (interfaceC13252jm != null) {
                interfaceC13252jm.mo90794(webView, str, str2);
            }
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public final void m93107(InterfaceC13252jm interfaceC13252jm) {
        this.f98903.add(interfaceC13252jm);
    }

    /* JADX INFO: renamed from: ﾇ */
    public final WebView m93108() {
        return this.f98904.m93125();
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13252jm
    /* JADX INFO: renamed from: ﾇ */
    public final void mo90795(WebView webView, String str) {
        for (InterfaceC13252jm interfaceC13252jm : new HashSet(this.f98903)) {
            if (interfaceC13252jm != null) {
                interfaceC13252jm.mo90795(webView, str);
            }
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m93109() {
        this.f98904.m93122(new AnonymousClass4());
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13252jm
    /* JADX INFO: renamed from: ﾒ */
    public final void mo90796(WebView webView) {
        for (InterfaceC13252jm interfaceC13252jm : new HashSet(this.f98903)) {
            if (interfaceC13252jm != null) {
                interfaceC13252jm.mo90796(webView);
            }
        }
    }
}
