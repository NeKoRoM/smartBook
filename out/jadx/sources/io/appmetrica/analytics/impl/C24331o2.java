package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import android.util.Pair;
import com.json.C14170v8;
import com.json.C14207w8;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.o2 */
/* JADX INFO: loaded from: classes8.dex */
public final class C24331o2 {
    /* JADX INFO: renamed from: a */
    public static void m145601a(C24085el c24085el, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C14207w8.ATTRIBUTION);
        if (jSONObjectOptJSONObject != null) {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("deeplink_conditions");
            if (jSONArrayOptJSONArray != null) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i3);
                    String strOptString = jSONObjectOptJSONObject2.optString(C14170v8.h.f104159W, null);
                    if (!TextUtils.isEmpty(strOptString)) {
                        String strOptString2 = jSONObjectOptJSONObject2.optString("value", null);
                        arrayList.add(new Pair(strOptString, strOptString2 != null ? new C24253l2(strOptString2) : null));
                    }
                }
            }
            c24085el.f164746t = new C24279m2(arrayList);
        }
    }
}
