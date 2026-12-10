package com.mbridge.msdk.mbsignalcommon.communication;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.C16383g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16332j;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.p254a.C16395b;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.communication.d */
/* JADX INFO: loaded from: classes10.dex */
public class C16618d {

    /* JADX INFO: renamed from: a */
    public static final String f124101a = "d";

    /* JADX INFO: renamed from: b */
    public static int f124102b = 0;

    /* JADX INFO: renamed from: c */
    public static int f124103c = 1;

    /* JADX INFO: renamed from: a */
    public static String m113513a(float f3, float f4) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(C16393a.f123084h, C16494ak.m113043b(C16315c.m112030m().m111984c(), f3));
            jSONObject2.put(C16393a.f123085i, C16494ak.m113043b(C16315c.m112030m().m111984c(), f4));
            jSONObject2.put(C16393a.f123089m, 0);
            jSONObject2.put(C16393a.f123087k, C16315c.m112030m().m111984c().getResources().getConfiguration().orientation);
            jSONObject2.put(C16393a.f123088l, C16494ak.m113059d(C16315c.m112030m().m111984c()));
            jSONObject.put(C16393a.f123086j, jSONObject2);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m113514a(int i3) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i3);
            String string = jSONObject.toString();
            return !TextUtils.isEmpty(string) ? Base64.encodeToString(string.getBytes(), 2) : "";
        } catch (Throwable unused) {
            C16489af.m112967b(f124101a, "code to string is error");
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m113515a(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f124103c);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
            jSONObject.put("data", new JSONObject());
            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e3) {
            C16489af.m112964a(f124101a, e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m113516a(Object obj, JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                m113515a(obj, "data is empty");
                return;
            }
            final CampaignEx campaignWithBackData = CampaignEx.parseCampaignWithBackData(jSONObjectOptJSONObject);
            if (campaignWithBackData == null) {
                m113515a(obj, "data camapign is empty");
                return;
            }
            new Thread(new Runnable() { // from class: com.mbridge.msdk.mbsignalcommon.communication.d.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C16332j c16332jM112201a = C16332j.m112201a(C16329g.m112189a(C16315c.m112030m().m111984c()));
                        if (c16332jM112201a != null) {
                            if (c16332jM112201a.m112206b(campaignWithBackData.getId())) {
                                c16332jM112201a.m112205a(campaignWithBackData.getId());
                            } else {
                                C16383g c16383g = new C16383g();
                                c16383g.m112316a(campaignWithBackData.getId());
                                c16383g.m112318b(campaignWithBackData.getFca());
                                c16383g.m112320c(campaignWithBackData.getFcb());
                                c16383g.m112314a(0);
                                c16383g.m112322d(1);
                                c16383g.m112315a(System.currentTimeMillis());
                                c16332jM112201a.m112204a(c16383g);
                            }
                        }
                        C16618d.m113517a(campaignWithBackData.getCampaignUnitId(), campaignWithBackData);
                    } catch (Throwable th) {
                        C16489af.m112968b(C16618d.f124101a, th.getMessage(), th);
                    }
                }
            }).start();
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", f124102b);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("id", "");
                jSONObject2.put("data", jSONObject3);
                C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
            } catch (Exception e3) {
                m113515a(obj, e3.getMessage());
                C16489af.m112964a(f124101a, e3.getMessage());
            }
        } catch (Throwable th) {
            m113515a(obj, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m113517a(String str, CampaignEx campaignEx) {
        if (C16395b.f123107b == null || TextUtils.isEmpty(campaignEx.getId())) {
            return;
        }
        C16395b.m112477a(str, campaignEx, "banner");
    }
}
