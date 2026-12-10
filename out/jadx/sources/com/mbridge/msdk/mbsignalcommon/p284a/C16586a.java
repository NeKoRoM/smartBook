package com.mbridge.msdk.mbsignalcommon.p284a;

import android.content.Context;
import android.util.Base64;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.C16390n;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16337o;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.a.a */
/* JADX INFO: loaded from: classes10.dex */
public class C16586a {

    /* JADX INFO: renamed from: c */
    private static final String f124020c = "a";

    /* JADX INFO: renamed from: a */
    int f124021a = 0;

    /* JADX INFO: renamed from: b */
    int f124022b = 1;

    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.a.a$a */
    /* JADX INFO: loaded from: classes8.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private static C16586a f124023a = new C16586a();
    }

    /* JADX INFO: renamed from: a */
    public static C16586a m113438a() {
        return a.f124023a;
    }

    /* JADX INFO: renamed from: a */
    private void m113439a(int i3, String str, Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i3);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (JSONException e3) {
            C16489af.m112964a(f124020c, e3.getMessage());
        } catch (Throwable th) {
            C16489af.m112964a(f124020c, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113440a(Object obj, String str, JSONArray jSONArray, int i3) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject jSONObjectOptJSONObject5;
        JSONObject jSONObjectOptJSONObject6;
        JSONObject jSONObjectOptJSONObject7;
        JSONObject jSONObjectOptJSONObject8;
        JSONObject jSONObjectOptJSONObject9;
        JSONObject jSONObjectOptJSONObject10;
        JSONObject jSONObjectOptJSONObject11;
        int i4;
        try {
            if (jSONArray == null) {
                m113439a(this.f124022b, "called reporter failed, params empty", obj);
                return;
            }
            int length = jSONArray.length();
            if (length == 0) {
                m113439a(this.f124022b, "called reporter failed, params empty", obj);
                return;
            }
            int i5 = 0;
            if ("reportMessageR".equalsIgnoreCase(str)) {
                StringBuffer stringBuffer = new StringBuffer();
                while (true) {
                    i4 = length - 1;
                    if (i5 >= i4) {
                        break;
                    }
                    JSONObject jSONObjectOptJSONObject12 = jSONArray.optJSONObject(i5);
                    if (jSONObjectOptJSONObject12 != null) {
                        stringBuffer.append(jSONObjectOptJSONObject12.optString(C14170v8.h.f104159W));
                        stringBuffer.append(C14170v8.i.f104242b);
                        stringBuffer.append(jSONObjectOptJSONObject12.opt("value"));
                        stringBuffer.append(C14170v8.i.f104244c);
                    }
                    i5++;
                }
                JSONObject jSONObjectOptJSONObject13 = jSONArray.optJSONObject(i4);
                if (jSONObjectOptJSONObject13 != null) {
                    stringBuffer.append(jSONObjectOptJSONObject13.optString(C14170v8.h.f104159W));
                    stringBuffer.append(C14170v8.i.f104242b);
                    stringBuffer.append(jSONObjectOptJSONObject13.opt("value"));
                }
                C16457d.m112733a().m112755c(stringBuffer.toString());
            } else if ("reportMessageD".equalsIgnoreCase(str)) {
                String string = "";
                String string2 = (length <= 0 || (jSONObjectOptJSONObject11 = jSONArray.optJSONObject(0)) == null) ? "" : jSONObjectOptJSONObject11.getString("value");
                int i6 = (length <= 1 || (jSONObjectOptJSONObject10 = jSONArray.optJSONObject(1)) == null) ? -1 : jSONObjectOptJSONObject10.getInt("value");
                int i7 = (length <= 2 || (jSONObjectOptJSONObject9 = jSONArray.optJSONObject(2)) == null) ? -1 : jSONObjectOptJSONObject9.getInt("value");
                int i8 = (length <= 3 || (jSONObjectOptJSONObject8 = jSONArray.optJSONObject(3)) == null) ? -1 : jSONObjectOptJSONObject8.getInt("value");
                int i9 = (length <= 4 || (jSONObjectOptJSONObject7 = jSONArray.optJSONObject(4)) == null) ? -1 : jSONObjectOptJSONObject7.getInt("value");
                String string3 = (length <= 5 || (jSONObjectOptJSONObject6 = jSONArray.optJSONObject(5)) == null) ? "" : jSONObjectOptJSONObject6.getString("value");
                String string4 = (length <= 6 || (jSONObjectOptJSONObject5 = jSONArray.optJSONObject(6)) == null) ? "" : jSONObjectOptJSONObject5.getString("value");
                int i10 = (length <= 7 || (jSONObjectOptJSONObject4 = jSONArray.optJSONObject(7)) == null) ? -1 : jSONObjectOptJSONObject4.getInt("value");
                String string5 = (length <= 8 || (jSONObjectOptJSONObject3 = jSONArray.optJSONObject(8)) == null) ? "" : jSONObjectOptJSONObject3.getString("value");
                int i11 = (length <= 9 || (jSONObjectOptJSONObject2 = jSONArray.optJSONObject(9)) == null) ? -1 : jSONObjectOptJSONObject2.getInt("value");
                if (length > 10 && (jSONObjectOptJSONObject = jSONArray.optJSONObject(10)) != null) {
                    string = jSONObjectOptJSONObject.getString("value");
                }
                String str2 = string;
                try {
                    Context contextM111984c = C16315c.m112030m().m111984c();
                    if (contextM111984c != null) {
                        C16337o.m112232a(C16329g.m112189a(contextM111984c)).m112234a(new C16390n(string2, i6, i7, i8, i9, string3, string4, i10, string5, i11, str2));
                    }
                } catch (Throwable th) {
                    C16489af.m112964a(f124020c, th.getMessage());
                }
            }
            m113439a(this.f124021a, "called reporter success", obj);
        } catch (Throwable th2) {
            C16489af.m112964a(f124020c, th2.getMessage());
            m113439a(this.f124022b, "exception: " + th2.getMessage(), obj);
        }
    }
}
