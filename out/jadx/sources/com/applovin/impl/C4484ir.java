package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.json.C13633jo;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.ir */
/* JADX INFO: loaded from: classes12.dex */
public class C4484ir {

    /* JADX INFO: renamed from: a */
    private final C4469ic f55299a;

    /* JADX INFO: renamed from: b */
    private final C4249cg f55300b;

    /* JADX INFO: renamed from: c */
    private final List f55301c;

    public C4484ir(JSONObject jSONObject, MaxAdFormat maxAdFormat, C4507je c4507je, C5018j c5018j) {
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "bidder_placement", (JSONObject) null);
        if (jSONObject2 != null) {
            this.f55300b = new C4249cg(jSONObject2, c5018j);
        } else {
            this.f55300b = null;
        }
        this.f55299a = new C4469ic(JsonUtils.getString(jSONObject, "name", ""), JsonUtils.getString(jSONObject, "display_name", ""), jSONObject2 != null, c4507je);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, C13633jo.f100854c, new JSONArray());
        this.f55301c = new ArrayList(jSONArray.length());
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONArray, i3, (JSONObject) null);
            if (jSONObject3 != null) {
                this.f55301c.add(new C4249cg(jSONObject3, c5018j));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public C4249cg m48875a() {
        return this.f55300b;
    }

    /* JADX INFO: renamed from: b */
    public C4469ic m48876b() {
        return this.f55299a;
    }

    /* JADX INFO: renamed from: c */
    public List m48877c() {
        return this.f55301c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m48878d() {
        return this.f55300b != null;
    }
}
