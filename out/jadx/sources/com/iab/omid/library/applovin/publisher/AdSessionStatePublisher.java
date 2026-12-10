package com.iab.omid.library.applovin.publisher;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.applovin.adsession.AdEvents;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.C12625a;
import com.iab.omid.library.applovin.adsession.ErrorType;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.adsession.media.MediaEvents;
import com.iab.omid.library.applovin.internal.C12639g;
import com.iab.omid.library.applovin.internal.C12640h;
import com.iab.omid.library.applovin.utils.C12649a;
import com.iab.omid.library.applovin.utils.C12650b;
import com.iab.omid.library.applovin.utils.C12651c;
import com.iab.omid.library.applovin.utils.C12654f;
import com.iab.omid.library.applovin.weakreference.C12671b;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public abstract class AdSessionStatePublisher {

    /* JADX INFO: renamed from: a */
    private String f94597a;

    /* JADX INFO: renamed from: b */
    private C12671b f94598b;

    /* JADX INFO: renamed from: c */
    private AdEvents f94599c;

    /* JADX INFO: renamed from: d */
    private MediaEvents f94600d;

    /* JADX INFO: renamed from: e */
    private EnumC12646a f94601e;

    /* JADX INFO: renamed from: f */
    private long f94602f;

    /* JADX INFO: renamed from: com.iab.omid.library.applovin.publisher.AdSessionStatePublisher$a */
    /* JADX INFO: loaded from: classes8.dex */
    enum EnumC12646a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public AdSessionStatePublisher(String str) {
        m89309a();
        this.f94597a = str;
        this.f94598b = new C12671b(null);
    }

    /* JADX INFO: renamed from: a */
    public void m89309a() {
        this.f94602f = C12654f.m89368b();
        this.f94601e = EnumC12646a.AD_STATE_IDLE;
    }

    /* JADX INFO: renamed from: a */
    public void m89310a(float f3) {
        C12640h.m89278a().m89280a(getWebView(), this.f94597a, f3);
    }

    /* JADX INFO: renamed from: a */
    void m89311a(WebView webView) {
        this.f94598b = new C12671b(webView);
    }

    /* JADX INFO: renamed from: a */
    public void m89312a(AdEvents adEvents) {
        this.f94599c = adEvents;
    }

    /* JADX INFO: renamed from: a */
    public void m89313a(AdSessionConfiguration adSessionConfiguration) {
        C12640h.m89278a().m89284a(getWebView(), this.f94597a, adSessionConfiguration.toJsonObject());
    }

    /* JADX INFO: renamed from: a */
    public void m89314a(ErrorType errorType, String str) {
        C12640h.m89278a().m89281a(getWebView(), this.f94597a, errorType, str);
    }

    /* JADX INFO: renamed from: a */
    public void mo89315a(C12625a c12625a, AdSessionContext adSessionContext) {
        m89316a(c12625a, adSessionContext, null);
    }

    /* JADX INFO: renamed from: a */
    protected void m89316a(C12625a c12625a, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String adSessionId = c12625a.getAdSessionId();
        JSONObject jSONObject2 = new JSONObject();
        C12651c.m89349a(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        C12651c.m89349a(jSONObject2, "adSessionType", adSessionContext.getAdSessionContextType());
        C12651c.m89349a(jSONObject2, "deviceInfo", C12650b.m89340d());
        C12651c.m89349a(jSONObject2, "deviceCategory", C12649a.m89335a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        C12651c.m89349a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        C12651c.m89349a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, adSessionContext.getPartner().getName());
        C12651c.m89349a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, adSessionContext.getPartner().getVersion());
        C12651c.m89349a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        C12651c.m89349a(jSONObject4, "libraryVersion", "1.4.12-Applovin");
        C12651c.m89349a(jSONObject4, "appId", C12639g.m89275b().m89276a().getApplicationContext().getPackageName());
        C12651c.m89349a(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        if (adSessionContext.getContentUrl() != null) {
            C12651c.m89349a(jSONObject2, "contentUrl", adSessionContext.getContentUrl());
        }
        if (adSessionContext.getCustomReferenceData() != null) {
            C12651c.m89349a(jSONObject2, "customReferenceData", adSessionContext.getCustomReferenceData());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VerificationScriptResource verificationScriptResource : adSessionContext.getVerificationScriptResources()) {
            C12651c.m89349a(jSONObject5, verificationScriptResource.getVendorKey(), verificationScriptResource.getVerificationParameters());
        }
        C12640h.m89278a().m89285a(getWebView(), adSessionId, jSONObject2, jSONObject5, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m89317a(MediaEvents mediaEvents) {
        this.f94600d = mediaEvents;
    }

    /* JADX INFO: renamed from: a */
    public void m89318a(String str) {
        m89320a(str, (JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public void m89319a(String str, long j3) {
        if (j3 >= this.f94602f) {
            EnumC12646a enumC12646a = this.f94601e;
            EnumC12646a enumC12646a2 = EnumC12646a.AD_STATE_NOTVISIBLE;
            if (enumC12646a != enumC12646a2) {
                this.f94601e = enumC12646a2;
                C12640h.m89278a().m89282a(getWebView(), this.f94597a, str);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89320a(String str, @Nullable JSONObject jSONObject) {
        C12640h.m89278a().m89283a(getWebView(), this.f94597a, str, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m89321a(@NonNull Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C12651c.m89349a(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        C12640h.m89278a().m89288a(getWebView(), jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m89322a(@Nullable JSONObject jSONObject) {
        C12640h.m89278a().m89292b(getWebView(), this.f94597a, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m89323a(boolean z2) {
        if (m89328e()) {
            C12640h.m89278a().m89291b(getWebView(), this.f94597a, z2 ? "foregrounded" : "backgrounded");
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo89324b() {
        this.f94598b.clear();
    }

    /* JADX INFO: renamed from: b */
    public void m89325b(String str, long j3) {
        if (j3 >= this.f94602f) {
            this.f94601e = EnumC12646a.AD_STATE_VISIBLE;
            C12640h.m89278a().m89282a(getWebView(), this.f94597a, str);
        }
    }

    /* JADX INFO: renamed from: c */
    public AdEvents m89326c() {
        return this.f94599c;
    }

    /* JADX INFO: renamed from: d */
    public MediaEvents m89327d() {
        return this.f94600d;
    }

    /* JADX INFO: renamed from: e */
    public boolean m89328e() {
        return this.f94598b.get() != null;
    }

    /* JADX INFO: renamed from: f */
    public void m89329f() {
        C12640h.m89278a().m89279a(getWebView(), this.f94597a);
    }

    /* JADX INFO: renamed from: g */
    public void m89330g() {
        C12640h.m89278a().m89290b(getWebView(), this.f94597a);
    }

    public WebView getWebView() {
        return this.f94598b.get();
    }

    /* JADX INFO: renamed from: h */
    public void m89331h() {
        m89322a((JSONObject) null);
    }

    /* JADX INFO: renamed from: i */
    public void mo89332i() {
    }
}
