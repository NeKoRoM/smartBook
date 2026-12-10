package com.yandex.metrica.impl.p356ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jj */
/* JADX INFO: loaded from: classes14.dex */
public class C20758jj {

    /* JADX INFO: renamed from: a */
    private static final Set<String> f147754a;

    static {
        HashSet hashSet = new HashSet();
        f147754a = hashSet;
        hashSet.add("get_ad");
        hashSet.add("report");
        hashSet.add("report_ad");
        hashSet.add("location");
        hashSet.add("startup");
        hashSet.add("diagnostic");
        hashSet.add("mediascope");
    }

    /* JADX INFO: renamed from: a */
    private List<String> m132377a(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
            if (jSONObjectOptJSONObject != null) {
                return C21166ym.m133487b(jSONObjectOptJSONObject.getJSONArray("urls"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    void m132378a(@NonNull C21082vj c21082vj, @NonNull C21166ym.a aVar) {
        String string;
        List<String> listM132377a;
        String string2 = "";
        try {
            Object jSONObject = new JSONObject();
            try {
                jSONObject = aVar.get("query_hosts");
            } catch (Throwable unused) {
            }
            JSONObject jSONObjectOptJSONObject = ((JSONObject) jSONObject).optJSONObject("list");
            if (jSONObjectOptJSONObject != null) {
                try {
                    string = jSONObjectOptJSONObject.getJSONObject("get_ad").getJSONArray("urls").getString(0);
                } catch (Throwable unused2) {
                    string = "";
                }
                if (!TextUtils.isEmpty(string)) {
                    c21082vj.m133266f(string);
                }
                List<String> listM132377a2 = m132377a(jSONObjectOptJSONObject, "report");
                if (!C20345U2.m131423b(listM132377a2)) {
                    c21082vj.m133267f(listM132377a2);
                }
                try {
                    string2 = jSONObjectOptJSONObject.getJSONObject("report_ad").getJSONArray("urls").getString(0);
                } catch (Throwable unused3) {
                }
                if (!TextUtils.isEmpty(string2)) {
                    c21082vj.m133269g(string2);
                }
                List<String> listM132377a3 = m132377a(jSONObjectOptJSONObject, "location");
                if (!C20345U2.m131423b(listM132377a3)) {
                    c21082vj.m133258c(listM132377a3);
                }
                List<String> listM132377a4 = m132377a(jSONObjectOptJSONObject, "startup");
                if (!C20345U2.m131423b(listM132377a4)) {
                    c21082vj.m133273h(listM132377a4);
                }
                List<String> listM132377a5 = m132377a(jSONObjectOptJSONObject, "diagnostic");
                if (!C20345U2.m131423b(listM132377a5)) {
                    c21082vj.m133248a(listM132377a5);
                }
                List<String> listM132377a6 = m132377a(jSONObjectOptJSONObject, "mediascope");
                if (!C20345U2.m131423b(listM132377a6)) {
                    c21082vj.m133264e(listM132377a6);
                }
                HashMap map = new HashMap();
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!f147754a.contains(next) && (listM132377a = m132377a(jSONObjectOptJSONObject, next)) != null) {
                        map.put(next, listM132377a);
                    }
                }
                c21082vj.m133249a(map);
            }
        } catch (Throwable unused4) {
        }
    }
}
