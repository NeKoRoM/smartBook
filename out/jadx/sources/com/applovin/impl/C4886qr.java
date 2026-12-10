package com.applovin.impl;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.network.C5056e;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.applovin.impl.qr */
/* JADX INFO: loaded from: classes.dex */
public class C4886qr extends C4834pi {

    /* JADX INFO: renamed from: a */
    private final C5018j f57606a;

    /* JADX INFO: renamed from: b */
    private final C5030n f57607b;

    /* JADX INFO: renamed from: c */
    private WebView f57608c;

    /* JADX INFO: renamed from: d */
    private boolean f57609d;

    /* JADX INFO: renamed from: e */
    private final Set f57610e = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: com.applovin.impl.qr$a */
    /* JADX INFO: loaded from: classes11.dex */
    class a extends WebViewClient {
        a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            C5030n unused = C4886qr.this.f57607b;
            if (C5030n.m52216a()) {
                C4886qr.this.f57607b.m52227a("WebTrackerManager", "Successfully initialized web view for postbacks");
            }
            C4886qr.this.f57609d = true;
        }
    }

    public C4886qr(C5018j c5018j) {
        this.f57606a = c5018j;
        this.f57607b = c5018j.m52003I();
    }

    /* JADX INFO: renamed from: a */
    private WebView m50913a(String str) {
        return m50914a(str, false);
    }

    /* JADX INFO: renamed from: a */
    private WebView m50914a(String str, boolean z2) {
        AbstractC5325yp.m54250b();
        WebView webViewM54247b = AbstractC5325yp.m54247b(C5018j.m51984m(), "web tracker");
        if (webViewM54247b == null) {
            return null;
        }
        webViewM54247b.getSettings().setJavaScriptEnabled(true);
        webViewM54247b.setWebViewClient(this);
        if (z2 && m50926d()) {
            webViewM54247b.setWebViewClient(new a());
        }
        webViewM54247b.loadData("<html><head><link rel=\"icon\" href=\"data:,\">" + str + "</head><body></body></html>", "text/html", C16907C.UTF8_NAME);
        return webViewM54247b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m50916a() {
        this.f57608c.destroy();
        this.f57608c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void m50920b(final WebView webView) {
        if (webView == null || !this.f57610e.remove(webView)) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.e20
            @Override // java.lang.Runnable
            public final void run() {
                webView.destroy();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m50919b() {
        WebView webViewM50914a = m50914a("<script>window.al_firePostback = function(url) {\n    setTimeout(function() {\n        var img = new Image();\n        img.src = url;\n    }, 100);\n}\n</script>", true);
        this.f57608c = webViewM50914a;
        if (webViewM50914a == null && C5030n.m52216a()) {
            this.f57607b.m52230b("WebTrackerManager", "Failed to preload postback web view");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m50922b(C5056e c5056e, AppLovinPostbackListener appLovinPostbackListener) {
        String strAppendQueryParameters = StringUtils.appendQueryParameters(c5056e.m52268f(), c5056e.m52271i(), ((Boolean) this.f57606a.m52027a(C5097sj.f58986k3)).booleanValue());
        if (this.f57608c == null) {
            WebView webViewM50914a = m50914a("<script>window.al_firePostback = function(url) {\n    setTimeout(function() {\n        var img = new Image();\n        img.src = url;\n    }, 100);\n}\n</script>", true);
            this.f57608c = webViewM50914a;
            if (webViewM50914a == null) {
                if (C5030n.m52216a()) {
                    this.f57607b.m52230b("WebTrackerManager", "Failed to fire postback since web view could not be created");
                }
                appLovinPostbackListener.onPostbackFailure(strAppendQueryParameters, -1);
                return;
            }
        }
        if (m50926d() && !this.f57609d) {
            if (C5030n.m52216a()) {
                this.f57607b.m52230b("WebTrackerManager", "Failed to fire postback since web view was not initialized in time");
            }
            HashMap<String, String> mapHashMap = CollectionUtils.hashMap("top_main_method", "firePostback");
            mapHashMap.put("url", strAppendQueryParameters);
            this.f57606a.m51997D().m49512a(C4540ka.f55764d0, (Map) mapHashMap);
            appLovinPostbackListener.onPostbackFailure(strAppendQueryParameters, -1);
            return;
        }
        AbstractC5142tr.m52727a(this.f57608c, "al_firePostback('" + strAppendQueryParameters + "')");
        appLovinPostbackListener.onPostbackSuccess(strAppendQueryParameters);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m50924c(String str) {
        final WebView webViewM50913a = m50913a(str);
        if (webViewM50913a != null) {
            this.f57610e.add(webViewM50913a);
            AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.d20
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53782b.m50920b(webViewM50913a);
                }
            }, ((Integer) this.f57606a.m52027a(C5097sj.f58817N2)).intValue());
        } else if (C5030n.m52216a()) {
            this.f57607b.m52230b("WebTrackerManager", "Failed to fire tracker since web view could not be created");
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m50926d() {
        return ((Boolean) this.f57606a.m52027a(C5097sj.f58852S2)).booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public void m50929a(final C5056e c5056e, final AppLovinPostbackListener appLovinPostbackListener) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.b20
            @Override // java.lang.Runnable
            public final void run() {
                this.f53220b.m50922b(c5056e, appLovinPostbackListener);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public void m50930b(final String str) {
        if (!AppLovinSdkUtils.isValidString(str)) {
            if (C5030n.m52216a()) {
                this.f57607b.m52230b("WebTrackerManager", "Failed to fire tracker due to empty script string");
            }
        } else if (str.startsWith("<script")) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.c20
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53520b.m50924c(str);
                }
            });
        } else if (C5030n.m52216a()) {
            this.f57607b.m52230b("WebTrackerManager", "Failed to fire tracker due to improperly formatted script tag");
        }
    }

    /* JADX INFO: renamed from: c */
    public void m50931c() {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.z10
            @Override // java.lang.Runnable
            public final void run() {
                this.f60753b.m50919b();
            }
        });
    }

    @Override // com.applovin.impl.C4834pi, android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (webView == this.f57608c) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.a20
                @Override // java.lang.Runnable
                public final void run() {
                    this.f52807b.m50916a();
                }
            });
        } else {
            m50920b(webView);
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }
}
