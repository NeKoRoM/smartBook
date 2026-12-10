package com.json;

import com.json.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.gj */
/* JADX INFO: loaded from: classes.dex */
class C13518gj extends AbstractC13417e {

    /* JADX INFO: renamed from: i */
    private final String f100388i = "https://o-sdk.mediation.unity3d.com/mediation?adUnit=2";

    /* JADX INFO: renamed from: j */
    private final String f100389j = "super.dwh.mediation_events";

    /* JADX INFO: renamed from: k */
    private final String f100390k = C13832nb.f102275Q;

    /* JADX INFO: renamed from: l */
    private final String f100391l = "data";

    C13518gj(int i3) {
        this.f99957g = i3;
    }

    @Override // com.json.AbstractC13417e
    /* JADX INFO: renamed from: a */
    public String mo94340a() {
        return "https://o-sdk.mediation.unity3d.com/mediation?adUnit=2";
    }

    @Override // com.json.AbstractC13417e
    /* JADX INFO: renamed from: a */
    public String mo94341a(ArrayList<C13657kb> arrayList, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        this.f99956f = jSONObject;
        try {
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
            jSONObject2.put(C13832nb.f102275Q, "super.dwh.mediation_events");
            jSONObject2.put("data", m94342a(jSONArray));
            return jSONObject2.toString();
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return "";
        }
    }

    @Override // com.json.AbstractC13417e
    /* JADX INFO: renamed from: c */
    public String mo94346c() {
        return "ironbeast";
    }
}
