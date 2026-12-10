package com.iab.omid.library.applovin.publisher;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.C12625a;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.internal.C12639g;
import com.iab.omid.library.applovin.internal.C12640h;
import com.iab.omid.library.applovin.utils.C12651c;
import com.iab.omid.library.applovin.utils.C12654f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.publisher.b */
/* JADX INFO: loaded from: classes8.dex */
public class C12648b extends AdSessionStatePublisher {

    /* JADX INFO: renamed from: g */
    private WebView f94607g;

    /* JADX INFO: renamed from: h */
    private Long f94608h;

    /* JADX INFO: renamed from: i */
    private final Map<String, VerificationScriptResource> f94609i;

    /* JADX INFO: renamed from: j */
    private final String f94610j;

    /* JADX INFO: renamed from: com.iab.omid.library.applovin.publisher.b$a */
    /* JADX INFO: loaded from: classes7.dex */
    class a extends WebViewClient {
        a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + "for WebView: " + webView);
            if (C12648b.this.getWebView() == webView) {
                Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
                C12648b.this.m89311a((WebView) null);
            }
            webView.destroy();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.applovin.publisher.b$b */
    /* JADX INFO: loaded from: classes10.dex */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        private final WebView f94612a;

        b() {
            this.f94612a = C12648b.this.f94607g;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f94612a.destroy();
        }
    }

    public C12648b(String str, Map<String, VerificationScriptResource> map, String str2) {
        super(str);
        this.f94608h = null;
        this.f94609i = map;
        this.f94610j = str2;
    }

    @Override // com.iab.omid.library.applovin.publisher.AdSessionStatePublisher
    /* JADX INFO: renamed from: a */
    public void mo89315a(C12625a c12625a, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            C12651c.m89349a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        m89316a(c12625a, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.applovin.publisher.AdSessionStatePublisher
    /* JADX INFO: renamed from: b */
    public void mo89324b() {
        super.mo89324b();
        new Handler().postDelayed(new b(), Math.max(4000 - (this.f94608h == null ? 4000L : TimeUnit.MILLISECONDS.convert(C12654f.m89368b() - this.f94608h.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f94607g = null;
    }

    @Override // com.iab.omid.library.applovin.publisher.AdSessionStatePublisher
    /* JADX INFO: renamed from: i */
    public void mo89332i() {
        super.mo89332i();
        m89334j();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* JADX INFO: renamed from: j */
    void m89334j() {
        WebView webView = new WebView(C12639g.m89275b().m89276a());
        this.f94607g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f94607g.getSettings().setAllowContentAccess(false);
        this.f94607g.getSettings().setAllowFileAccess(false);
        this.f94607g.setWebViewClient(new a());
        m89311a(this.f94607g);
        C12640h.m89278a().m89294c(this.f94607g, this.f94610j);
        for (String str : this.f94609i.keySet()) {
            C12640h.m89278a().m89293c(this.f94607g, this.f94609i.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f94608h = Long.valueOf(C12654f.m89368b());
    }
}
