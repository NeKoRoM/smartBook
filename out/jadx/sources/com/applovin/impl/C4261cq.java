package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.cq */
/* JADX INFO: loaded from: classes.dex */
public class C4261cq implements InterfaceC4437hh {

    /* JADX INFO: renamed from: a */
    private final List f53745a;

    private C4261cq(List list) {
        this.f53745a = list;
    }

    /* JADX INFO: renamed from: a */
    public static C4261cq m47017a(C4337es c4337es, C4261cq c4261cq, AbstractC4335eq abstractC4335eq, C5018j c5018j) {
        try {
            List listM47019b = c4261cq != null ? c4261cq.m47019b() : new ArrayList();
            Iterator it = c4337es.m47703a("Verification").iterator();
            while (it.hasNext()) {
                C4223bq c4223bqM46720a = C4223bq.m46720a((C4337es) it.next(), abstractC4335eq, c5018j);
                if (c4223bqM46720a != null) {
                    listM47019b.add(c4223bqM46720a);
                }
            }
            return new C4261cq(listM47019b);
        } catch (Throwable th) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52228a("VastAdVerifications", "Error occurred while initializing", th);
            }
            c5018j.m51997D().m49519a("VastAdVerifications", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    static C4261cq m47018a(JSONObject jSONObject, C5018j c5018j) {
        if (jSONObject == null) {
            return null;
        }
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "verifications", new JSONArray());
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            C4223bq c4223bqM46721a = C4223bq.m46721a(JsonUtils.getJSONObject(jSONArray, i3, (JSONObject) null), c5018j);
            if (c4223bqM46721a != null) {
                arrayList.add(c4223bqM46721a);
            }
        }
        return new C4261cq(arrayList);
    }

    @Override // com.applovin.impl.InterfaceC4437hh
    /* JADX INFO: renamed from: a */
    public JSONObject mo46259a() {
        JSONObject jSONObject = new JSONObject();
        if (this.f53745a != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.f53745a.iterator();
            while (it.hasNext()) {
                jSONArray.put(((C4223bq) it.next()).mo46259a());
            }
            JsonUtils.putJsonArray(jSONObject, "verifications", jSONArray);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    public List m47019b() {
        return this.f53745a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4261cq) {
            return this.f53745a.equals(((C4261cq) obj).f53745a);
        }
        return false;
    }

    public int hashCode() {
        return this.f53745a.hashCode();
    }

    public String toString() {
        return "VastAdVerification{verifications='" + this.f53745a + "'}";
    }
}
