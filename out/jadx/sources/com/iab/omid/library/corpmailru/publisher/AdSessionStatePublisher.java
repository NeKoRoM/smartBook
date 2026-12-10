package com.iab.omid.library.corpmailru.publisher;

import android.support.annotation.NonNull;
import android.webkit.WebView;
import com.iab.omid.library.corpmailru.adsession.AdEvents;
import com.iab.omid.library.corpmailru.adsession.AdSessionConfiguration;
import com.iab.omid.library.corpmailru.adsession.AdSessionContext;
import com.iab.omid.library.corpmailru.adsession.C12724a;
import com.iab.omid.library.corpmailru.adsession.ErrorType;
import com.iab.omid.library.corpmailru.adsession.VerificationScriptResource;
import com.iab.omid.library.corpmailru.adsession.media.MediaEvents;
import com.iab.omid.library.corpmailru.p204b.C12729d;
import com.iab.omid.library.corpmailru.p204b.C12730e;
import com.iab.omid.library.corpmailru.p206d.C12737a;
import com.iab.omid.library.corpmailru.p206d.C12738b;
import com.iab.omid.library.corpmailru.p206d.C12740d;
import com.iab.omid.library.corpmailru.p207e.C12744b;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AdSessionStatePublisher {

    /* JADX INFO: renamed from: a */
    private C12744b f94849a;

    /* JADX INFO: renamed from: b */
    private AdEvents f94850b;

    /* JADX INFO: renamed from: c */
    private MediaEvents f94851c;

    /* JADX INFO: renamed from: d */
    private EnumC12745a f94852d;

    /* JADX INFO: renamed from: e */
    private long f94853e;

    /* JADX INFO: renamed from: com.iab.omid.library.corpmailru.publisher.AdSessionStatePublisher$a */
    /* JADX INFO: loaded from: classes.dex */
    public enum EnumC12745a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public AdSessionStatePublisher() {
        m89833i();
        this.f94849a = new C12744b(null);
    }

    /* JADX INFO: renamed from: a */
    public void mo89811a() {
    }

    /* JADX INFO: renamed from: a */
    public void m89812a(float f3) {
        C12730e.m89733a().m89735a(getWebView(), f3);
    }

    /* JADX INFO: renamed from: a */
    public void m89813a(WebView webView) {
        this.f94849a = new C12744b(webView);
    }

    /* JADX INFO: renamed from: a */
    public void m89814a(AdEvents adEvents) {
        this.f94850b = adEvents;
    }

    /* JADX INFO: renamed from: a */
    public void m89815a(AdSessionConfiguration adSessionConfiguration) {
        C12730e.m89733a().m89742a(getWebView(), adSessionConfiguration.toJsonObject());
    }

    /* JADX INFO: renamed from: a */
    public void m89816a(ErrorType errorType, String str) {
        C12730e.m89733a().m89736a(getWebView(), errorType, str);
    }

    /* JADX INFO: renamed from: a */
    public void mo89817a(C12724a c12724a, AdSessionContext adSessionContext) {
        m89818a(c12724a, adSessionContext, null);
    }

    /* JADX INFO: renamed from: a */
    public void m89818a(C12724a c12724a, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String adSessionId = c12724a.getAdSessionId();
        JSONObject jSONObject2 = new JSONObject();
        C12738b.m89780a(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        C12738b.m89780a(jSONObject2, "adSessionType", adSessionContext.getAdSessionContextType());
        C12738b.m89780a(jSONObject2, "deviceInfo", C12737a.m89773d());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        C12738b.m89780a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        C12738b.m89780a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, adSessionContext.getPartner().getName());
        C12738b.m89780a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, adSessionContext.getPartner().getVersion());
        C12738b.m89780a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        C12738b.m89780a(jSONObject4, "libraryVersion", "1.3.20-Corpmailru");
        C12738b.m89780a(jSONObject4, "appId", C12729d.m89730a().m89732b().getApplicationContext().getPackageName());
        C12738b.m89780a(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        if (adSessionContext.getContentUrl() != null) {
            C12738b.m89780a(jSONObject2, "contentUrl", adSessionContext.getContentUrl());
        }
        if (adSessionContext.getCustomReferenceData() != null) {
            C12738b.m89780a(jSONObject2, "customReferenceData", adSessionContext.getCustomReferenceData());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VerificationScriptResource verificationScriptResource : adSessionContext.getVerificationScriptResources()) {
            C12738b.m89780a(jSONObject5, verificationScriptResource.getVendorKey(), verificationScriptResource.getVerificationParameters());
        }
        C12730e.m89733a().m89739a(getWebView(), adSessionId, jSONObject2, jSONObject5, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m89819a(MediaEvents mediaEvents) {
        this.f94851c = mediaEvents;
    }

    /* JADX INFO: renamed from: a */
    public void m89820a(String str) {
        C12730e.m89733a().m89738a(getWebView(), str, (JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public void m89821a(String str, long j3) {
        if (j3 >= this.f94853e) {
            this.f94852d = EnumC12745a.AD_STATE_VISIBLE;
            C12730e.m89733a().m89746b(getWebView(), str);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89822a(String str, JSONObject jSONObject) {
        C12730e.m89733a().m89738a(getWebView(), str, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m89823a(@NonNull JSONObject jSONObject) {
        C12730e.m89733a().m89747b(getWebView(), jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m89824a(boolean z2) {
        if (m89829e()) {
            C12730e.m89733a().m89749c(getWebView(), z2 ? "foregrounded" : "backgrounded");
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo89825b() {
        this.f94849a.clear();
    }

    /* JADX INFO: renamed from: b */
    public void m89826b(String str, long j3) {
        if (j3 >= this.f94853e) {
            EnumC12745a enumC12745a = this.f94852d;
            EnumC12745a enumC12745a2 = EnumC12745a.AD_STATE_NOTVISIBLE;
            if (enumC12745a != enumC12745a2) {
                this.f94852d = enumC12745a2;
                C12730e.m89733a().m89746b(getWebView(), str);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public AdEvents m89827c() {
        return this.f94850b;
    }

    /* JADX INFO: renamed from: d */
    public MediaEvents m89828d() {
        return this.f94851c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m89829e() {
        return this.f94849a.get() != null;
    }

    /* JADX INFO: renamed from: f */
    public void m89830f() {
        C12730e.m89733a().m89734a(getWebView());
    }

    /* JADX INFO: renamed from: g */
    public void m89831g() {
        C12730e.m89733a().m89745b(getWebView());
    }

    public WebView getWebView() {
        return this.f94849a.get();
    }

    /* JADX INFO: renamed from: h */
    public void m89832h() {
        C12730e.m89733a().m89748c(getWebView());
    }

    /* JADX INFO: renamed from: i */
    public void m89833i() {
        this.f94853e = C12740d.m89792a();
        this.f94852d = EnumC12745a.AD_STATE_IDLE;
    }
}
