package com.mbridge.msdk.newreward.function.command.receiver.concretereceiver;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.json.adapters.mintegral.MintegralAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.net.C16425d;
import com.mbridge.msdk.foundation.same.net.p265e.C16430c;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16752e;
import com.mbridge.msdk.newreward.p288a.C16673e;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.concretereceiver.f */
/* JADX INFO: loaded from: classes11.dex */
public final class C16745f implements InterfaceC16752e {
    /* JADX INFO: renamed from: a */
    public final Object m114079a(Object obj) {
        if (obj == null) {
            return null;
        }
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map == null) {
            return null;
        }
        C16673e c16673e = (C16673e) map.get("adapter_model");
        long jLongValue = ((Long) map.get("last_response_empty_time")).longValue();
        if (c16673e == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        if (TextUtils.isEmpty(c16673e.m113665J()) && c16673e.m113764x() != null && c16673e.m113764x().m114171b() != null) {
            if (System.currentTimeMillis() - jLongValue < c16673e.m113764x().m114171b().m115818a() * 1000) {
                map2.put("error_code", "-1");
                map2.put(NotificationCompat.CATEGORY_MESSAGE, MintegralAdapter.MINTERGRAL_NO_FILL_EXCEPTION_RETURN_EMPTY);
                return map2;
            }
        }
        C16425d c16425dM112584a = C16430c.m112581a().m112584a(c16673e.m113657B(), c16673e.m113663H(), c16673e.m113658C(), c16673e.m113665J(), c16673e.m113738h() + "");
        if (c16425dM112584a != null) {
            try {
                JSONObject jSONObject = new JSONObject(c16425dM112584a.f123207c.toString());
                jSONObject.optInt("status");
                jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
                map2.put("error_code", jSONObject.optInt("status") + "");
                map2.put(NotificationCompat.CATEGORY_MESSAGE, jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE));
            } catch (JSONException e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
        return map2;
    }
}
