package com.json;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.nn */
/* JADX INFO: loaded from: classes6.dex */
class C13844nn extends AbstractC13417e {

    /* JADX INFO: renamed from: i */
    private final String f102335i = C13332bo.f99435a;

    C13844nn(int i3) {
        this.f99957g = i3;
    }

    @Override // com.json.AbstractC13417e
    /* JADX INFO: renamed from: a */
    public String mo94340a() {
        return C13332bo.f99435a;
    }

    @Override // com.json.AbstractC13417e
    /* JADX INFO: renamed from: a */
    public String mo94341a(ArrayList<C13657kb> arrayList, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        this.f99956f = jSONObject;
        JSONArray jSONArray = new JSONArray();
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<C13657kb> it = arrayList.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectM94343a = m94343a(it.next());
                if (jSONObjectM94343a != null) {
                    jSONArray.put(jSONObjectM94343a);
                }
            }
        }
        return m94342a(jSONArray);
    }

    @Override // com.json.AbstractC13417e
    /* JADX INFO: renamed from: c */
    public String mo94346c() {
        return "outcome";
    }
}
