package com.iab.omid.library.unity3d.publisher;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.unity3d.adsession.AdEvents;
import com.iab.omid.library.unity3d.adsession.AdSessionConfiguration;
import com.iab.omid.library.unity3d.adsession.AdSessionContext;
import com.iab.omid.library.unity3d.adsession.C12858a;
import com.iab.omid.library.unity3d.adsession.ErrorType;
import com.iab.omid.library.unity3d.adsession.VerificationScriptResource;
import com.iab.omid.library.unity3d.adsession.media.MediaEvents;
import com.iab.omid.library.unity3d.internal.C12871f;
import com.iab.omid.library.unity3d.internal.C12872g;
import com.iab.omid.library.unity3d.utils.C12881a;
import com.iab.omid.library.unity3d.utils.C12882b;
import com.iab.omid.library.unity3d.utils.C12883c;
import com.iab.omid.library.unity3d.utils.C12886f;
import com.iab.omid.library.unity3d.weakreference.C12902b;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public abstract class AdSessionStatePublisher {

    /* JADX INFO: renamed from: a */
    private String f95224a;

    /* JADX INFO: renamed from: b */
    private C12902b f95225b;

    /* JADX INFO: renamed from: c */
    private AdEvents f95226c;

    /* JADX INFO: renamed from: d */
    private MediaEvents f95227d;

    /* JADX INFO: renamed from: e */
    private EnumC12878a f95228e;

    /* JADX INFO: renamed from: f */
    private long f95229f;

    /* JADX INFO: renamed from: com.iab.omid.library.unity3d.publisher.AdSessionStatePublisher$a */
    /* JADX INFO: loaded from: classes5.dex */
    enum EnumC12878a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public AdSessionStatePublisher(String str) {
        m90478a();
        this.f95224a = str;
        this.f95225b = new C12902b(null);
    }

    /* JADX INFO: renamed from: a */
    public void m90478a() {
        this.f95229f = C12886f.m90536b();
        this.f95228e = EnumC12878a.AD_STATE_IDLE;
    }

    /* JADX INFO: renamed from: a */
    public void m90479a(float f3) {
        C12872g.m90447a().m90449a(getWebView(), this.f95224a, f3);
    }

    /* JADX INFO: renamed from: a */
    void m90480a(WebView webView) {
        this.f95225b = new C12902b(webView);
    }

    /* JADX INFO: renamed from: a */
    public void m90481a(AdEvents adEvents) {
        this.f95226c = adEvents;
    }

    /* JADX INFO: renamed from: a */
    public void m90482a(AdSessionConfiguration adSessionConfiguration) {
        C12872g.m90447a().m90453a(getWebView(), this.f95224a, adSessionConfiguration.toJsonObject());
    }

    /* JADX INFO: renamed from: a */
    public void m90483a(ErrorType errorType, String str) {
        C12872g.m90447a().m90450a(getWebView(), this.f95224a, errorType, str);
    }

    /* JADX INFO: renamed from: a */
    public void mo90484a(C12858a c12858a, AdSessionContext adSessionContext) {
        m90485a(c12858a, adSessionContext, null);
    }

    /* JADX INFO: renamed from: a */
    protected void m90485a(C12858a c12858a, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String adSessionId = c12858a.getAdSessionId();
        JSONObject jSONObject2 = new JSONObject();
        C12883c.m90518a(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        C12883c.m90518a(jSONObject2, "adSessionType", adSessionContext.getAdSessionContextType());
        C12883c.m90518a(jSONObject2, "deviceInfo", C12882b.m90509d());
        C12883c.m90518a(jSONObject2, "deviceCategory", C12881a.m90504a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        C12883c.m90518a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        C12883c.m90518a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, adSessionContext.getPartner().getName());
        C12883c.m90518a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, adSessionContext.getPartner().getVersion());
        C12883c.m90518a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        C12883c.m90518a(jSONObject4, "libraryVersion", "1.4.9-Unity3d");
        C12883c.m90518a(jSONObject4, "appId", C12871f.m90444b().m90445a().getApplicationContext().getPackageName());
        C12883c.m90518a(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        if (adSessionContext.getContentUrl() != null) {
            C12883c.m90518a(jSONObject2, "contentUrl", adSessionContext.getContentUrl());
        }
        if (adSessionContext.getCustomReferenceData() != null) {
            C12883c.m90518a(jSONObject2, "customReferenceData", adSessionContext.getCustomReferenceData());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VerificationScriptResource verificationScriptResource : adSessionContext.getVerificationScriptResources()) {
            C12883c.m90518a(jSONObject5, verificationScriptResource.getVendorKey(), verificationScriptResource.getVerificationParameters());
        }
        C12872g.m90447a().m90454a(getWebView(), adSessionId, jSONObject2, jSONObject5, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m90486a(MediaEvents mediaEvents) {
        this.f95227d = mediaEvents;
    }

    /* JADX INFO: renamed from: a */
    public void m90487a(String str) {
        m90489a(str, (JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public void m90488a(String str, long j3) {
        if (j3 >= this.f95229f) {
            EnumC12878a enumC12878a = this.f95228e;
            EnumC12878a enumC12878a2 = EnumC12878a.AD_STATE_NOTVISIBLE;
            if (enumC12878a != enumC12878a2) {
                this.f95228e = enumC12878a2;
                C12872g.m90447a().m90451a(getWebView(), this.f95224a, str);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m90489a(String str, @Nullable JSONObject jSONObject) {
        C12872g.m90447a().m90452a(getWebView(), this.f95224a, str, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m90490a(@NonNull Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C12883c.m90518a(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        C12872g.m90447a().m90457a(getWebView(), jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m90491a(@Nullable JSONObject jSONObject) {
        C12872g.m90447a().m90461b(getWebView(), this.f95224a, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m90492a(boolean z2) {
        if (m90497e()) {
            C12872g.m90447a().m90460b(getWebView(), this.f95224a, z2 ? "foregrounded" : "backgrounded");
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo90493b() {
        this.f95225b.clear();
    }

    /* JADX INFO: renamed from: b */
    public void m90494b(String str, long j3) {
        if (j3 >= this.f95229f) {
            this.f95228e = EnumC12878a.AD_STATE_VISIBLE;
            C12872g.m90447a().m90451a(getWebView(), this.f95224a, str);
        }
    }

    /* JADX INFO: renamed from: c */
    public AdEvents m90495c() {
        return this.f95226c;
    }

    /* JADX INFO: renamed from: d */
    public MediaEvents m90496d() {
        return this.f95227d;
    }

    /* JADX INFO: renamed from: e */
    public boolean m90497e() {
        return this.f95225b.get() != null;
    }

    /* JADX INFO: renamed from: f */
    public void m90498f() {
        C12872g.m90447a().m90448a(getWebView(), this.f95224a);
    }

    /* JADX INFO: renamed from: g */
    public void m90499g() {
        C12872g.m90447a().m90459b(getWebView(), this.f95224a);
    }

    public WebView getWebView() {
        return this.f95225b.get();
    }

    /* JADX INFO: renamed from: h */
    public void m90500h() {
        m90491a((JSONObject) null);
    }

    /* JADX INFO: renamed from: i */
    public void mo90501i() {
    }
}
