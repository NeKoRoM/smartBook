package com.yandex.metrica.impl.p356ob;

import android.util.Pair;
import androidx.annotation.NonNull;
import com.json.C13977r8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qj */
/* JADX INFO: loaded from: classes11.dex */
public class C20947qj {

    /* JADX INFO: renamed from: a */
    private static final Map<String, C19887Bi.a> f148515a = Collections.unmodifiableMap(new a());

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qj$a */
    /* JADX INFO: loaded from: classes9.dex */
    class a extends HashMap<String, C19887Bi.a> {
        a() {
            put(C13977r8.f102826b, C19887Bi.a.WIFI);
            put("cell", C19887Bi.a.CELL);
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C19887Bi m132824a(@NonNull JSONObject jSONObject) throws JSONException {
        int i3;
        JSONObject jSONObject2 = jSONObject.getJSONObject("headers");
        ArrayList arrayList = new ArrayList(jSONObject2.length());
        Iterator<String> itKeys = jSONObject2.keys();
        while (true) {
            i3 = 0;
            if (!itKeys.hasNext()) {
                break;
            }
            String next = itKeys.next();
            JSONArray jSONArray = jSONObject2.getJSONArray(next);
            while (i3 < jSONArray.length()) {
                arrayList.add(new Pair(next, jSONArray.getString(i3)));
                i3++;
            }
        }
        String strM133499e = C21166ym.m133499e(jSONObject, "id");
        String strM133499e2 = C21166ym.m133499e(jSONObject, "url");
        String strM133499e3 = C21166ym.m133499e(jSONObject, "method");
        Long lValueOf = Long.valueOf(jSONObject.getLong("delay_seconds"));
        ArrayList arrayList2 = new ArrayList();
        if (jSONObject.has("accept_network_types")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("accept_network_types");
            while (i3 < jSONArray2.length()) {
                arrayList2.add(f148515a.get(jSONArray2.getString(i3)));
                i3++;
            }
        }
        return new C19887Bi(strM133499e, strM133499e2, strM133499e3, arrayList, lValueOf, arrayList2);
    }

    /* JADX INFO: renamed from: a */
    void m132825a(@NonNull C21082vj c21082vj, @NonNull C21166ym.a aVar) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject = aVar.optJSONObject("requests");
        if (jSONObjectOptJSONObject == null || !jSONObjectOptJSONObject.has("list") || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("list")) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(jSONArrayOptJSONArray.length());
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            try {
                arrayList.add(m132824a(jSONArrayOptJSONArray.getJSONObject(i3)));
            } catch (Throwable unused) {
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        c21082vj.m133270g(arrayList);
    }
}
