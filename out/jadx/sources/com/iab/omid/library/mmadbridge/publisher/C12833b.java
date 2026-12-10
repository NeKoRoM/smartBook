package com.iab.omid.library.mmadbridge.publisher;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iab.omid.library.mmadbridge.adsession.AdSessionContext;
import com.iab.omid.library.mmadbridge.adsession.C12809a;
import com.iab.omid.library.mmadbridge.adsession.VerificationScriptResource;
import com.iab.omid.library.mmadbridge.internal.C12823g;
import com.iab.omid.library.mmadbridge.internal.C12824h;
import com.iab.omid.library.mmadbridge.utils.C12836c;
import com.iab.omid.library.mmadbridge.utils.C12839f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.publisher.b */
/* JADX INFO: loaded from: classes14.dex */
public class C12833b extends AdSessionStatePublisher {

    /* JADX INFO: renamed from: g */
    private WebView f95105g;

    /* JADX INFO: renamed from: h */
    private Long f95106h;

    /* JADX INFO: renamed from: i */
    private final Map<String, VerificationScriptResource> f95107i;

    /* JADX INFO: renamed from: j */
    private final String f95108j;

    /* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.publisher.b$a */
    /* JADX INFO: loaded from: classes12.dex */
    class a extends WebViewClient {
        a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + "for WebView: " + webView);
            if (C12833b.this.getWebView() == webView) {
                Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
                C12833b.this.m90238a((WebView) null);
            }
            webView.destroy();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.publisher.b$b */
    /* JADX INFO: loaded from: classes11.dex */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        private final WebView f95110a;

        b() {
            this.f95110a = C12833b.this.f95105g;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f95110a.destroy();
        }
    }

    public C12833b(String str, Map<String, VerificationScriptResource> map, String str2) {
        super(str);
        this.f95106h = null;
        this.f95107i = map;
        this.f95108j = str2;
    }

    @Override // com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher
    /* JADX INFO: renamed from: a */
    public void mo90242a(C12809a c12809a, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            C12836c.m90277a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        m90243a(c12809a, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher
    /* JADX INFO: renamed from: b */
    public void mo90251b() {
        super.mo90251b();
        new Handler().postDelayed(new b(), Math.max(4000 - (this.f95106h == null ? 4000L : TimeUnit.MILLISECONDS.convert(C12839f.m90297b() - this.f95106h.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f95105g = null;
    }

    @Override // com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher
    /* JADX INFO: renamed from: i */
    public void mo90260i() {
        super.mo90260i();
        m90262j();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* JADX INFO: renamed from: j */
    void m90262j() {
        WebView webView = new WebView(C12823g.m90195b().m90196a());
        this.f95105g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f95105g.getSettings().setAllowContentAccess(false);
        this.f95105g.getSettings().setAllowFileAccess(false);
        this.f95105g.setWebViewClient(new a());
        m90238a(this.f95105g);
        C12824h.m90198a().m90214c(this.f95105g, this.f95108j);
        for (String str : this.f95107i.keySet()) {
            C12824h.m90198a().m90215d(this.f95105g, this.f95107i.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f95106h = Long.valueOf(C12839f.m90297b());
    }
}
