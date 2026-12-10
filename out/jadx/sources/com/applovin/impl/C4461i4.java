package com.applovin.impl;

import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.json.C14170v8;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.i4 */
/* JADX INFO: loaded from: classes7.dex */
public class C4461i4 {

    /* JADX INFO: renamed from: a */
    protected final C5018j f55089a;

    /* JADX INFO: renamed from: b */
    protected final JSONObject f55090b;

    /* JADX INFO: renamed from: com.applovin.impl.i4$a */
    /* JADX INFO: loaded from: classes10.dex */
    public enum a {
        NONE,
        IS_AL_GDPR
    }

    /* JADX INFO: renamed from: com.applovin.impl.i4$b */
    public enum b {
        ALERT,
        EVENT,
        HAS_USER_CONSENT,
        REINIT,
        CMP_LOAD,
        CMP_SHOW,
        DECISION,
        TERMS_FLOW
    }

    public C4461i4(JSONObject jSONObject, C5018j c5018j) {
        this.f55089a = c5018j;
        this.f55090b = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private static a m48684a(String str) {
        return "is_al_gdpr".equalsIgnoreCase(str) ? a.IS_AL_GDPR : a.NONE;
    }

    /* JADX INFO: renamed from: a */
    public static C4461i4 m48685a(JSONObject jSONObject, C5018j c5018j) {
        b bVarM48686c = m48686c(JsonUtils.getString(jSONObject, "type", null));
        if (bVarM48686c == b.ALERT) {
            return new C4497j4(jSONObject, c5018j);
        }
        return bVarM48686c == b.EVENT ? new C4571l4(jSONObject, c5018j) : new C4461i4(jSONObject, c5018j);
    }

    /* JADX INFO: renamed from: c */
    private static b m48686c(String str) {
        if ("alert".equalsIgnoreCase(str)) {
            return b.ALERT;
        }
        if (NotificationCompat.CATEGORY_EVENT.equalsIgnoreCase(str)) {
            return b.EVENT;
        }
        if ("cmp_load".equalsIgnoreCase(str)) {
            return b.CMP_LOAD;
        }
        if ("cmp_show".equalsIgnoreCase(str)) {
            return b.CMP_SHOW;
        }
        if ("decision".equalsIgnoreCase(str)) {
            return b.DECISION;
        }
        if ("terms_flow".equalsIgnoreCase(str)) {
            return b.TERMS_FLOW;
        }
        if ("huc".equalsIgnoreCase(str)) {
            return b.HAS_USER_CONSENT;
        }
        if ("reinit".equalsIgnoreCase(str)) {
            return b.REINIT;
        }
        throw new IllegalArgumentException("Invalid type provided: " + str);
    }

    /* JADX INFO: renamed from: a */
    public a m48687a() {
        return m48684a(JsonUtils.getString(this.f55090b, "decision_type", null));
    }

    /* JADX INFO: renamed from: a */
    public String m48688a(Boolean bool) {
        String string = JsonUtils.getString(this.f55090b, "destination_state_id", null);
        if (StringUtils.isValidString(string)) {
            return string;
        }
        if (bool != null) {
            return bool.booleanValue() ? JsonUtils.getString(this.f55090b, "destination_state_id_true", null) : JsonUtils.getString(this.f55090b, "destination_state_id_false", null);
        }
        throw new IllegalStateException("Decision needed for state: " + string);
    }

    /* JADX INFO: renamed from: b */
    public String m48689b() {
        return JsonUtils.getString(this.f55090b, "id", null);
    }

    /* JADX INFO: renamed from: b */
    protected String m48690b(String str) {
        JSONObject jSONObject = JsonUtils.getJSONObject(this.f55090b, str, (JSONObject) null);
        JSONArray jSONArray = JsonUtils.getJSONArray(jSONObject, "replacements", new JSONArray());
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            String string = JsonUtils.getObjectAtIndex(jSONArray, i3, "").toString();
            if ("<APP_NAME>".equalsIgnoreCase(string)) {
                String str2 = (String) this.f55089a.m52092x().m52143G().get("app_name");
                if (StringUtils.isValidString(str2)) {
                    arrayList.add(str2);
                } else {
                    arrayList.add(C5018j.m51949a("THIS_APP"));
                }
            } else {
                arrayList.add(string);
            }
        }
        return C5018j.m51950a(JsonUtils.getString(jSONObject, C14170v8.h.f104159W, null), arrayList);
    }

    /* JADX INFO: renamed from: c */
    public b m48691c() {
        return m48686c(JsonUtils.getString(this.f55090b, "type", null));
    }

    /* JADX INFO: renamed from: d */
    public boolean m48692d() {
        return JsonUtils.getBoolean(this.f55090b, "is_initial_state", Boolean.FALSE).booleanValue();
    }

    public String toString() {
        return "ConsentFlowState{id=" + m48689b() + "type=" + m48691c() + "isInitialState=" + m48692d() + "}";
    }
}
