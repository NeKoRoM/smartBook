package com.iab.omid.library.bytedance2.publisher;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.webkit.WebView;
import com.iab.omid.library.bytedance2.adsession.AdSessionContext;
import com.iab.omid.library.bytedance2.adsession.C12673a;
import com.iab.omid.library.bytedance2.adsession.VerificationScriptResource;
import com.iab.omid.library.bytedance2.internal.C12686f;
import com.iab.omid.library.bytedance2.internal.C12687g;
import com.iab.omid.library.bytedance2.utils.C12698c;
import com.iab.omid.library.bytedance2.utils.C12701f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.publisher.b */
/* JADX INFO: loaded from: classes8.dex */
public class C12695b extends AdSessionStatePublisher {

    /* JADX INFO: renamed from: f */
    private WebView f94734f;

    /* JADX INFO: renamed from: g */
    private Long f94735g = null;

    /* JADX INFO: renamed from: h */
    private final Map<String, VerificationScriptResource> f94736h;

    /* JADX INFO: renamed from: i */
    private final String f94737i;

    /* JADX INFO: renamed from: com.iab.omid.library.bytedance2.publisher.b$a */
    /* JADX INFO: loaded from: classes9.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        private final WebView f94738a;

        a() {
            this.f94738a = C12695b.this.f94734f;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f94738a.destroy();
        }
    }

    public C12695b(Map<String, VerificationScriptResource> map, String str) {
        this.f94736h = map;
        this.f94737i = str;
    }

    @Override // com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher
    /* JADX INFO: renamed from: a */
    public void mo89553a(C12673a c12673a, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            C12698c.m89587a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        m89554a(c12673a, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher
    /* JADX INFO: renamed from: b */
    public void mo89562b() {
        super.mo89562b();
        new Handler().postDelayed(new a(), Math.max(4000 - (this.f94735g == null ? 4000L : TimeUnit.MILLISECONDS.convert(C12701f.m89605b() - this.f94735g.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f94734f = null;
    }

    @Override // com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher
    /* JADX INFO: renamed from: i */
    public void mo89570i() {
        super.mo89570i();
        m89572j();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* JADX INFO: renamed from: j */
    void m89572j() {
        WebView webView = new WebView(C12686f.m89512b().m89513a());
        this.f94734f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f94734f.getSettings().setAllowContentAccess(false);
        this.f94734f.getSettings().setAllowFileAccess(false);
        m89549a(this.f94734f);
        C12687g.m89515a().m89532c(this.f94734f, this.f94737i);
        for (String str : this.f94736h.keySet()) {
            C12687g.m89515a().m89520a(this.f94734f, this.f94736h.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f94735g = Long.valueOf(C12701f.m89605b());
    }
}
