package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.l4 */
/* JADX INFO: loaded from: classes7.dex */
public class C4571l4 extends C4461i4 {

    /* JADX INFO: renamed from: c */
    private Map f55960c;

    public C4571l4(JSONObject jSONObject, C5018j c5018j) {
        super(jSONObject, c5018j);
    }

    /* JADX INFO: renamed from: e */
    public Map m49377e() {
        return this.f55960c;
    }

    /* JADX INFO: renamed from: f */
    public String m49378f() {
        return JsonUtils.getString(this.f55090b, "name", null);
    }

    @Override // com.applovin.impl.C4461i4
    public String toString() {
        return "ConsentFlowState{id=" + m48689b() + "type=" + m48691c() + "isInitialState=" + m48692d() + "name=" + m49378f() + "}";
    }
}
