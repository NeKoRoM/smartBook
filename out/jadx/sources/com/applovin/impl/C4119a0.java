package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.json.mediationsdk.C13748d;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.a0 */
/* JADX INFO: loaded from: classes4.dex */
public class C4119a0 {

    /* JADX INFO: renamed from: a */
    private final String f52796a;

    /* JADX INFO: renamed from: b */
    private final String f52797b;

    /* JADX INFO: renamed from: c */
    private final C4557kr f52798c;

    /* JADX INFO: renamed from: d */
    private final List f52799d;

    /* JADX INFO: renamed from: e */
    private final List f52800e;

    /* JADX INFO: renamed from: f */
    private boolean f52801f = false;

    C4119a0(JSONObject jSONObject, Map map, MaxAdFormat maxAdFormat, C5018j c5018j) {
        this.f52796a = JsonUtils.getString(jSONObject, "name", "");
        this.f52797b = JsonUtils.getString(jSONObject, "experiment", null);
        this.f52798c = m45722a(jSONObject);
        this.f52799d = m45723a("bidders", jSONObject, map, maxAdFormat, c5018j);
        this.f52800e = m45723a(C13748d.f101434g, jSONObject, map, maxAdFormat, c5018j);
    }

    /* JADX INFO: renamed from: a */
    private C4557kr m45722a(JSONObject jSONObject) {
        return new C4557kr(JsonUtils.getJSONObject(jSONObject, "targeting"));
    }

    /* JADX INFO: renamed from: a */
    private List m45723a(String str, JSONObject jSONObject, Map map, MaxAdFormat maxAdFormat, C5018j c5018j) {
        C4507je c4507je;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, str, new JSONArray());
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArray, i3, (JSONObject) null);
            if (jSONObject2 != null && (c4507je = (C4507je) map.get(JsonUtils.getString(jSONObject2, "adapter_class", ""))) != null) {
                if (c4507je.m49018C()) {
                    this.f52801f = true;
                }
                arrayList.add(new C4484ir(jSONObject2, maxAdFormat, c4507je, c5018j));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public List m45724a() {
        return this.f52799d;
    }

    /* JADX INFO: renamed from: b */
    public String m45725b() {
        return this.f52797b;
    }

    /* JADX INFO: renamed from: c */
    public String m45726c() {
        return this.f52796a;
    }

    /* JADX INFO: renamed from: d */
    public C4557kr m45727d() {
        return this.f52798c;
    }

    /* JADX INFO: renamed from: e */
    public List m45728e() {
        return this.f52800e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m45729f() {
        return this.f52801f;
    }
}
