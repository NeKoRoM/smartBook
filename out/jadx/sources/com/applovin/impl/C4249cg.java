package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.cg */
/* JADX INFO: loaded from: classes4.dex */
public class C4249cg {

    /* JADX INFO: renamed from: a */
    private final String f53617a;

    /* JADX INFO: renamed from: b */
    private final String f53618b;

    public C4249cg(JSONObject jSONObject, C5018j c5018j) {
        this.f53617a = JsonUtils.getString(jSONObject, "id", "");
        this.f53618b = JsonUtils.getString(jSONObject, "price", null);
    }

    /* JADX INFO: renamed from: a */
    public String m46846a() {
        return this.f53617a;
    }

    /* JADX INFO: renamed from: b */
    public String m46847b() {
        return this.f53618b;
    }
}
