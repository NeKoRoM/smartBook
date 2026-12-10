package com.iab.omid.library.ironsrc.publisher;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.iab.omid.library.ironsrc.adsession.AdEvents;
import com.iab.omid.library.ironsrc.adsession.AdSessionConfiguration;
import com.iab.omid.library.ironsrc.adsession.AdSessionContext;
import com.iab.omid.library.ironsrc.adsession.C12761a;
import com.iab.omid.library.ironsrc.adsession.ErrorType;
import com.iab.omid.library.ironsrc.adsession.VerificationScriptResource;
import com.iab.omid.library.ironsrc.adsession.media.MediaEvents;
import com.iab.omid.library.ironsrc.internal.C12774f;
import com.iab.omid.library.ironsrc.internal.C12775g;
import com.iab.omid.library.ironsrc.utils.C12784a;
import com.iab.omid.library.ironsrc.utils.C12785b;
import com.iab.omid.library.ironsrc.utils.C12786c;
import com.iab.omid.library.ironsrc.utils.C12789f;
import com.iab.omid.library.ironsrc.weakreference.C12805b;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AdSessionStatePublisher {

    /* JADX INFO: renamed from: a */
    private C12805b f94963a;

    /* JADX INFO: renamed from: b */
    private AdEvents f94964b;

    /* JADX INFO: renamed from: c */
    private MediaEvents f94965c;

    /* JADX INFO: renamed from: d */
    private EnumC12781a f94966d;

    /* JADX INFO: renamed from: e */
    private long f94967e;

    /* JADX INFO: renamed from: com.iab.omid.library.ironsrc.publisher.AdSessionStatePublisher$a */
    /* JADX INFO: loaded from: classes4.dex */
    enum EnumC12781a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public AdSessionStatePublisher() {
        m89991a();
        this.f94963a = new C12805b(null);
    }

    /* JADX INFO: renamed from: a */
    public void m89991a() {
        this.f94967e = C12789f.m90049b();
        this.f94966d = EnumC12781a.AD_STATE_IDLE;
    }

    /* JADX INFO: renamed from: a */
    public void m89992a(float f3) {
        C12775g.m89959a().m89961a(getWebView(), f3);
    }

    /* JADX INFO: renamed from: a */
    void m89993a(WebView webView) {
        this.f94963a = new C12805b(webView);
    }

    /* JADX INFO: renamed from: a */
    public void m89994a(AdEvents adEvents) {
        this.f94964b = adEvents;
    }

    /* JADX INFO: renamed from: a */
    public void m89995a(AdSessionConfiguration adSessionConfiguration) {
        C12775g.m89959a().m89969a(getWebView(), adSessionConfiguration.toJsonObject());
    }

    /* JADX INFO: renamed from: a */
    public void m89996a(ErrorType errorType, String str) {
        C12775g.m89959a().m89962a(getWebView(), errorType, str);
    }

    /* JADX INFO: renamed from: a */
    public void mo89997a(C12761a c12761a, AdSessionContext adSessionContext) {
        m89998a(c12761a, adSessionContext, null);
    }

    /* JADX INFO: renamed from: a */
    protected void m89998a(C12761a c12761a, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String adSessionId = c12761a.getAdSessionId();
        JSONObject jSONObject2 = new JSONObject();
        C12786c.m90031a(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        C12786c.m90031a(jSONObject2, "adSessionType", adSessionContext.getAdSessionContextType());
        C12786c.m90031a(jSONObject2, "deviceInfo", C12785b.m90022d());
        C12786c.m90031a(jSONObject2, "deviceCategory", C12784a.m90017a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        C12786c.m90031a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        C12786c.m90031a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, adSessionContext.getPartner().getName());
        C12786c.m90031a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, adSessionContext.getPartner().getVersion());
        C12786c.m90031a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        C12786c.m90031a(jSONObject4, "libraryVersion", "1.4.2-Ironsrc");
        C12786c.m90031a(jSONObject4, "appId", C12774f.m89956b().m89957a().getApplicationContext().getPackageName());
        C12786c.m90031a(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        if (adSessionContext.getContentUrl() != null) {
            C12786c.m90031a(jSONObject2, "contentUrl", adSessionContext.getContentUrl());
        }
        if (adSessionContext.getCustomReferenceData() != null) {
            C12786c.m90031a(jSONObject2, "customReferenceData", adSessionContext.getCustomReferenceData());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VerificationScriptResource verificationScriptResource : adSessionContext.getVerificationScriptResources()) {
            C12786c.m90031a(jSONObject5, verificationScriptResource.getVendorKey(), verificationScriptResource.getVerificationParameters());
        }
        C12775g.m89959a().m89966a(getWebView(), adSessionId, jSONObject2, jSONObject5, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m89999a(MediaEvents mediaEvents) {
        this.f94965c = mediaEvents;
    }

    /* JADX INFO: renamed from: a */
    public void m90000a(String str) {
        C12775g.m89959a().m89965a(getWebView(), str, (JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public void m90001a(String str, long j3) {
        if (j3 >= this.f94967e) {
            EnumC12781a enumC12781a = this.f94966d;
            EnumC12781a enumC12781a2 = EnumC12781a.AD_STATE_NOTVISIBLE;
            if (enumC12781a != enumC12781a2) {
                this.f94966d = enumC12781a2;
                C12775g.m89959a().m89963a(getWebView(), str);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m90002a(String str, JSONObject jSONObject) {
        C12775g.m89959a().m89965a(getWebView(), str, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m90003a(@NonNull Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C12786c.m90031a(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        C12775g.m89959a().m89975c(getWebView(), jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m90004a(@NonNull JSONObject jSONObject) {
        C12775g.m89959a().m89973b(getWebView(), jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m90005a(boolean z2) {
        if (m90010e()) {
            C12775g.m89959a().m89972b(getWebView(), z2 ? "foregrounded" : "backgrounded");
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo90006b() {
        this.f94963a.clear();
    }

    /* JADX INFO: renamed from: b */
    public void m90007b(String str, long j3) {
        if (j3 >= this.f94967e) {
            this.f94966d = EnumC12781a.AD_STATE_VISIBLE;
            C12775g.m89959a().m89963a(getWebView(), str);
        }
    }

    /* JADX INFO: renamed from: c */
    public AdEvents m90008c() {
        return this.f94964b;
    }

    /* JADX INFO: renamed from: d */
    public MediaEvents m90009d() {
        return this.f94965c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m90010e() {
        return this.f94963a.get() != null;
    }

    /* JADX INFO: renamed from: f */
    public void m90011f() {
        C12775g.m89959a().m89960a(getWebView());
    }

    /* JADX INFO: renamed from: g */
    public void m90012g() {
        C12775g.m89959a().m89971b(getWebView());
    }

    public WebView getWebView() {
        return this.f94963a.get();
    }

    /* JADX INFO: renamed from: h */
    public void m90013h() {
        C12775g.m89959a().m89974c(getWebView());
    }

    /* JADX INFO: renamed from: i */
    public void mo90014i() {
    }
}
