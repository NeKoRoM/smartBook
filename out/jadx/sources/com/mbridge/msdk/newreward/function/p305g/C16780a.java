package com.mbridge.msdk.newreward.function.p305g;

import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.newreward.function.common.MBridgeSharedPreferenceModel;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.g.a */
/* JADX INFO: loaded from: classes.dex */
public final class C16780a {
    /* JADX INFO: renamed from: a */
    public static C16782c m114199a() {
        C16782c c16782c = new C16782c();
        String string = MBridgeSharedPreferenceModel.getInstance().getString(MBridgeConstans.SP_DYNAMIC_METRICS_REPORT, "");
        if (TextUtils.isEmpty(string)) {
            return c16782c;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            int iOptInt = jSONObject.optInt("version", -1);
            if (iOptInt == -1) {
                return c16782c;
            }
            String strOptString = jSONObject.optString("name", "");
            JSONArray jSONArray = jSONObject.getJSONArray("report");
            C16783d[] c16783dArr = new C16783d[jSONArray.length()];
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                try {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                    if (jSONObject2 != null) {
                        String strOptString2 = jSONObject2.optString(C14170v8.h.f104159W, "");
                        String strOptString3 = jSONObject2.optString("classname", "");
                        String strOptString4 = jSONObject2.optString("method", "");
                        if (!TextUtils.isEmpty(strOptString2)) {
                            c16783dArr[i3] = new C16783d(strOptString3, strOptString4, strOptString2);
                        }
                    }
                } catch (JSONException e3) {
                    if (MBridgeConstans.DEBUG) {
                        e3.printStackTrace();
                    }
                }
            }
            c16782c.m114204a(strOptString);
            c16782c.m114203a(iOptInt);
            c16782c.m114205a(c16783dArr);
            return c16782c;
        } catch (JSONException e4) {
            if (MBridgeConstans.DEBUG) {
                e4.printStackTrace();
            }
        }
    }
}
