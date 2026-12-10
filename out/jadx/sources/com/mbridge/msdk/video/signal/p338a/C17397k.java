package com.mbridge.msdk.video.signal.p338a;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.C16316d;
import com.mbridge.msdk.foundation.entity.C16390n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16337o;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16497an;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.scheme.applet.AppletModelManager;
import com.mbridge.msdk.scheme.applet.AppletsModel;
import com.mbridge.msdk.video.signal.InterfaceC17386a;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.video.signal.a.k */
/* JADX INFO: loaded from: classes12.dex */
public final class C17397k extends C17398l {

    /* JADX INFO: renamed from: p */
    private Activity f126709p;

    /* JADX INFO: renamed from: q */
    private String f126710q;

    /* JADX INFO: renamed from: r */
    private String f126711r;

    /* JADX INFO: renamed from: t */
    private CampaignEx f126713t;

    /* JADX INFO: renamed from: u */
    private List<CampaignEx> f126714u;

    /* JADX INFO: renamed from: v */
    private int f126715v;

    /* JADX INFO: renamed from: s */
    private int f126712s = 0;

    /* JADX INFO: renamed from: w */
    private String f126716w = "";

    /* JADX INFO: renamed from: x */
    private String f126717x = "";

    /* JADX INFO: renamed from: y */
    private boolean f126718y = false;

    /* JADX INFO: renamed from: z */
    private boolean f126719z = false;

    public C17397k(Activity activity, CampaignEx campaignEx) {
        this.f126709p = activity;
        this.f126713t = campaignEx;
    }

    public C17397k(Activity activity, CampaignEx campaignEx, List<CampaignEx> list) {
        this.f126709p = activity;
        this.f126713t = campaignEx;
        this.f126714u = list;
    }

    /* JADX INFO: renamed from: A */
    private JSONObject m115568A() {
        JSONObject jSONObject = new JSONObject();
        C17519c c17519c = this.f126695k;
        return c17519c != null ? c17519c.m115815E() : jSONObject;
    }

    /* JADX INFO: renamed from: B */
    private JSONObject m115569B() {
        JSONObject jSONObject = new JSONObject();
        C17517a c17517aM115791b = C17518b.m115780a().m115791b();
        return c17517aM115791b != null ? c17517aM115791b.m115779k() : jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private CampaignEx m115571a(String str, CampaignEx campaignEx) {
        String strValueOf;
        String strValueOf2;
        if (TextUtils.isEmpty(str)) {
            return campaignEx;
        }
        if (TextUtils.isEmpty(str) && campaignEx == null) {
            return null;
        }
        if (str.contains("notice")) {
            try {
                JSONObject jSONObjectCampaignToJsonObject = CampaignEx.campaignToJsonObject(campaignEx);
                JSONObject jSONObject = new JSONObject(str);
                try {
                    if (!jSONObject.has(CampaignEx.JSON_KEY_DEEP_LINK_URL)) {
                        jSONObjectCampaignToJsonObject.put(CampaignEx.JSON_KEY_DEEP_LINK_URL, "");
                    }
                } catch (Exception unused) {
                }
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObjectCampaignToJsonObject.put(next, jSONObject.getString(next));
                }
                CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(jSONObjectCampaignToJsonObject);
                m115572a(jSONObjectCampaignToJsonObject, campaignWithBackData);
                return campaignWithBackData;
            } catch (JSONException e3) {
                e3.printStackTrace();
                return campaignEx;
            }
        }
        try {
            JSONObject jSONObjectCampaignToJsonObject2 = CampaignEx.campaignToJsonObject(campaignEx);
            CampaignEx campaignWithBackData2 = CampaignEx.parseCampaignWithBackData(jSONObjectCampaignToJsonObject2);
            if (campaignWithBackData2 == null) {
                campaignWithBackData2 = campaignEx;
            }
            if (!TextUtils.isEmpty(str)) {
                m115572a(jSONObjectCampaignToJsonObject2, campaignWithBackData2);
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject(C16393a.f123086j);
                if (jSONObjectOptJSONObject != null) {
                    strValueOf = String.valueOf(C16494ak.m113019a(this.f126709p, Integer.valueOf(jSONObjectOptJSONObject.getString(C16393a.f123084h)).intValue()));
                    strValueOf2 = String.valueOf(C16494ak.m113019a(this.f126709p, Integer.valueOf(jSONObjectOptJSONObject.getString(C16393a.f123085i)).intValue()));
                } else {
                    strValueOf = "-999";
                    strValueOf2 = "-999";
                }
                campaignWithBackData2.setClickURL(C16191c.m111601a(campaignWithBackData2.getClickURL(), strValueOf, strValueOf2));
                String noticeUrl = campaignWithBackData2.getNoticeUrl();
                if (jSONObjectOptJSONObject != null) {
                    Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
                    StringBuilder sb = new StringBuilder();
                    while (itKeys2.hasNext()) {
                        sb.append(C14170v8.i.f104244c);
                        String next2 = itKeys2.next();
                        String strOptString = jSONObjectOptJSONObject.optString(next2);
                        if (C16393a.f123084h.equals(next2) || C16393a.f123085i.equals(next2)) {
                            strOptString = String.valueOf(C16494ak.m113019a(this.f126709p, Integer.valueOf(strOptString).intValue()));
                        }
                        sb.append(next2);
                        sb.append(C14170v8.i.f104242b);
                        sb.append(strOptString);
                    }
                    campaignWithBackData2.setNoticeUrl(noticeUrl + ((Object) sb));
                }
            }
            return campaignWithBackData2;
        } catch (JSONException e4) {
            e4.printStackTrace();
            return campaignEx;
        } catch (Throwable th) {
            th.printStackTrace();
            return campaignEx;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m115572a(JSONObject jSONObject, CampaignEx campaignEx) {
        try {
            String strOptString = jSONObject.optString(CampaignEx.JSON_KEY_CAMPAIGN_UNITID);
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            campaignEx.setCampaignUnitId(strOptString);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m115574b(JSONObject jSONObject) {
        try {
            Context contextM111984c = C16315c.m112030m().m111984c();
            String string = C16497an.m113093a(contextM111984c, "MBridge_ConfirmTitle" + this.f126694j, "").toString();
            String string2 = C16497an.m113093a(contextM111984c, "MBridge_ConfirmContent" + this.f126694j, "").toString();
            String string3 = C16497an.m113093a(contextM111984c, "MBridge_CancelText" + this.f126694j, "").toString();
            String string4 = C16497an.m113093a(contextM111984c, "MBridge_ConfirmText" + this.f126694j, "").toString();
            if (!TextUtils.isEmpty(string)) {
                jSONObject.put("confirm_title", string);
            }
            if (!TextUtils.isEmpty(string2)) {
                jSONObject.put("confirm_description", string2);
            }
            if (!TextUtils.isEmpty(string3)) {
                jSONObject.put("confirm_t", string3);
            }
            if (!TextUtils.isEmpty(string4)) {
                jSONObject.put("confirm_c_play", string4);
            }
            if (TextUtils.isEmpty(string4)) {
                return;
            }
            jSONObject.put("confirm_c_rv", string4);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m115575b(CampaignEx campaignEx) {
        C16180g c16180gM111490b;
        try {
            String strM111997k = C16315c.m112030m().m111997k();
            long jM111307ad = (TextUtils.isEmpty(strM111997k) || (c16180gM111490b = C16181h.m111482a().m111490b(strM111997k)) == null) ? 0L : c16180gM111490b.m111307ad() * 1000;
            C17517a c17517aM115791b = C17518b.m115780a().m115791b();
            long jM115774f = c17517aM115791b != null ? c17517aM115791b.m115774f() : 0L;
            if (campaignEx != null) {
                return campaignEx.isSpareOffer(jM115774f, jM111307ad);
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: s */
    private String m115576s() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.f126694j);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("instanceId", this.f126716w);
            jSONObject2.put("rootViewInstanceId", this.f126717x);
            jSONObject2.put("isRootTemplateWebView", this.f126718y);
            jSONObject.put("sdk_info", "MAL_16.8.61,3.0.1");
            jSONObject2.put("playVideoMute", this.f126698n);
            jSONObject.put("sdkSetting", jSONObject2);
            m115595a(jSONObject);
            JSONArray jSONArray = new JSONArray();
            List<CampaignEx> list = this.f126714u;
            if (list == null || list.size() <= 0) {
                jSONArray.put(CampaignEx.campaignToJsonObject(this.f126713t));
            } else {
                for (CampaignEx campaignEx : this.f126714u) {
                    jSONArray.put(CampaignEx.campaignToJsonObject(campaignEx, campaignEx.isReady(), m115575b(campaignEx)));
                }
            }
            jSONObject.put("campaignList", jSONArray);
            jSONObject.put("unitSetting", m115568A());
            String strM111500g = C16181h.m111482a().m111500g(C16315c.m112030m().m111997k());
            if (!TextUtils.isEmpty(strM111500g)) {
                JSONObject jSONObject3 = new JSONObject(strM111500g);
                m115574b(jSONObject3);
                String strM111493c = C16181h.m111482a().m111493c(this.f126694j);
                if (!TextUtils.isEmpty(strM111493c)) {
                    jSONObject3.put("ivreward", new JSONObject(strM111493c));
                }
                jSONObject.put("appSetting", jSONObject3);
            }
            jSONObject.put("rewardSetting", m115569B());
            if (!TextUtils.isEmpty(this.f126694j)) {
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.f126694j);
            }
            jSONObject.put("rw_plus", this.f126719z ? "1" : "0");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: t */
    private JSONObject m115577t() {
        JSONObject jSONObject = new JSONObject();
        m115595a(jSONObject);
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("playVideoMute", this.f126698n);
            jSONObject.put("sdkSetting", jSONObject2);
            m115595a(jSONObject);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(CampaignEx.campaignToJsonObject(this.f126713t));
            jSONObject.put("campaignList", jSONArray);
            jSONObject.put("unitSetting", m115568A());
            String strM111500g = C16181h.m111482a().m111500g(C16315c.m112030m().m111997k());
            if (!TextUtils.isEmpty(strM111500g)) {
                JSONObject jSONObject3 = new JSONObject(strM111500g);
                m115574b(jSONObject3);
                String strM111493c = C16181h.m111482a().m111493c(this.f126694j);
                if (!TextUtils.isEmpty(strM111493c)) {
                    jSONObject3.put("ivreward", strM111493c);
                }
                jSONObject.put("appSetting", jSONObject3.toString());
            }
            jSONObject.put("rewardSetting", m115569B());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: u */
    private JSONObject m115578u() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_info", "MAL_16.8.61,3.0.1");
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: v */
    private JSONObject m115579v() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.f126694j)) {
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.f126694j);
            }
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: w */
    private JSONObject m115580w() {
        JSONObject jSONObject = new JSONObject();
        try {
            String strM111500g = C16181h.m111482a().m111500g(C16315c.m112030m().m111997k());
            if (!TextUtils.isEmpty(strM111500g)) {
                jSONObject.put("appSetting", new JSONObject(strM111500g));
            }
        } catch (JSONException e3) {
            e3.printStackTrace();
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: x */
    private JSONObject m115581x() {
        JSONObject jSONObject = new JSONObject();
        try {
            C17519c c17519c = this.f126695k;
            if (c17519c != null) {
                jSONObject.put("unitSetting", c17519c.m115815E());
            }
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: y */
    private JSONObject m115582y() {
        JSONObject jSONObject = new JSONObject();
        try {
            m115595a(jSONObject);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: z */
    private JSONObject m115583z() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("playVideoMute", this.f126698n);
            jSONObject2.put("instanceId", this.f126716w);
            jSONObject.put("sdkSetting", jSONObject2);
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        return jSONObject;
    }

    @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a, com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: a */
    public final void mo115516a(int i3, String str) {
        super.mo115516a(i3, str);
        if (i3 != 2) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            final String strOptString = jSONObject.optString(NotificationCompat.CATEGORY_EVENT, NotificationCompat.CATEGORY_EVENT);
            final String strOptString2 = jSONObject.optString("template", "-1");
            final String strOptString3 = jSONObject.optString(TtmlNode.TAG_LAYOUT, "-1");
            final String strOptString4 = jSONObject.optString(MBridgeConstans.PROPERTIES_UNIT_ID, this.f126694j);
            final int iM112914m = C16485ab.m112914m(this.f126709p.getApplication());
            Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.video.signal.a.k.1
                @Override // java.lang.Runnable
                public final void run() {
                    C16337o.m112232a(C16329g.m112189a(C17397k.this.f126709p.getApplication())).m112234a(new C16390n("2000039", strOptString, strOptString2, strOptString3, strOptString4, C17397k.this.f126713t.getId(), iM112914m, C16485ab.m112890a(C17397k.this.f126709p.getApplication(), iM112914m)));
                }
            };
            C16316d.m112031a();
            C16416a.m112553b().execute(runnable);
        } catch (Throwable th) {
            C16489af.m112968b("DefaultJSCommon", th.getMessage(), th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a, com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: a */
    public final void mo115517a(Activity activity) {
        this.f126709p = activity;
    }

    /* JADX INFO: renamed from: a */
    public final void m115584a(CampaignEx campaignEx) {
        this.f126713t = campaignEx;
    }

    /* JADX INFO: renamed from: a */
    public final void m115585a(List<CampaignEx> list) {
        this.f126714u = list;
    }

    @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a, com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: b */
    public final void mo115526b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f126711r = str;
    }

    @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a, com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: c */
    public final String mo115529c() {
        this.f126697m.mo115025a();
        this.f126685a = true;
        if (TextUtils.isEmpty(this.f126710q)) {
            this.f126710q = m115576s();
        } else {
            this.f126710q = C16494ak.m113047b(this.f126710q, "tun", C16485ab.m112922q() + "");
        }
        return this.f126710q;
    }

    /* JADX INFO: renamed from: c */
    public final void m115586c(String str) {
        this.f126716w = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m115587c(boolean z2) {
        this.f126718y = z2;
    }

    @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a, com.mbridge.msdk.video.signal.InterfaceC17500e
    public final void click(int i3, String str) {
        AppletsModel appletsModel;
        List<CampaignEx> list;
        int iM115852p;
        List<CampaignEx> list2;
        super.click(i3, str);
        CampaignEx campaignEx = this.f126713t;
        if (campaignEx != null && campaignEx.getDynamicTempCode() == 5 && this.f126713t != null && (list2 = this.f126714u) != null && list2.size() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("camp_position")) {
                    this.f126713t = this.f126714u.get(jSONObject.getInt("camp_position"));
                }
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
        try {
            if (i3 != 1) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        return;
                    }
                    this.f126697m.mo115027a(true);
                    return;
                }
                CampaignEx campaignEx2 = this.f126713t;
                if (campaignEx2 == null || campaignEx2.getCbd() <= -2) {
                    C17519c c17519c = this.f126695k;
                    iM115852p = c17519c != null ? c17519c.m115852p() : 1;
                } else {
                    iM115852p = this.f126713t.getCbd();
                }
                if (iM115852p == -1) {
                    mo115521a(new AbstractC17387a.b(this, this.f126697m));
                }
                this.f126712s = i3;
                click(1, str);
                return;
            }
            if (this.f126713t == null && (list = this.f126714u) != null && list.size() > 0) {
                this.f126713t = this.f126714u.get(0);
            }
            CampaignEx campaignEx3 = this.f126713t;
            if (campaignEx3 == null) {
                return;
            }
            CampaignEx campaignExM115571a = m115571a(str, campaignEx3);
            if (this.f126712s != 3) {
                this.f126712s = i3;
            }
            try {
                int i4 = this.f126712s;
                if (i4 == 3) {
                    campaignExM115571a.setClickTempSource(2);
                    if (campaignExM115571a.getTriggerClickSource() == 0) {
                        campaignExM115571a.setTriggerClickSource(2);
                    }
                } else if (i4 == 1 && campaignExM115571a.getClickTempSource() != 2) {
                    campaignExM115571a.setClickTempSource(1);
                }
            } catch (Exception e4) {
                C16489af.m112967b("DefaultJSCommon", e4.getMessage());
            }
            if (campaignExM115571a != null && (appletsModel = AppletModelManager.getInstance().get(campaignExM115571a)) != null) {
                appletsModel.setUserClick(true);
                AppletModelManager.getInstance().replace(appletsModel, campaignExM115571a);
            }
            m115594a(campaignExM115571a, this.f126709p);
        } catch (Throwable th) {
            C16489af.m112968b("DefaultJSCommon", th.getMessage(), th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a, com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: d */
    public final void mo115531d() {
        super.mo115531d();
        try {
            Activity activity = this.f126709p;
            if (activity != null) {
                activity.finish();
            }
        } catch (Throwable th) {
            C16489af.m112968b("DefaultJSCommon", th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m115588d(String str) {
        this.f126717x = str;
    }

    /* JADX INFO: renamed from: d */
    public final void m115589d(boolean z2) {
        this.f126719z = z2;
    }

    @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a, com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: f */
    public final void mo115535f() {
        super.mo115535f();
        InterfaceC17386a.a aVar = this.f126697m;
        if (aVar != null) {
            aVar.mo115028b();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a, com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: g */
    public final String mo115538g(int i3) {
        switch (i3) {
            case 1:
                return m115578u().toString();
            case 2:
                return m115579v().toString();
            case 3:
                return m115580w().toString();
            case 4:
                return m115581x().toString();
            case 5:
                return m115582y().toString();
            case 6:
                return m115583z().toString();
            default:
                return m115577t().toString();
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a, com.mbridge.msdk.video.signal.InterfaceC17500e
    public final void handlerH5Exception(int i3, String str) {
        super.handlerH5Exception(i3, str);
        try {
            this.f126697m.mo115026a(i3, str);
        } catch (Throwable th) {
            C16489af.m112968b("DefaultJSCommon", th.getMessage(), th);
        }
    }

    @Override // com.mbridge.msdk.video.signal.p338a.AbstractC17387a, com.mbridge.msdk.video.signal.InterfaceC17386a
    /* JADX INFO: renamed from: i */
    public final String mo115541i() {
        C16489af.m112964a("DefaultJSCommon", "getNotchArea");
        return this.f126711r;
    }

    /* JADX INFO: renamed from: i */
    public final void m115590i(int i3) {
        this.f126715v = i3;
    }

    /* JADX INFO: renamed from: q */
    public final void m115591q() {
        this.f126710q = "";
    }

    /* JADX INFO: renamed from: r */
    public final int m115592r() {
        return this.f126715v;
    }
}
