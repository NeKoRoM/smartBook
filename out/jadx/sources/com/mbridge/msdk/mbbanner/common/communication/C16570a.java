package com.mbridge.msdk.mbbanner.common.communication;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.C16389m;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16332j;
import com.mbridge.msdk.foundation.p252db.C16336n;
import com.mbridge.msdk.foundation.same.p254a.C16395b;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16493aj;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16512j;
import com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16556a;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.mbsignalcommon.base.C16594d;
import com.mbridge.msdk.mbsignalcommon.communication.AbstractC16617c;
import com.mbridge.msdk.mbsignalcommon.communication.C16618d;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16184k;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.communication.a */
/* JADX INFO: loaded from: classes4.dex */
public final class C16570a extends AbstractC16617c {

    /* JADX INFO: renamed from: b */
    private WeakReference<Context> f123944b;

    /* JADX INFO: renamed from: c */
    private List<CampaignEx> f123945c;

    /* JADX INFO: renamed from: d */
    private String f123946d;

    /* JADX INFO: renamed from: e */
    private String f123947e;

    /* JADX INFO: renamed from: f */
    private int f123948f;

    /* JADX INFO: renamed from: g */
    private InterfaceC16556a f123949g;

    /* JADX INFO: renamed from: h */
    private BannerExpandDialog f123950h;

    /* JADX INFO: renamed from: i */
    private boolean f123951i = false;

    public C16570a(Context context, String str, String str2) {
        this.f123946d = str;
        this.f123947e = str2;
        this.f123944b = new WeakReference<>(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [org.json.JSONObject] */
    /* JADX INFO: renamed from: a */
    private static void m113387a(Object obj, JSONObject jSONObject) {
        ?? r3;
        String str;
        String str2;
        String str3;
        int i3;
        String str4;
        String str5;
        ?? jSONObject2 = new JSONObject();
        String str6 = PglCryptUtils.KEY_MESSAGE;
        String str7 = "code";
        int i4 = 1;
        if (jSONObject == null) {
            try {
                jSONObject2.put("code", 1);
                jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "params is null");
                C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                return;
            } catch (JSONException e3) {
                C16489af.m112964a("BannerSignalCommunicationImpl", e3.getMessage());
                return;
            }
        }
        try {
            jSONObject2.put("code", 0);
            jSONObject2.put(PglCryptUtils.KEY_MESSAGE, "");
            JSONArray jSONArray = jSONObject.getJSONArray("resource");
            if (jSONArray == null) {
                str = "code";
                r3 = 1;
                jSONObject2.put(str, 1);
                str5 = PglCryptUtils.KEY_MESSAGE;
                jSONObject2.put(str5, "resource is null");
                C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                r3 = str5;
                return;
            }
            try {
                if (jSONArray.length() > 0) {
                    ?? jSONArray2 = new JSONArray();
                    int length = jSONArray.length();
                    int i5 = 0;
                    while (i5 < length) {
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i5);
                        String strOptString = jSONObject3.optString("ref", "");
                        int i6 = jSONObject3.getInt("type");
                        ?? jSONObject4 = new JSONObject();
                        JSONArray jSONArray3 = jSONArray;
                        if (i6 != i4 || TextUtils.isEmpty(strOptString)) {
                            str2 = str6;
                            str3 = str7;
                            i3 = length;
                            if (i6 == 2 && !TextUtils.isEmpty(strOptString)) {
                                JSONObject jSONObject5 = new JSONObject();
                                jSONObject5.put("type", 2);
                                jSONObject5.put("path", H5DownLoadManager.getInstance().getResAddress(strOptString) == null ? "" : H5DownLoadManager.getInstance().getH5ResAddress(strOptString));
                                jSONObject4.put(strOptString, jSONObject5);
                                jSONArray2.put(jSONObject4);
                            } else if (i6 == 3 && !TextUtils.isEmpty(strOptString)) {
                                try {
                                    File file = new File(strOptString);
                                    if (file.exists() && file.isFile() && file.canRead()) {
                                        C16489af.m112964a("BannerSignalCommunicationImpl", "getFileInfo Mraid file " + strOptString);
                                        str4 = "file:////" + strOptString;
                                    } else {
                                        str4 = "";
                                    }
                                } catch (Throwable th) {
                                    if (MBridgeConstans.DEBUG) {
                                        th.printStackTrace();
                                    }
                                }
                                JSONObject jSONObject6 = new JSONObject();
                                jSONObject6.put("type", 3);
                                jSONObject6.put("path", str4);
                                jSONObject4.put(strOptString, jSONObject6);
                                jSONArray2.put(jSONObject4);
                            } else if (i6 == 4 && !TextUtils.isEmpty(strOptString)) {
                                JSONObject jSONObject7 = new JSONObject();
                                jSONObject7.put("type", 4);
                                jSONObject7.put("path", C16493aj.m113000a(strOptString) == null ? "" : C16493aj.m113000a(strOptString));
                                jSONObject4.put(strOptString, jSONObject7);
                                jSONArray2.put(jSONObject4);
                            }
                        } else {
                            JSONObject jSONObject8 = new JSONObject();
                            C16389m c16389mM112227a = C16336n.m112223a(C16329g.m112189a(C16315c.m112030m().m111984c())).m112227a(strOptString);
                            if (c16389mM112227a != null) {
                                i3 = length;
                                C16489af.m112964a("BannerSignalCommunicationImpl", "VideoBean not null");
                                jSONObject8.put("type", 1);
                                str2 = str6;
                                try {
                                    jSONObject8.put("videoDataLength", c16389mM112227a.m112408d());
                                    String strM112409e = c16389mM112227a.m112409e();
                                    str3 = str7;
                                    if (TextUtils.isEmpty(strM112409e)) {
                                        try {
                                            C16489af.m112964a("BannerSignalCommunicationImpl", "VideoPath null");
                                            jSONObject8.put("path", "");
                                            jSONObject8.put("path4Web", "");
                                        } catch (Throwable th2) {
                                            th = th2;
                                            r3 = str2;
                                            str = str3;
                                            jSONObject2.put(str, 1);
                                            jSONObject2.put(r3, th.getLocalizedMessage());
                                            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                                        }
                                    } else {
                                        C16489af.m112964a("BannerSignalCommunicationImpl", "VideoPath not null");
                                        jSONObject8.put("path", strM112409e);
                                        jSONObject8.put("path4Web", strM112409e);
                                    }
                                    if (c16389mM112227a.m112403b() == 5) {
                                        jSONObject8.put("downloaded", 1);
                                    } else {
                                        jSONObject8.put("downloaded", 0);
                                    }
                                    jSONObject4.put(strOptString, jSONObject8);
                                    jSONArray2.put(jSONObject4);
                                } catch (Throwable th3) {
                                    th = th3;
                                    str3 = str7;
                                    r3 = str2;
                                    str = str3;
                                    jSONObject2.put(str, 1);
                                    jSONObject2.put(r3, th.getLocalizedMessage());
                                    C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                                }
                            } else {
                                str2 = str6;
                                str3 = str7;
                                i3 = length;
                                C16489af.m112964a("BannerSignalCommunicationImpl", "VideoBean null");
                            }
                        }
                        i5++;
                        jSONArray = jSONArray3;
                        length = i3;
                        str6 = str2;
                        str7 = str3;
                        i4 = 1;
                    }
                    str2 = str6;
                    str3 = str7;
                    jSONObject2.put("resource", jSONArray2);
                    C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                    return;
                }
                str = "code";
                r3 = 1;
                try {
                    try {
                        jSONObject2.put(str, 1);
                        str5 = PglCryptUtils.KEY_MESSAGE;
                        try {
                            jSONObject2.put(str5, "resource is null");
                            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                            r3 = str5;
                        } catch (JSONException e4) {
                            e = e4;
                            C16489af.m112964a("BannerSignalCommunicationImpl", e.getMessage());
                            r3 = str5;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (JSONException e5) {
                    e = e5;
                    str5 = PglCryptUtils.KEY_MESSAGE;
                } catch (Throwable th5) {
                    th = th5;
                    r3 = PglCryptUtils.KEY_MESSAGE;
                }
                return;
            } catch (Throwable th6) {
                th = th6;
                str2 = str6;
            }
        } catch (Throwable th7) {
            th = th7;
            r3 = PglCryptUtils.KEY_MESSAGE;
            str = "code";
        }
        try {
            jSONObject2.put(str, 1);
            jSONObject2.put(r3, th.getLocalizedMessage());
            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (JSONException e6) {
            C16489af.m112964a("BannerSignalCommunicationImpl", e6.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113388a() {
        if (this.f123949g != null) {
            this.f123949g = null;
        }
        if (this.f123950h != null) {
            this.f123950h = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113389a(int i3) {
        this.f123948f = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m113390a(InterfaceC16556a interfaceC16556a) {
        if (interfaceC16556a != null) {
            this.f123949g = interfaceC16556a;
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC16615a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: a */
    public final void mo113391a(Object obj, String str) {
        C16489af.m112967b("BannerSignalCommunicationImpl", "BANNER INIT INVOKE");
        try {
            JSONObject jSONObject = new JSONObject();
            C16512j c16512j = new C16512j(C16315c.m112030m().m111984c());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("dev_close_state", this.f123948f);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put(C14170v8.h.f104137G, c16512j.mo113126a());
            jSONObject.put("campaignList", CampaignEx.parseCamplistToJson(this.f123945c));
            C16184k c16184kM111494d = C16181h.m111482a().m111494d(C16315c.m112030m().m111997k(), this.f123947e);
            if (c16184kM111494d == null) {
                c16184kM111494d = C16184k.m111519d(this.f123947e);
            }
            if (!TextUtils.isEmpty(this.f123946d)) {
                c16184kM111494d.m111423a(this.f123946d);
            }
            jSONObject.put("unitSetting", c16184kM111494d.m111464x());
            String strM111500g = C16181h.m111482a().m111500g(C16315c.m112030m().m111997k());
            if (!TextUtils.isEmpty(strM111500g)) {
                jSONObject.put("appSetting", new JSONObject(strM111500g));
            }
            jSONObject.put("sdk_info", C16594d.f124031a);
            C16489af.m112967b("BannerSignalCommunicationImpl", C14170v8.a.f103990e + jSONObject.toString());
            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalCommunicationImpl", C14170v8.a.f103990e, th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113392a(List<CampaignEx> list) {
        this.f123945c = list;
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC16615a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: b */
    public final void mo113393b(Object obj, String str) {
        C16489af.m112967b("BannerSignalCommunicationImpl", "click");
        try {
            List<CampaignEx> list = this.f123945c;
            if (list == null) {
                return;
            }
            CampaignEx campaignEx = (list == null || list.size() <= 0) ? null : this.f123945c.get(0);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                JSONObject jSONObjectCampaignToJsonObject = CampaignEx.campaignToJsonObject(campaignEx);
                JSONObject jSONObject = new JSONObject(str).getJSONObject("pt");
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObjectCampaignToJsonObject.put(next, jSONObject.getString(next));
                }
                CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(jSONObjectCampaignToJsonObject);
                String strOptString = jSONObjectCampaignToJsonObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
                if (!TextUtils.isEmpty(strOptString)) {
                    campaignWithBackData.setCampaignUnitId(strOptString);
                }
                campaignEx = campaignWithBackData;
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
            InterfaceC16556a interfaceC16556a = this.f123949g;
            if (interfaceC16556a != null) {
                interfaceC16556a.mo113293a(campaignEx);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalCommunicationImpl", "click", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC16615a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: c */
    public final void mo113394c(Object obj, String str) {
        if (obj != null) {
            try {
                int iOptInt = new JSONObject(str).optInt("isReady", 1);
                C16633g.m113557a().m113560a(obj, C16618d.m113514a(0));
                InterfaceC16556a interfaceC16556a = this.f123949g;
                if (interfaceC16556a != null) {
                    interfaceC16556a.mo113297b(iOptInt);
                }
            } catch (Throwable th) {
                C16489af.m112968b("BannerSignalCommunicationImpl", "readyStatus", th);
            }
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
    public final void close() {
        C16489af.m112967b("BannerSignalCommunicationImpl", CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
        try {
            InterfaceC16556a interfaceC16556a = this.f123949g;
            if (interfaceC16556a != null) {
                interfaceC16556a.mo113291a();
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalCommunicationImpl", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC16615a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: d */
    public final void mo113395d(Object obj, String str) {
        C16489af.m112967b("BannerSignalCommunicationImpl", "toggleCloseBtn");
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            int iOptInt = new JSONObject(str).optInt("state");
            InterfaceC16556a interfaceC16556a = this.f123949g;
            if (interfaceC16556a != null) {
                interfaceC16556a.mo113292a(iOptInt);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalCommunicationImpl", "toggleCloseBtn", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC16615a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: e */
    public final void mo113396e(Object obj, String str) {
        C16489af.m112967b("BannerSignalCommunicationImpl", "triggerCloseBtn");
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String strOptString = new JSONObject(str).optString("state");
            InterfaceC16556a interfaceC16556a = this.f123949g;
            if (interfaceC16556a != null) {
                interfaceC16556a.mo113294a(strOptString);
            }
            C16633g.m113557a().m113560a(obj, C16618d.m113514a(0));
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalCommunicationImpl", "triggerCloseBtn", th);
            C16633g.m113557a().m113560a(obj, C16618d.m113514a(-1));
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
    public final void expand(String str, boolean z2) {
        Context context;
        try {
            String bannerUrl = "";
            if (getMraidCampaign() != null) {
                if (TextUtils.isEmpty(getMraidCampaign().getBannerHtml())) {
                    bannerUrl = getMraidCampaign().getBannerUrl();
                } else {
                    bannerUrl = "file:////" + getMraidCampaign().getBannerHtml();
                }
            }
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(str)) {
                bannerUrl = str;
            }
            bundle.putString("url", bannerUrl);
            bundle.putBoolean("shouldUseCustomClose", z2);
            WeakReference<Context> weakReference = this.f123944b;
            if (weakReference != null && (context = weakReference.get()) != null) {
                BannerExpandDialog bannerExpandDialog = this.f123950h;
                if (bannerExpandDialog != null && bannerExpandDialog.isShowing()) {
                    return;
                }
                BannerExpandDialog bannerExpandDialog2 = new BannerExpandDialog(context, bundle, this.f123949g);
                this.f123950h = bannerExpandDialog2;
                bannerExpandDialog2.setCampaignList(this.f123947e, this.f123945c);
                this.f123950h.show();
            }
            InterfaceC16556a interfaceC16556a = this.f123949g;
            if (interfaceC16556a != null) {
                interfaceC16556a.mo113295a(true);
            }
            String str2 = this.f123947e;
            CampaignEx mraidCampaign = getMraidCampaign();
            try {
                JSONObject jSONObject = new JSONObject();
                if (mraidCampaign.isBidCampaign()) {
                    jSONObject.put(CampaignEx.JSON_KEY_HB, 1);
                }
                jSONObject.put(C14170v8.h.f104159W, "2000070");
                jSONObject.put("rid_n", mraidCampaign.getRequestIdNotice());
                jSONObject.put("rid", mraidCampaign.getRequestId());
                jSONObject.put(BidResponsedEx.KEY_CID, mraidCampaign.getId());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                jSONObject.put(CampaignEx.JSON_KEY_CLICK_URL, str);
                jSONObject.put("network_type", String.valueOf(C16485ab.m112914m(C16315c.m112030m().m111984c())));
                C16457d.m112733a().m112748a(jSONObject);
            } catch (Exception e3) {
                C16489af.m112967b("BannerReport", e3.getMessage());
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalCommunicationImpl", "expand", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
    public final CampaignEx getMraidCampaign() {
        List<CampaignEx> list = this.f123945c;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.f123945c.get(0);
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC16615a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: i */
    public final void mo113397i(Object obj, String str) {
        C16489af.m112964a("BannerSignalCommunicationImpl", "sendImpressions:" + str);
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONArray jSONArray = new JSONArray(str);
            final ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                String string = jSONArray.getString(i3);
                for (CampaignEx campaignEx : this.f123945c) {
                    if (campaignEx.getId().equals(string)) {
                        C16395b.m112477a(this.f123947e, campaignEx, "banner");
                        arrayList.add(string);
                    }
                }
            }
            C16416a.m112553b().execute(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.communication.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C16332j c16332jM112201a = C16332j.m112201a(C16329g.m112189a(C16315c.m112030m().m111984c()));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            c16332jM112201a.m112205a((String) it.next());
                        }
                    } catch (Exception e3) {
                        C16489af.m112967b("BannerSignalCommunicationImpl", e3.getMessage());
                    }
                }
            });
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalCommunicationImpl", "sendImpressions", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC16615a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: j */
    public final void mo113398j(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            C16618d.m113515a(obj, "params is empty");
            return;
        }
        try {
            m113387a(obj, new JSONObject(str));
        } catch (Throwable th) {
            C16489af.m112964a("BannerSignalCommunicationImpl", th.getMessage());
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.communication.AbstractC16615a, com.mbridge.msdk.mbsignalcommon.communication.InterfaceC16616b
    /* JADX INFO: renamed from: k */
    public final void mo113399k(Object obj, String str) {
        C16489af.m112964a("BannerSignalCommunicationImpl", "reportUrls:" + str);
        if (TextUtils.isEmpty(str)) {
            C16618d.m113515a(obj, "params is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i3);
                int iOptInt = jSONObject.optInt("type");
                String strM113029a = C16494ak.m113029a(jSONObject.optString("url"), "&tun=", C16485ab.m112922q() + "");
                int iOptInt2 = jSONObject.optInt("report");
                if (iOptInt2 == 0) {
                    Context contextM111984c = C16315c.m112030m().m111984c();
                    List<CampaignEx> list = this.f123945c;
                    C16185a.m111527a(contextM111984c, list != null ? list.get(0) : null, "", strM113029a, false, iOptInt != 0);
                } else {
                    Context contextM111984c2 = C16315c.m112030m().m111984c();
                    List<CampaignEx> list2 = this.f123945c;
                    C16185a.m111528a(contextM111984c2, list2 != null ? list2.get(0) : null, "", strM113029a, false, iOptInt != 0, iOptInt2);
                }
            }
            C16633g.m113557a().m113560a(obj, C16618d.m113514a(0));
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalCommunicationImpl", "reportUrls", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
    public final void open(String str) {
        C16489af.m112967b("BannerSignalCommunicationImpl", "open");
        try {
            C16489af.m112967b("BannerSignalCommunicationImpl", str);
            if (this.f123945c.size() > 1) {
                C16315c.m112030m().m111984c().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                str = null;
            }
            InterfaceC16556a interfaceC16556a = this.f123949g;
            if (interfaceC16556a != null) {
                interfaceC16556a.mo113296a(true, str);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalCommunicationImpl", "open", th);
        }
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
    public final void unload() {
        close();
    }

    @Override // com.mbridge.msdk.mbsignalcommon.mraid.InterfaceC16621b
    public final void useCustomClose(boolean z2) {
        int i3 = z2 ? 2 : 1;
        try {
            InterfaceC16556a interfaceC16556a = this.f123949g;
            if (interfaceC16556a != null) {
                interfaceC16556a.mo113292a(i3);
            }
        } catch (Throwable th) {
            C16489af.m112968b("BannerSignalCommunicationImpl", "useCustomClose", th);
        }
    }
}
