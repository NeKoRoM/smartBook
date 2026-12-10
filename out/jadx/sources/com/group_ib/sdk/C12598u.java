package com.group_ib.sdk;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.u */
/* JADX INFO: loaded from: classes5.dex */
public final class C12598u {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f94454a = new LinkedHashMap();

    /* JADX INFO: renamed from: b */
    public int f94455b = 0;

    /* JADX INFO: renamed from: a */
    public static JSONArray m89159a(LinkedHashMap linkedHashMap) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((LinkedList) ((Map.Entry) it.next()).getValue()).iterator();
            while (it2.hasNext()) {
                jSONArray.put(((C12582q) it2.next()).mo89022b());
            }
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: b */
    public final JSONObject m89160b() {
        if (this.f94455b == 0) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (C12570n c12570n : this.f94454a.keySet()) {
                jSONArray.put(new JSONObject().put("page", c12570n.f94320b).put("element", c12570n.m89074a()).put("data", m89159a((LinkedHashMap) this.f94454a.get(c12570n))));
            }
            return new JSONObject().put("version", "3.1.0").put("data", new JSONArray().put(new JSONObject().put("activity", jSONArray)));
        } catch (Exception e3) {
            C12572n1.m89095i("ActivityEvents", "failed to stringify activity events", e3);
            return null;
        }
    }
}
