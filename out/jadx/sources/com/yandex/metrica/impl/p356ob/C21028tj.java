package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tj */
/* JADX INFO: loaded from: classes7.dex */
public class C21028tj {
    @NonNull
    /* JADX INFO: renamed from: a */
    private List<Integer> m133065a(@NonNull JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            int iOptInt = jSONArray.optInt(i3);
            if (iOptInt != 0) {
                arrayList.add(Integer.valueOf(iOptInt));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    void m133066a(@NonNull C21082vj c21082vj, @NonNull C21166ym.a aVar) {
        JSONObject jSONObjectOptJSONObject;
        if (!c21082vj.m133224O() || (jSONObjectOptJSONObject = aVar.optJSONObject("socket")) == null) {
            return;
        }
        C20782kg.p pVar = new C20782kg.p();
        long jOptLong = jSONObjectOptJSONObject.optLong("seconds_to_live");
        long jOptLong2 = jSONObjectOptJSONObject.optLong("first_delay_seconds", pVar.f148038f);
        int iOptInt = jSONObjectOptJSONObject.optInt("launch_delay_seconds", pVar.f148039g);
        long jOptLong3 = jSONObjectOptJSONObject.optLong("open_event_interval_seconds", pVar.f148040h);
        long jOptLong4 = jSONObjectOptJSONObject.optLong("min_failed_request_interval_seconds", pVar.f148041i);
        long jOptLong5 = jSONObjectOptJSONObject.optLong("min_successful_request_interval_seconds", pVar.f148042j);
        long jOptLong6 = jSONObjectOptJSONObject.optLong("open_retry_interval_seconds", pVar.f148043k);
        String strOptString = jSONObjectOptJSONObject.optString("token");
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("ports_https");
        JSONArray jSONArray = new JSONArray();
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = jSONArray;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("ports_http");
        JSONArray jSONArray2 = new JSONArray();
        if (jSONArrayOptJSONArray2 == null) {
            jSONArrayOptJSONArray2 = jSONArray2;
        }
        boolean z2 = jSONArrayOptJSONArray.length() > 0 || jSONArrayOptJSONArray2.length() > 0;
        if (jOptLong <= 0 || TextUtils.isEmpty(strOptString) || !z2) {
            return;
        }
        List<Integer> listM133065a = m133065a(jSONArrayOptJSONArray);
        List<Integer> listM133065a2 = m133065a(jSONArrayOptJSONArray2);
        if (((ArrayList) listM133065a).isEmpty() && ((ArrayList) listM133065a2).isEmpty()) {
            return;
        }
        c21082vj.m133230a(new C19962Ei(jOptLong, strOptString, listM133065a, listM133065a2, jOptLong2, iOptInt, jOptLong3, jOptLong4, jOptLong5, jOptLong6));
    }
}
