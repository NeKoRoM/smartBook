package com.iab.omid.library.corpmailru.publisher;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.webkit.WebView;
import com.iab.omid.library.corpmailru.adsession.AdSessionContext;
import com.iab.omid.library.corpmailru.adsession.C12724a;
import com.iab.omid.library.corpmailru.adsession.VerificationScriptResource;
import com.iab.omid.library.corpmailru.p204b.C12729d;
import com.iab.omid.library.corpmailru.p204b.C12730e;
import com.iab.omid.library.corpmailru.p206d.C12738b;
import com.iab.omid.library.corpmailru.p206d.C12740d;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.publisher.b */
/* JADX INFO: loaded from: classes.dex */
public class C12747b extends AdSessionStatePublisher {

    /* JADX INFO: renamed from: a */
    private WebView f94858a;

    /* JADX INFO: renamed from: b */
    private Long f94859b = null;

    /* JADX INFO: renamed from: c */
    private final Map<String, VerificationScriptResource> f94860c;

    /* JADX INFO: renamed from: d */
    private final String f94861d;

    public C12747b(Map<String, VerificationScriptResource> map, String str) {
        this.f94860c = map;
        this.f94861d = str;
    }

    @Override // com.iab.omid.library.corpmailru.publisher.AdSessionStatePublisher
    /* JADX INFO: renamed from: a */
    public void mo89811a() {
        super.mo89811a();
        m89835j();
    }

    @Override // com.iab.omid.library.corpmailru.publisher.AdSessionStatePublisher
    /* JADX INFO: renamed from: a */
    public void mo89817a(C12724a c12724a, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            C12738b.m89780a(jSONObject, str, injectedResourcesMap.get(str));
        }
        m89818a(c12724a, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.corpmailru.publisher.AdSessionStatePublisher
    /* JADX INFO: renamed from: b */
    public void mo89825b() {
        super.mo89825b();
        new Handler().postDelayed(new Runnable() { // from class: com.iab.omid.library.corpmailru.publisher.b.1

            /* JADX INFO: renamed from: b */
            private final WebView f94863b;

            {
                this.f94863b = C12747b.this.f94858a;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f94863b.destroy();
            }
        }, Math.max(4000 - (this.f94859b == null ? 4000L : TimeUnit.MILLISECONDS.convert(C12740d.m89792a() - this.f94859b.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f94858a = null;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* JADX INFO: renamed from: j */
    public void m89835j() {
        WebView webView = new WebView(C12729d.m89730a().m89732b());
        this.f94858a = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        m89813a(this.f94858a);
        C12730e.m89733a().m89744a(this.f94858a, this.f94861d);
        for (String str : this.f94860c.keySet()) {
            C12730e.m89733a().m89737a(this.f94858a, this.f94860c.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f94859b = Long.valueOf(C12740d.m89792a());
    }
}
