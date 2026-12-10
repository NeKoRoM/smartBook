package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.authoritycontroller.AbstractC16312b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C16313c;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16508f;
import com.mbridge.msdk.p229c.C16180g;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.j */
/* JADX INFO: loaded from: classes13.dex */
public final class C16467j {
    /* JADX INFO: renamed from: a */
    public static JSONObject m112835a(Context context, C16180g c16180g) throws Exception {
        JSONObject jSONObject = new JSONObject();
        if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            String strM112912l = C16485ab.m112912l();
            if (!TextUtils.isEmpty(strM112912l)) {
                jSONObject.put(CommonUrlParts.MANUFACTURER, strM112912l);
            }
            int iM112910k = C16485ab.m112910k();
            if (iM112910k != -1) {
                jSONObject.put("sdkint", iM112910k);
            }
            String strM112917n = C16485ab.m112917n(context);
            if (!TextUtils.isEmpty(strM112917n)) {
                jSONObject.put("is24H", strM112917n);
            }
            String strM112920p = C16485ab.m112920p();
            if (!TextUtils.isEmpty(strM112920p)) {
                jSONObject.put("totalram", strM112920p);
            }
            String strM112919o = C16485ab.m112919o(context);
            if (!TextUtils.isEmpty(strM112919o)) {
                jSONObject.put("totalmemory", strM112919o);
            }
            jSONObject.put("adid_limit", C16508f.m113128a() + "");
            jSONObject.put("adid_limit_dev", AbstractC16312b.m112006b() ? "1" : "0");
        }
        if (c16180g.m111325av() == 1 && !TextUtils.isEmpty(C16508f.m113137d()) && C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            jSONObject.put("az_aid_info", C16508f.m113137d());
        }
        return jSONObject;
    }
}
