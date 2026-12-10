package com.applovin.impl;

import android.view.View;
import android.webkit.WebView;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import com.iab.omid.library.applovin.adsession.AdEvents;
import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.ErrorType;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.lg */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC4583lg {

    /* JADX INFO: renamed from: a */
    protected final AppLovinAdBase f56091a;

    /* JADX INFO: renamed from: b */
    protected final C5018j f56092b;

    /* JADX INFO: renamed from: c */
    protected final C5030n f56093c;

    /* JADX INFO: renamed from: d */
    protected final String f56094d;

    /* JADX INFO: renamed from: e */
    protected boolean f56095e;

    /* JADX INFO: renamed from: f */
    protected AdSession f56096f;

    /* JADX INFO: renamed from: g */
    protected AdEvents f56097g;

    public AbstractC4583lg(AppLovinAdBase appLovinAdBase) {
        this.f56091a = appLovinAdBase;
        this.f56092b = appLovinAdBase.getSdk();
        this.f56093c = appLovinAdBase.getSdk().m52003I();
        String str = "AdEventTracker:" + appLovinAdBase.getAdIdNumber();
        if (StringUtils.isValidString(appLovinAdBase.getDspName())) {
            str = str + io.appmetrica.analytics.coreutils.internal.StringUtils.PROCESS_POSTFIX_DELIMITER + appLovinAdBase.getDspName();
        }
        this.f56094d = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49543a(View view, List list) {
        this.f56096f.registerAdView(view);
        this.f56096f.removeAllFriendlyObstructions();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4758ng c4758ng = (C4758ng) it.next();
            if (c4758ng.m50270c() != null) {
                try {
                    this.f56096f.addFriendlyObstruction(c4758ng.m50270c(), c4758ng.m50269b(), c4758ng.m50268a());
                } catch (Throwable th) {
                    if (C5030n.m52216a()) {
                        this.f56093c.m52228a(this.f56094d, "Failed to add friendly obstruction (" + c4758ng + ")", th);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49545a(String str) {
        this.f56096f.error(ErrorType.VIDEO, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49546a(String str, Runnable runnable) {
        try {
            if (this.f56095e) {
                if (C5030n.m52216a()) {
                    this.f56093c.m52227a(this.f56094d, "Running operation: " + str);
                }
                runnable.run();
            }
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f56093c.m52228a(this.f56094d, "Failed to run operation: " + str, th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m49547b() {
        this.f56095e = false;
        this.f56096f.finish();
        this.f56096f = null;
        this.f56097g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m49548b(WebView webView) {
        AdSessionContext adSessionContextMo49558a;
        if (!this.f56091a.isOpenMeasurementEnabled()) {
            if (C5030n.m52216a()) {
                this.f56093c.m52231d(this.f56094d, "Skip starting session - Open Measurement disabled");
                return;
            }
            return;
        }
        if (this.f56096f != null) {
            if (C5030n.m52216a()) {
                this.f56093c.m52234k(this.f56094d, "Attempting to start session again for ad: " + this.f56091a);
                return;
            }
            return;
        }
        if (C5030n.m52216a()) {
            this.f56093c.m52227a(this.f56094d, "Starting session");
        }
        AdSessionConfiguration adSessionConfigurationMo49557a = mo49557a();
        if (adSessionConfigurationMo49557a == null || (adSessionContextMo49558a = mo49558a(webView)) == null) {
            return;
        }
        try {
            AdSession adSessionCreateAdSession = AdSession.createAdSession(adSessionConfigurationMo49557a, adSessionContextMo49558a);
            this.f56096f = adSessionCreateAdSession;
            try {
                this.f56097g = AdEvents.createAdEvents(adSessionCreateAdSession);
                mo49560a(this.f56096f);
                this.f56096f.start();
                this.f56095e = true;
                if (C5030n.m52216a()) {
                    this.f56093c.m52227a(this.f56094d, "Session started");
                }
            } catch (Throwable th) {
                if (C5030n.m52216a()) {
                    this.f56093c.m52228a(this.f56094d, "Failed to create ad events", th);
                }
            }
        } catch (Throwable th2) {
            if (C5030n.m52216a()) {
                this.f56093c.m52228a(this.f56094d, "Failed to create session", th2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m49550c() {
        this.f56097g.impressionOccurred();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void m49552d() {
        this.f56097g.loaded();
    }

    /* JADX INFO: renamed from: a */
    protected abstract AdSessionConfiguration mo49557a();

    /* JADX INFO: renamed from: a */
    protected abstract AdSessionContext mo49558a(WebView webView);

    /* JADX INFO: renamed from: a */
    public void m49559a(View view) {
        m49561b(view, Collections.emptyList());
    }

    /* JADX INFO: renamed from: a */
    protected void mo49560a(AdSession adSession) {
    }

    /* JADX INFO: renamed from: b */
    public void m49561b(final View view, final List list) {
        m49563b("update main view: " + view, new Runnable() { // from class: com.applovin.impl.sz
            @Override // java.lang.Runnable
            public final void run() {
                this.f59136b.m49543a(view, list);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public void m49562b(final String str) {
        m49563b("track error", new Runnable() { // from class: com.applovin.impl.pz
            @Override // java.lang.Runnable
            public final void run() {
                this.f57456b.m49545a(str);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    protected void m49563b(final String str, final Runnable runnable) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.nz
            @Override // java.lang.Runnable
            public final void run() {
                this.f57041b.m49546a(str, runnable);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public void m49564c(final WebView webView) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.tz
            @Override // java.lang.Runnable
            public final void run() {
                this.f59313b.m49548b(webView);
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public void m49565e() {
        m49564c((WebView) null);
    }

    /* JADX INFO: renamed from: f */
    public void m49566f() {
        m49563b("stop session", new Runnable() { // from class: com.applovin.impl.qz
            @Override // java.lang.Runnable
            public final void run() {
                this.f57626b.m49547b();
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public void m49567g() {
        m49563b("track impression event", new Runnable() { // from class: com.applovin.impl.rz
            @Override // java.lang.Runnable
            public final void run() {
                this.f57899b.m49550c();
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public void mo49568h() {
        m49563b("track loaded", new Runnable() { // from class: com.applovin.impl.oz
            @Override // java.lang.Runnable
            public final void run() {
                this.f57321b.m49552d();
            }
        });
    }
}
