package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.C5388R;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.n4 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4746n4 {
    /* JADX INFO: renamed from: a */
    private static List m50207a(int i3, C5018j c5018j) {
        String strM54204a = AbstractC5325yp.m54204a(i3, C5018j.m51984m(), c5018j);
        if (TextUtils.isEmpty(strM54204a)) {
            throw new IllegalStateException("Unable to retrieve consent flow data! Please ensure that the AppLovin SDK resources are bundled correctly!");
        }
        JSONObject jSONObjectJsonObjectFromJsonString = JsonUtils.jsonObjectFromJsonString(strM54204a, null);
        if (jSONObjectJsonObjectFromJsonString == null) {
            throw new IllegalStateException("Unable to parse consent flow data! Please ensure that the AppLovin SDK resources are bundled correctly!");
        }
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObjectJsonObjectFromJsonString, "states", new JSONArray());
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < jSONArray.length(); i4++) {
            arrayList.add(C4461i4.m48685a(JsonUtils.getJSONObject(jSONArray, i4, new JSONObject()), c5018j));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static List m50208a(C5018j c5018j) {
        return m50207a(C5388R.raw.applovin_consent_flow_privacy_policy, c5018j);
    }

    /* JADX INFO: renamed from: b */
    public static List m50209b(C5018j c5018j) {
        return m50207a(C5388R.raw.applovin_consent_flow_terms_of_service_and_privacy_policy, c5018j);
    }

    /* JADX INFO: renamed from: c */
    public static List m50210c(C5018j c5018j) {
        return m50207a(C5388R.raw.applovin_consent_flow_unified_cmp, c5018j);
    }
}
