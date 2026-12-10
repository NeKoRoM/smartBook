package com.iab.omid.library.ironsrc.publisher;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.webkit.WebView;
import com.iab.omid.library.ironsrc.adsession.AdSessionContext;
import com.iab.omid.library.ironsrc.adsession.C12761a;
import com.iab.omid.library.ironsrc.adsession.VerificationScriptResource;
import com.iab.omid.library.ironsrc.internal.C12774f;
import com.iab.omid.library.ironsrc.internal.C12775g;
import com.iab.omid.library.ironsrc.utils.C12786c;
import com.iab.omid.library.ironsrc.utils.C12789f;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.publisher.b */
/* JADX INFO: loaded from: classes8.dex */
public class C12783b extends AdSessionStatePublisher {

    /* JADX INFO: renamed from: f */
    private WebView f94972f;

    /* JADX INFO: renamed from: g */
    private Long f94973g = null;

    /* JADX INFO: renamed from: h */
    private final Map<String, VerificationScriptResource> f94974h;

    /* JADX INFO: renamed from: i */
    private final String f94975i;

    /* JADX INFO: renamed from: com.iab.omid.library.ironsrc.publisher.b$a */
    /* JADX INFO: loaded from: classes7.dex */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        private final WebView f94976a;

        a() {
            this.f94976a = C12783b.this.f94972f;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f94976a.destroy();
        }
    }

    public C12783b(Map<String, VerificationScriptResource> map, String str) {
        this.f94974h = map;
        this.f94975i = str;
    }

    @Override // com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher
    /* JADX INFO: renamed from: a */
    public void mo89997a(C12761a c12761a, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            C12786c.m90031a(jSONObject, str, injectedResourcesMap.get(str).toJsonObject());
        }
        m89998a(c12761a, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher
    /* JADX INFO: renamed from: b */
    public void mo90006b() {
        super.mo90006b();
        new Handler().postDelayed(new a(), Math.max(4000 - (this.f94973g == null ? 4000L : TimeUnit.MILLISECONDS.convert(C12789f.m90049b() - this.f94973g.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f94972f = null;
    }

    @Override // com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher
    /* JADX INFO: renamed from: i */
    public void mo90014i() {
        super.mo90014i();
        m90016j();
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    /* JADX INFO: renamed from: j */
    void m90016j() {
        WebView webView = new WebView(C12774f.m89956b().m89957a());
        this.f94972f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f94972f.getSettings().setAllowContentAccess(false);
        m89993a(this.f94972f);
        C12775g.m89959a().m89976c(this.f94972f, this.f94975i);
        for (String str : this.f94974h.keySet()) {
            C12775g.m89959a().m89964a(this.f94972f, this.f94974h.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f94973g = Long.valueOf(C12789f.m90049b());
    }
}
