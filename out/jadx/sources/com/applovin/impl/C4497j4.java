package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.j4 */
/* JADX INFO: loaded from: classes7.dex */
public class C4497j4 extends C4461i4 {
    public C4497j4(JSONObject jSONObject, C5018j c5018j) {
        super(jSONObject, c5018j);
    }

    /* JADX INFO: renamed from: e */
    public List m48925e() {
        C4534k4 c4534k4M49215a;
        JSONArray jSONArray = JsonUtils.getJSONArray(this.f55090b, "transitions", null);
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            JSONObject jSONObject = JsonUtils.getJSONObject(jSONArray, i3, (JSONObject) null);
            if (jSONObject != null && (c4534k4M49215a = C4534k4.m49215a(jSONObject, this.f55089a)) != null) {
                arrayList.add(c4534k4M49215a);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public String m48926f() {
        return m48690b(PglCryptUtils.KEY_MESSAGE);
    }

    /* JADX INFO: renamed from: g */
    public String m48927g() {
        return m48690b("title");
    }

    @Override // com.applovin.impl.C4461i4
    public String toString() {
        return "ConsentFlowState{id=" + m48689b() + "type=" + m48691c() + "isInitialState=" + m48692d() + "title=" + m48927g() + "message=" + m48926f() + "actions=" + m48925e() + "}";
    }
}
