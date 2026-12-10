package com.mbridge.msdk.video.p315bt.p316a;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbsignalcommon.p284a.C16586a;
import com.mbridge.msdk.mbsignalcommon.windvane.C16633g;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.video.bt.a.c */
/* JADX INFO: loaded from: classes10.dex */
public final class C17199c {

    /* JADX INFO: renamed from: a */
    int f125796a;

    /* JADX INFO: renamed from: b */
    int f125797b;

    /* JADX INFO: renamed from: c */
    private String f125798c;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.bt.a.c$a */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private static C17199c f125799a = new C17199c();
    }

    private C17199c() {
        this.f125798c = "handlerNativeResult";
        this.f125796a = 0;
        this.f125797b = 1;
    }

    /* JADX INFO: renamed from: a */
    public static C17199c m114943a() {
        return a.f125799a;
    }

    /* JADX INFO: renamed from: a */
    private void m114944a(int i3, String str, Object obj) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i3);
            jSONObject.put(PglCryptUtils.KEY_MESSAGE, str);
            C16633g.m113557a().m113560a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (JSONException e3) {
            C16489af.m112964a("HandlerH5MessageManager", e3.getMessage());
        } catch (Throwable th) {
            C16489af.m112964a("HandlerH5MessageManager", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114945a(Object obj, JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (!TextUtils.isEmpty(jSONObject.toString())) {
                    String strOptString = jSONObject.optString("uniqueIdentifier");
                    String strOptString2 = jSONObject.optString("name");
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("parameters");
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("result");
                        int iOptInt = 0;
                        if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(jSONObjectOptJSONObject.toString())) {
                            iOptInt = jSONObjectOptJSONObject.optInt("type", 0);
                        }
                        m114944a(this.f125796a, "receivedMessage", obj);
                        if (strOptString.equalsIgnoreCase("reporter")) {
                            C16586a.m113438a().m113440a(obj, strOptString2, jSONArrayOptJSONArray, iOptInt);
                            return;
                        } else {
                            if (strOptString.equalsIgnoreCase("MediaPlayer")) {
                                C17198b unused = C17198b.a.f125795a;
                                return;
                            }
                            return;
                        }
                    }
                    m114944a(this.f125797b, "module or method is null", obj);
                    return;
                }
            } catch (Exception e3) {
                C16489af.m112964a("HandlerH5MessageManager", e3.getMessage());
                m114944a(this.f125797b, e3.getMessage(), obj);
                return;
            } catch (Throwable th) {
                C16489af.m112964a("HandlerH5MessageManager", th.getMessage());
                m114944a(this.f125797b, th.getMessage(), obj);
                return;
            }
        }
        m114944a(this.f125797b, "params is null", obj);
    }
}
