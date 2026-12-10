package com.mbridge.msdk.p226a;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.iab.omid.library.mmadbridge.Omid;
import com.iab.omid.library.mmadbridge.adsession.AdSession;
import com.iab.omid.library.mmadbridge.adsession.AdSessionConfiguration;
import com.iab.omid.library.mmadbridge.adsession.AdSessionContext;
import com.iab.omid.library.mmadbridge.adsession.CreativeType;
import com.iab.omid.library.mmadbridge.adsession.ImpressionType;
import com.iab.omid.library.mmadbridge.adsession.Owner;
import com.iab.omid.library.mmadbridge.adsession.Partner;
import com.iab.omid.library.mmadbridge.adsession.VerificationScriptResource;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.net.p262b.AbstractC16422a;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.same.report.C16465h;
import com.mbridge.msdk.foundation.tools.C16487ad;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.a.b */
/* JADX INFO: loaded from: classes9.dex */
public final class C16160b {

    /* JADX INFO: renamed from: a */
    public static final String f121668a = DomainNameUtils.VERIFICATION_URL;

    /* JADX INFO: renamed from: a */
    public static AdSession m111216a(Context context, WebView webView, String str, CampaignEx campaignEx) {
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_CONTENT)) {
            MBridgeConstans.OMID_JS_SERVICE_CONTENT = m111218a();
        }
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_H5_CONTENT)) {
            MBridgeConstans.OMID_JS_H5_CONTENT = m111222b();
        }
        if (!TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_CONTENT) && !TextUtils.isEmpty(campaignEx.getOmid())) {
            CreativeType creativeType = CreativeType.DEFINED_BY_JAVASCRIPT;
            m111226c(context);
            AdSession adSessionCreateAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.HTML_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false), AdSessionContext.createHtmlAdSessionContext(Partner.createPartner("Mintegral", MBConfiguration.SDK_VERSION), webView, null, null));
            adSessionCreateAdSession.registerAdView(webView);
            return adSessionCreateAdSession;
        }
        C16489af.m112964a("OMSDK", "createNativeAdSession: TextUtils.isEmpty(omid) = " + TextUtils.isEmpty(campaignEx.getOmid()) + " TextUtils.isEmpty(MIntegralConstans.OMID_JS_SERVICE_CONTENT) = " + TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_CONTENT));
        new C16465h(context).m112809a(campaignEx.getRequestId(), campaignEx.getRequestIdNotice(), campaignEx.getId(), campaignEx.getCampaignUnitId(), "failed, OMID_JS_SERVICE_CONTENT null or omid null");
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static AdSession m111217a(Context context, boolean z2, String str, String str2, String str3, String str4, String str5, String str6) {
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_CONTENT)) {
            MBridgeConstans.OMID_JS_SERVICE_CONTENT = m111218a();
        }
        AdSession adSessionCreateAdSession = null;
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_CONTENT) || TextUtils.isEmpty(str)) {
            C16489af.m112964a("OMSDK", "createNativeAdSession: TextUtils.isEmpty(omid) = " + TextUtils.isEmpty(str) + " TextUtils.isEmpty(MIntegralConstans.OMID_JS_SERVICE_CONTENT) = " + TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_CONTENT));
            new C16465h(context).m112809a(str2, str6, str3, str4, "failed, OMID_JS_SERVICE_CONTENT null or omid null");
            return null;
        }
        try {
            m111226c(context);
            Partner partnerCreatePartner = Partner.createPartner("Mintegral", MBConfiguration.SDK_VERSION);
            CreativeType creativeType = z2 ? CreativeType.NATIVE_DISPLAY : CreativeType.VIDEO;
            ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
            Owner owner = Owner.NATIVE;
            try {
                adSessionCreateAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, z2 ? Owner.NONE : owner, false), AdSessionContext.createNativeAdSessionContext(partnerCreatePartner, MBridgeConstans.OMID_JS_SERVICE_CONTENT, m111219a(str, context, str2, str3, str4, str6), str5, str2));
                C16489af.m112964a("OMSDK", "adSession create success");
                return adSessionCreateAdSession;
            } catch (IllegalArgumentException e3) {
                e = e3;
                C16489af.m112967b("OMSDK", e.getMessage());
                new C16465h(context).m112809a(str2, str6, str3, str4, "failed, exception " + e.getMessage());
                return adSessionCreateAdSession;
            } catch (Exception e4) {
                e = e4;
                C16489af.m112967b("OMSDK", e.getMessage());
                new C16465h(context).m112809a(str2, str6, str3, str4, "failed, exception " + e.getMessage());
                return adSessionCreateAdSession;
            }
        } catch (IllegalArgumentException e5) {
            e = e5;
        } catch (Exception e6) {
            e = e6;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m111218a() {
        try {
            return C16487ad.m112951b(new File(C16401e.m112503a(EnumC16399c.MBRIDGE_OTHER), "/omsdk/om_js_content.txt"));
        } catch (Exception e3) {
            C16489af.m112964a("OMSDK", e3.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private static List<VerificationScriptResource> m111219a(String str, Context context, String str2, String str3, String str4, String str5) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (str != null) {
                for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                    String strOptString = jSONObjectOptJSONObject.optString("vkey", "");
                    URL url = new URL(jSONObjectOptJSONObject.optString("et_url", ""));
                    String strOptString2 = jSONObjectOptJSONObject.optString("verification_p", "");
                    arrayList.add(TextUtils.isEmpty(strOptString2) ? TextUtils.isEmpty(strOptString) ? VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url) : VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url) : VerificationScriptResource.createVerificationScriptResourceWithParameters(strOptString, url, strOptString2));
                }
            }
        } catch (IllegalArgumentException e3) {
            C16489af.m112967b("OMSDK", e3.getMessage());
            new C16465h(context).m112809a(str2, str5, str3, str4, "failed, exception " + e3.getMessage());
        } catch (MalformedURLException e4) {
            C16489af.m112967b("OMSDK", e4.getMessage());
            new C16465h(context).m112809a(str2, str5, str3, str4, "failed, exception " + e4.getMessage());
        } catch (JSONException e5) {
            C16489af.m112967b("OMSDK", e5.getMessage());
            new C16465h(context).m112809a(str2, str5, str3, str4, "failed, exception " + e5.getMessage());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static void m111220a(final Context context) {
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_SERVICE_URL)) {
            MBridgeConstans.OMID_JS_SERVICE_CONTENT = "";
            new C16465h(context).m112809a("", "", "", "", "fetch OM failed, OMID_JS_SERVICE_URL null");
        } else {
            if (context == null) {
                return;
            }
            try {
                new C16159a(context.getApplicationContext()).get(0, MBridgeConstans.OMID_JS_SERVICE_URL, (C16436e) null, new AbstractC16422a() { // from class: com.mbridge.msdk.a.b.1
                    @Override // com.mbridge.msdk.foundation.same.net.p262b.AbstractC16422a
                    /* JADX INFO: renamed from: a */
                    public final void mo111227a(String str) {
                        C16489af.m112964a("OMSDK", "fetch OMJSContent failed, errorCode = " + str);
                        new C16465h(context).m112809a("", "", "", "", "fetch OM failed, request failed");
                    }

                    @Override // com.mbridge.msdk.foundation.same.net.p262b.AbstractC16422a
                    /* JADX INFO: renamed from: b */
                    public final void mo111228b(String str) {
                        MBridgeConstans.OMID_JS_SERVICE_CONTENT = str;
                        C16160b.m111221a(str);
                    }
                }, "om_sdk", ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
            } catch (Exception e3) {
                C16489af.m112967b("OMSDK", e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m111221a(final String str) {
        new Thread(new Runnable() { // from class: com.mbridge.msdk.a.b.2
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                try {
                    File file = new File(C16401e.m112503a(EnumC16399c.MBRIDGE_OTHER), "/omsdk/om_js_content.txt");
                    if (file.exists()) {
                        file.delete();
                    }
                    C16487ad.m112950a(str.getBytes(), file);
                } catch (Exception e3) {
                    C16489af.m112964a("OMSDK", e3.getMessage());
                }
            }
        }).start();
    }

    /* JADX INFO: renamed from: b */
    private static String m111222b() {
        try {
            File file = new File(C16401e.m112503a(EnumC16399c.MBRIDGE_OTHER), "/omsdk/om_js_h5_content.txt");
            return file.exists() ? C16487ad.m112951b(file) : "";
        } catch (Exception e3) {
            C16489af.m112964a("OMSDK", e3.getMessage());
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m111223b(final Context context) {
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_H5_URL)) {
            MBridgeConstans.OMID_JS_H5_CONTENT = "";
            new C16465h(context).m112809a("", "", "", "", "fetch OM failed, OMID_JS_H5_URL null");
        } else {
            if (context == null) {
                return;
            }
            try {
                new C16159a(context.getApplicationContext()).get(0, MBridgeConstans.OMID_JS_H5_URL, (C16436e) null, new AbstractC16422a() { // from class: com.mbridge.msdk.a.b.3
                    @Override // com.mbridge.msdk.foundation.same.net.p262b.AbstractC16422a
                    /* JADX INFO: renamed from: a */
                    public final void mo111227a(String str) {
                        C16489af.m112964a("OMSDK", "fetch OMJSH5Content failed, errorCode = " + str);
                        new C16465h(context).m112809a("", "", "", "", "fetch OM H5 failed, request failed");
                    }

                    @Override // com.mbridge.msdk.foundation.same.net.p262b.AbstractC16422a
                    /* JADX INFO: renamed from: b */
                    public final void mo111228b(String str) {
                        MBridgeConstans.OMID_JS_H5_CONTENT = str;
                        C16160b.m111224b(str);
                    }
                }, "om_sdk", ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
            } catch (Exception e3) {
                C16489af.m112967b("OMSDK", e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m111224b(final String str) {
        new Thread(new Runnable() { // from class: com.mbridge.msdk.a.b.4
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                try {
                    File file = new File(C16401e.m112503a(EnumC16399c.MBRIDGE_OTHER), "/omsdk/om_js_h5_content.txt");
                    if (file.exists()) {
                        file.delete();
                    }
                    C16487ad.m112950a(str.getBytes(), file);
                } catch (Exception e3) {
                    C16489af.m112964a("OMSDK", e3.getMessage());
                }
            }
        }).start();
    }

    /* JADX INFO: renamed from: c */
    public static String m111225c(String str) {
        if (TextUtils.isEmpty(MBridgeConstans.OMID_JS_H5_CONTENT)) {
            MBridgeConstans.OMID_JS_H5_CONTENT = m111222b();
        }
        return TextUtils.isEmpty(str) ? str : str.replace("/*OMSDK_INSERT_HERE*/", MBridgeConstans.OMID_JS_H5_CONTENT).replace("[INSERT RESOURCE URL]", f121668a);
    }

    /* JADX INFO: renamed from: c */
    private static void m111226c(Context context) {
        if (Omid.isActive()) {
            return;
        }
        Omid.activate(context);
    }
}
