package com.iab.omid.library.unity3d.publisher;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iab.omid.library.unity3d.adsession.AdSessionContext;
import com.iab.omid.library.unity3d.adsession.C12858a;
import com.iab.omid.library.unity3d.adsession.VerificationScriptResource;
import com.iab.omid.library.unity3d.internal.C12871f;
import com.iab.omid.library.unity3d.internal.C12872g;
import com.iab.omid.library.unity3d.utils.C12883c;
import com.iab.omid.library.unity3d.utils.C12886f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.publisher.b */
/* JADX INFO: loaded from: classes8.dex */
public class C12880b extends AdSessionStatePublisher {

    /* JADX INFO: renamed from: g */
    private WebView f95234g;

    /* JADX INFO: renamed from: h */
    private Long f95235h;

    /* JADX INFO: renamed from: i */
    private final Map<String, VerificationScriptResource> f95236i;

    /* JADX INFO: renamed from: j */
    private final String f95237j;

    /* JADX INFO: renamed from: com.iab.omid.library.unity3d.publisher.b$a */
    /* JADX INFO: loaded from: classes10.dex */
    class a extends WebViewClient {
        a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + "for WebView: " + webView);
            if (C12880b.this.getWebView() == webView) {
                Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
                C12880b.this.m90480a((WebView) null);
            }
            webView.destroy();
            return true;
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.unity3d.publisher.b$b */
    /* JADX INFO: loaded from: classes5.dex */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        private final WebView f95239a;

        b() {
            this.f95239a = C12880b.this.f95234g;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f95239a.destroy();
        }
    }

    public C12880b(String str, Map<String, VerificationScriptResource> map, String str2) {
        super(str);
        this.f95235h = null;
        this.f95236i = map;
        this.f95237j = str2;
    }

    @Override // com.iab.omid.library.unity3d.publisher.AdSessionStatePublisher
    /* JADX INFO: renamed from: a */
    public void mo90484a(C12858a c12858a, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            C12883c.m90518a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        m90485a(c12858a, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.unity3d.publisher.AdSessionStatePublisher
    /* JADX INFO: renamed from: b */
    public void mo90493b() {
        super.mo90493b();
        new Handler().postDelayed(new b(), Math.max(4000 - (this.f95235h == null ? 4000L : TimeUnit.MILLISECONDS.convert(C12886f.m90536b() - this.f95235h.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f95234g = null;
    }

    @Override // com.iab.omid.library.unity3d.publisher.AdSessionStatePublisher
    /* JADX INFO: renamed from: i */
    public void mo90501i() {
        super.mo90501i();
        m90503j();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* JADX INFO: renamed from: j */
    void m90503j() {
        WebView webView = new WebView(C12871f.m90444b().m90445a());
        this.f95234g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f95234g.getSettings().setAllowContentAccess(false);
        this.f95234g.getSettings().setAllowFileAccess(false);
        this.f95234g.setWebViewClient(new a());
        m90480a(this.f95234g);
        C12872g.m90447a().m90463c(this.f95234g, this.f95237j);
        for (String str : this.f95236i.keySet()) {
            C12872g.m90447a().m90462c(this.f95234g, this.f95236i.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f95235h = Long.valueOf(C12886f.m90536b());
    }
}
