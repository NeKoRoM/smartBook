package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class zf2 extends AbstractC21456d8 {

    /* JADX INFO: renamed from: f */
    private WebView f161902f;

    /* JADX INFO: renamed from: g */
    private Long f161903g = null;

    /* JADX INFO: renamed from: h */
    private final Map<String, n32> f161904h;

    /* JADX INFO: renamed from: i */
    private final String f161905i;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zf2$a */
    /* JADX INFO: loaded from: classes13.dex */
    final class RunnableC22891a implements Runnable {

        /* JADX INFO: renamed from: b */
        private final WebView f161906b;

        RunnableC22891a(zf2 zf2Var) {
            this.f161906b = zf2Var.f161902f;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f161906b.destroy();
        }
    }

    public zf2(String str, Map map) {
        this.f161904h = map;
        this.f161905i = str;
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21456d8
    /* JADX INFO: renamed from: a */
    public final void mo135250a() {
        WebView webView = new WebView(mg2.m138888a().m138890b());
        this.f161902f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        m135252a(this.f161902f);
        WebView webView2 = this.f161902f;
        String str = this.f161905i;
        if (webView2 != null && !TextUtils.isEmpty(str)) {
            webView2.loadUrl("javascript: " + str);
        }
        for (String str2 : this.f161904h.keySet()) {
            String externalForm = this.f161904h.get(str2).m139020a().toExternalForm();
            WebView webView3 = this.f161902f;
            if (externalForm != null && !TextUtils.isEmpty(str2)) {
                String strReplace = "(function() {this.omidVerificationProperties = this.omidVerificationProperties || {};this.omidVerificationProperties.injectionId = '%INJECTION_ID%';var script=document.createElement('script');script.setAttribute(\"type\",\"text/javascript\");script.setAttribute(\"src\",\"%SCRIPT_SRC%\");document.body.appendChild(script);})();".replace("%SCRIPT_SRC%", externalForm).replace("%INJECTION_ID%", str2);
                if (webView3 != null && !TextUtils.isEmpty(strReplace)) {
                    webView3.loadUrl("javascript: " + strReplace);
                }
            }
        }
        this.f161903g = Long.valueOf(System.nanoTime());
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21456d8
    /* JADX INFO: renamed from: a */
    public final void mo135255a(qf2 qf2Var, C21252a8 c21252a8) {
        JSONObject jSONObject = new JSONObject();
        Map<String, n32> mapM133858d = c21252a8.m133858d();
        for (String str : mapM133858d.keySet()) {
            dg2.m135463a(jSONObject, str, mapM133858d.get(str));
        }
        m135256a(qf2Var, c21252a8, jSONObject);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21456d8
    /* JADX INFO: renamed from: b */
    public final void mo135263b() {
        super.mo135263b();
        new Handler().postDelayed(new RunnableC22891a(this), Math.max(4000 - (this.f161903g == null ? 4000L : TimeUnit.MILLISECONDS.convert(System.nanoTime() - this.f161903g.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f161902f = null;
    }
}
