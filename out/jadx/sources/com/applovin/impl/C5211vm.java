package com.applovin.impl;

import android.net.Uri;
import android.webkit.WebView;
import com.applovin.impl.adview.C4139b;
import com.applovin.impl.adview.C4141c;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.C4961a;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.vm */
/* JADX INFO: loaded from: classes13.dex */
public class C5211vm extends AbstractRunnableC5321yl implements C5314ye.a {

    /* JADX INFO: renamed from: h */
    private final C4961a f59854h;

    /* JADX INFO: renamed from: i */
    private AppLovinAdLoadListener f59855i;

    /* JADX INFO: renamed from: j */
    private C4139b f59856j;

    /* JADX INFO: renamed from: com.applovin.impl.vm$b */
    /* JADX INFO: loaded from: classes2.dex */
    private class b extends C4141c {
        private b(C5018j c5018j) {
            super(null, c5018j);
        }

        /* JADX INFO: renamed from: a */
        private boolean m53218a(String str, C5097sj c5097sj) {
            Iterator it = C5211vm.this.f60696a.m52049c(c5097sj).iterator();
            while (it.hasNext()) {
                if (((String) it.next()).equalsIgnoreCase(str)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.applovin.impl.adview.C4141c
        /* JADX INFO: renamed from: a */
        protected boolean mo45989a(WebView webView, String str) {
            C5030n c5030n = C5211vm.this.f60698c;
            if (C5030n.m52216a()) {
                C5211vm c5211vm = C5211vm.this;
                c5211vm.f60698c.m52231d(c5211vm.f60697b, "Processing click on ad URL \"" + str + "\"");
            }
            if (str == null || !(webView instanceof C4139b)) {
                return true;
            }
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            String host = uri.getHost();
            if (!m53218a(scheme, C5097sj.f58816N1)) {
                return true;
            }
            if (m53218a(host, C5097sj.f58823O1)) {
                C5030n c5030n2 = C5211vm.this.f60698c;
                if (C5030n.m52216a()) {
                    C5211vm c5211vm2 = C5211vm.this;
                    c5211vm2.f60698c.m52227a(c5211vm2.f60697b, "Ad load succeeded");
                }
                if (C5211vm.this.f59855i == null) {
                    return true;
                }
                C5211vm.this.f59855i.adReceived(C5211vm.this.f59854h);
                C5211vm.this.f59855i = null;
                return true;
            }
            if (!m53218a(host, C5097sj.f58830P1)) {
                C5030n c5030n3 = C5211vm.this.f60698c;
                if (!C5030n.m52216a()) {
                    return true;
                }
                C5211vm c5211vm3 = C5211vm.this;
                c5211vm3.f60698c.m52230b(c5211vm3.f60697b, "Unrecognized webview event");
                return true;
            }
            C5030n c5030n4 = C5211vm.this.f60698c;
            if (C5030n.m52216a()) {
                C5211vm c5211vm4 = C5211vm.this;
                c5211vm4.f60698c.m52227a(c5211vm4.f60697b, "Ad load failed");
            }
            if (C5211vm.this.f59855i == null) {
                return true;
            }
            C5211vm.this.f59855i.failedToReceiveAd(204);
            C5211vm.this.f59855i = null;
            return true;
        }
    }

    public C5211vm(JSONObject jSONObject, JSONObject jSONObject2, AppLovinAdLoadListener appLovinAdLoadListener, C5018j c5018j) {
        super("TaskProcessJavaScriptTagAd", c5018j);
        this.f59854h = new C4961a(jSONObject, jSONObject2, c5018j);
        this.f59855i = appLovinAdLoadListener;
        c5018j.m52014R().m54153a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public /* synthetic */ void m53216e() {
        try {
            C4139b c4139b = new C4139b(this.f60696a, m54183a());
            this.f59856j = c4139b;
            c4139b.m45976a(new b(this.f60696a));
            this.f59856j.loadDataWithBaseURL(this.f59854h.m51764h(), this.f59854h.m51620l1(), "text/html", null, "");
        } catch (Throwable th) {
            this.f60696a.m52014R().m54154b(this);
            if (C5030n.m52216a()) {
                this.f60698c.m52228a(this.f60697b, "Failed to initialize WebView", th);
            }
            AppLovinAdLoadListener appLovinAdLoadListener = this.f59855i;
            if (appLovinAdLoadListener != null) {
                appLovinAdLoadListener.failedToReceiveAd(-1);
                this.f59855i = null;
            }
        }
    }

    @Override // com.applovin.impl.C5314ye.a
    /* JADX INFO: renamed from: a */
    public void mo46677a(AbstractC4360fe abstractC4360fe) {
        if (abstractC4360fe.m47982R().equalsIgnoreCase(this.f59854h.m51704I())) {
            this.f60696a.m52014R().m54154b(this);
            AppLovinAdLoadListener appLovinAdLoadListener = this.f59855i;
            if (appLovinAdLoadListener != null) {
                appLovinAdLoadListener.adReceived(this.f59854h);
                this.f59855i = null;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Rendering AppLovin ad #" + this.f59854h.getAdIdNumber());
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.t70
            @Override // java.lang.Runnable
            public final void run() {
                this.f59183b.m53216e();
            }
        });
    }
}
