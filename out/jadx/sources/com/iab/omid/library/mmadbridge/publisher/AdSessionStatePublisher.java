package com.iab.omid.library.mmadbridge.publisher;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.mmadbridge.adsession.AdEvents;
import com.iab.omid.library.mmadbridge.adsession.AdSessionConfiguration;
import com.iab.omid.library.mmadbridge.adsession.AdSessionContext;
import com.iab.omid.library.mmadbridge.adsession.C12809a;
import com.iab.omid.library.mmadbridge.adsession.ErrorType;
import com.iab.omid.library.mmadbridge.adsession.VerificationScriptResource;
import com.iab.omid.library.mmadbridge.adsession.media.MediaEvents;
import com.iab.omid.library.mmadbridge.internal.C12823g;
import com.iab.omid.library.mmadbridge.internal.C12824h;
import com.iab.omid.library.mmadbridge.utils.C12834a;
import com.iab.omid.library.mmadbridge.utils.C12835b;
import com.iab.omid.library.mmadbridge.utils.C12836c;
import com.iab.omid.library.mmadbridge.utils.C12839f;
import com.iab.omid.library.mmadbridge.weakreference.C12856b;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AdSessionStatePublisher {

    /* JADX INFO: renamed from: a */
    private String f95095a;

    /* JADX INFO: renamed from: b */
    private C12856b f95096b;

    /* JADX INFO: renamed from: c */
    private AdEvents f95097c;

    /* JADX INFO: renamed from: d */
    private MediaEvents f95098d;

    /* JADX INFO: renamed from: e */
    private EnumC12831a f95099e;

    /* JADX INFO: renamed from: f */
    private long f95100f;

    /* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.publisher.AdSessionStatePublisher$a */
    /* JADX INFO: loaded from: classes3.dex */
    enum EnumC12831a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public AdSessionStatePublisher(String str) {
        m90236a();
        this.f95095a = str;
        this.f95096b = new C12856b(null);
    }

    /* JADX INFO: renamed from: a */
    public void m90236a() {
        this.f95100f = C12839f.m90297b();
        this.f95099e = EnumC12831a.AD_STATE_IDLE;
    }

    /* JADX INFO: renamed from: a */
    public void m90237a(float f3) {
        C12824h.m90198a().m90200a(getWebView(), this.f95095a, f3);
    }

    /* JADX INFO: renamed from: a */
    void m90238a(WebView webView) {
        this.f95096b = new C12856b(webView);
    }

    /* JADX INFO: renamed from: a */
    public void m90239a(AdEvents adEvents) {
        this.f95097c = adEvents;
    }

    /* JADX INFO: renamed from: a */
    public void m90240a(AdSessionConfiguration adSessionConfiguration) {
        C12824h.m90198a().m90204a(getWebView(), this.f95095a, adSessionConfiguration.toJsonObject());
    }

    /* JADX INFO: renamed from: a */
    public void m90241a(ErrorType errorType, String str) {
        C12824h.m90198a().m90201a(getWebView(), this.f95095a, errorType, str);
    }

    /* JADX INFO: renamed from: a */
    public void mo90242a(C12809a c12809a, AdSessionContext adSessionContext) {
        m90243a(c12809a, adSessionContext, null);
    }

    /* JADX INFO: renamed from: a */
    protected void m90243a(C12809a c12809a, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String adSessionId = c12809a.getAdSessionId();
        JSONObject jSONObject2 = new JSONObject();
        C12836c.m90277a(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        C12836c.m90277a(jSONObject2, "adSessionType", adSessionContext.getAdSessionContextType());
        C12836c.m90277a(jSONObject2, "deviceInfo", C12835b.m90268d());
        C12836c.m90277a(jSONObject2, "deviceCategory", C12834a.m90263a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        C12836c.m90277a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        C12836c.m90277a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, adSessionContext.getPartner().getName());
        C12836c.m90277a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, adSessionContext.getPartner().getVersion());
        C12836c.m90277a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        C12836c.m90277a(jSONObject4, "libraryVersion", "1.4.13-Mmadbridge");
        C12836c.m90277a(jSONObject4, "appId", C12823g.m90195b().m90196a().getApplicationContext().getPackageName());
        C12836c.m90277a(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        if (adSessionContext.getContentUrl() != null) {
            C12836c.m90277a(jSONObject2, "contentUrl", adSessionContext.getContentUrl());
        }
        if (adSessionContext.getCustomReferenceData() != null) {
            C12836c.m90277a(jSONObject2, "customReferenceData", adSessionContext.getCustomReferenceData());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VerificationScriptResource verificationScriptResource : adSessionContext.getVerificationScriptResources()) {
            C12836c.m90277a(jSONObject5, verificationScriptResource.getVendorKey(), verificationScriptResource.getVerificationParameters());
        }
        C12824h.m90198a().m90205a(getWebView(), adSessionId, jSONObject2, jSONObject5, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m90244a(MediaEvents mediaEvents) {
        this.f95098d = mediaEvents;
    }

    /* JADX INFO: renamed from: a */
    public void m90245a(String str) {
        m90247a(str, (JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public void m90246a(String str, long j3) {
        if (j3 >= this.f95100f) {
            EnumC12831a enumC12831a = this.f95099e;
            EnumC12831a enumC12831a2 = EnumC12831a.AD_STATE_NOTVISIBLE;
            if (enumC12831a != enumC12831a2) {
                this.f95099e = enumC12831a2;
                C12824h.m90198a().m90211b(getWebView(), this.f95095a, str);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m90247a(String str, @Nullable JSONObject jSONObject) {
        C12824h.m90198a().m90203a(getWebView(), this.f95095a, str, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m90248a(@NonNull Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C12836c.m90277a(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        C12824h.m90198a().m90208a(getWebView(), jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m90249a(@Nullable JSONObject jSONObject) {
        C12824h.m90198a().m90212b(getWebView(), this.f95095a, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m90250a(boolean z2) {
        if (m90256e()) {
            C12824h.m90198a().m90213c(getWebView(), this.f95095a, z2 ? "foregrounded" : "backgrounded");
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo90251b() {
        this.f95096b.clear();
    }

    /* JADX INFO: renamed from: b */
    public void m90252b(String str, long j3) {
        if (j3 >= this.f95100f) {
            this.f95099e = EnumC12831a.AD_STATE_VISIBLE;
            C12824h.m90198a().m90211b(getWebView(), this.f95095a, str);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m90253b(boolean z2) {
        if (m90256e()) {
            C12824h.m90198a().m90202a(getWebView(), this.f95095a, z2 ? "locked" : "unlocked");
        }
    }

    /* JADX INFO: renamed from: c */
    public AdEvents m90254c() {
        return this.f95097c;
    }

    /* JADX INFO: renamed from: d */
    public MediaEvents m90255d() {
        return this.f95098d;
    }

    /* JADX INFO: renamed from: e */
    public boolean m90256e() {
        return this.f95096b.get() != null;
    }

    /* JADX INFO: renamed from: f */
    public void m90257f() {
        C12824h.m90198a().m90199a(getWebView(), this.f95095a);
    }

    /* JADX INFO: renamed from: g */
    public void m90258g() {
        C12824h.m90198a().m90210b(getWebView(), this.f95095a);
    }

    public WebView getWebView() {
        return this.f95096b.get();
    }

    /* JADX INFO: renamed from: h */
    public void m90259h() {
        m90249a((JSONObject) null);
    }

    /* JADX INFO: renamed from: i */
    public void mo90260i() {
    }
}
