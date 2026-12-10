package com.iab.omid.library.bytedance2.publisher;

import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSessionConfiguration;
import com.iab.omid.library.bytedance2.adsession.AdSessionContext;
import com.iab.omid.library.bytedance2.adsession.C12673a;
import com.iab.omid.library.bytedance2.adsession.ErrorType;
import com.iab.omid.library.bytedance2.adsession.VerificationScriptResource;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import com.iab.omid.library.bytedance2.internal.C12686f;
import com.iab.omid.library.bytedance2.internal.C12687g;
import com.iab.omid.library.bytedance2.utils.C12696a;
import com.iab.omid.library.bytedance2.utils.C12697b;
import com.iab.omid.library.bytedance2.utils.C12698c;
import com.iab.omid.library.bytedance2.utils.C12701f;
import com.iab.omid.library.bytedance2.weakreference.C12717b;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public abstract class AdSessionStatePublisher {

    /* JADX INFO: renamed from: a */
    private C12717b f94725a;

    /* JADX INFO: renamed from: b */
    private AdEvents f94726b;

    /* JADX INFO: renamed from: c */
    private MediaEvents f94727c;

    /* JADX INFO: renamed from: d */
    private EnumC12693a f94728d;

    /* JADX INFO: renamed from: e */
    private long f94729e;

    /* JADX INFO: renamed from: com.iab.omid.library.bytedance2.publisher.AdSessionStatePublisher$a */
    /* JADX INFO: loaded from: classes9.dex */
    enum EnumC12693a {
        AD_STATE_IDLE,
        AD_STATE_VISIBLE,
        AD_STATE_NOTVISIBLE
    }

    public AdSessionStatePublisher() {
        m89547a();
        this.f94725a = new C12717b(null);
    }

    /* JADX INFO: renamed from: a */
    public void m89547a() {
        this.f94729e = C12701f.m89605b();
        this.f94728d = EnumC12693a.AD_STATE_IDLE;
    }

    /* JADX INFO: renamed from: a */
    public void m89548a(float f3) {
        C12687g.m89515a().m89517a(getWebView(), f3);
    }

    /* JADX INFO: renamed from: a */
    void m89549a(WebView webView) {
        this.f94725a = new C12717b(webView);
    }

    /* JADX INFO: renamed from: a */
    public void m89550a(AdEvents adEvents) {
        this.f94726b = adEvents;
    }

    /* JADX INFO: renamed from: a */
    public void m89551a(AdSessionConfiguration adSessionConfiguration) {
        C12687g.m89515a().m89525a(getWebView(), adSessionConfiguration.toJsonObject());
    }

    /* JADX INFO: renamed from: a */
    public void m89552a(ErrorType errorType, String str) {
        C12687g.m89515a().m89518a(getWebView(), errorType, str);
    }

    /* JADX INFO: renamed from: a */
    public void mo89553a(C12673a c12673a, AdSessionContext adSessionContext) {
        m89554a(c12673a, adSessionContext, null);
    }

    /* JADX INFO: renamed from: a */
    protected void m89554a(C12673a c12673a, AdSessionContext adSessionContext, JSONObject jSONObject) {
        String adSessionId = c12673a.getAdSessionId();
        JSONObject jSONObject2 = new JSONObject();
        C12698c.m89587a(jSONObject2, "environment", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        C12698c.m89587a(jSONObject2, "adSessionType", adSessionContext.getAdSessionContextType());
        C12698c.m89587a(jSONObject2, "deviceInfo", C12697b.m89578d());
        C12698c.m89587a(jSONObject2, "deviceCategory", C12696a.m89573a().toString());
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        C12698c.m89587a(jSONObject2, "supports", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        C12698c.m89587a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER, adSessionContext.getPartner().getName());
        C12698c.m89587a(jSONObject3, HandleInvocationsFromAdViewer.KEY_OM_PARTNER_VERSION, adSessionContext.getPartner().getVersion());
        C12698c.m89587a(jSONObject2, "omidNativeInfo", jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        C12698c.m89587a(jSONObject4, "libraryVersion", "1.4.4-Bytedance2");
        C12698c.m89587a(jSONObject4, "appId", C12686f.m89512b().m89513a().getApplicationContext().getPackageName());
        C12698c.m89587a(jSONObject2, MBridgeConstans.DYNAMIC_VIEW_WX_APP, jSONObject4);
        if (adSessionContext.getContentUrl() != null) {
            C12698c.m89587a(jSONObject2, "contentUrl", adSessionContext.getContentUrl());
        }
        if (adSessionContext.getCustomReferenceData() != null) {
            C12698c.m89587a(jSONObject2, "customReferenceData", adSessionContext.getCustomReferenceData());
        }
        JSONObject jSONObject5 = new JSONObject();
        for (VerificationScriptResource verificationScriptResource : adSessionContext.getVerificationScriptResources()) {
            C12698c.m89587a(jSONObject5, verificationScriptResource.getVendorKey(), verificationScriptResource.getVerificationParameters());
        }
        C12687g.m89515a().m89522a(getWebView(), adSessionId, jSONObject2, jSONObject5, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m89555a(MediaEvents mediaEvents) {
        this.f94727c = mediaEvents;
    }

    /* JADX INFO: renamed from: a */
    public void m89556a(String str) {
        C12687g.m89515a().m89521a(getWebView(), str, (JSONObject) null);
    }

    /* JADX INFO: renamed from: a */
    public void m89557a(String str, long j3) {
        if (j3 >= this.f94729e) {
            EnumC12693a enumC12693a = this.f94728d;
            EnumC12693a enumC12693a2 = EnumC12693a.AD_STATE_NOTVISIBLE;
            if (enumC12693a != enumC12693a2) {
                this.f94728d = enumC12693a2;
                C12687g.m89515a().m89519a(getWebView(), str);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m89558a(String str, JSONObject jSONObject) {
        C12687g.m89515a().m89521a(getWebView(), str, jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m89559a(@NonNull Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C12698c.m89587a(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        C12687g.m89515a().m89531c(getWebView(), jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m89560a(@NonNull JSONObject jSONObject) {
        C12687g.m89515a().m89529b(getWebView(), jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m89561a(boolean z2) {
        if (m89566e()) {
            C12687g.m89515a().m89528b(getWebView(), z2 ? "foregrounded" : "backgrounded");
        }
    }

    /* JADX INFO: renamed from: b */
    public void mo89562b() {
        this.f94725a.clear();
    }

    /* JADX INFO: renamed from: b */
    public void m89563b(String str, long j3) {
        if (j3 >= this.f94729e) {
            this.f94728d = EnumC12693a.AD_STATE_VISIBLE;
            C12687g.m89515a().m89519a(getWebView(), str);
        }
    }

    /* JADX INFO: renamed from: c */
    public AdEvents m89564c() {
        return this.f94726b;
    }

    /* JADX INFO: renamed from: d */
    public MediaEvents m89565d() {
        return this.f94727c;
    }

    /* JADX INFO: renamed from: e */
    public boolean m89566e() {
        return this.f94725a.get() != null;
    }

    /* JADX INFO: renamed from: f */
    public void m89567f() {
        C12687g.m89515a().m89516a(getWebView());
    }

    /* JADX INFO: renamed from: g */
    public void m89568g() {
        C12687g.m89515a().m89527b(getWebView());
    }

    public WebView getWebView() {
        return this.f94725a.get();
    }

    /* JADX INFO: renamed from: h */
    public void m89569h() {
        C12687g.m89515a().m89530c(getWebView());
    }

    /* JADX INFO: renamed from: i */
    public void mo89570i() {
    }
}
