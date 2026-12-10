package com.mbridge.msdk.p229c;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C16489af;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.c.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C16180g extends C16173b {
    /* JADX INFO: renamed from: e */
    public static C16180g m111480e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return C16173b.m111258a(new JSONObject(str));
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("Setting", "parseSetting", e3);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: aM */
    public final String m111481aM() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cc", m111375r());
            jSONObject.put("cfc", m111379t());
            jSONObject.put("cfb", m111296aE());
            jSONObject.put(CampaignEx.JSON_KEY_PLCT, m111306ac());
            jSONObject.put("awct", m111371p());
            jSONObject.put("rurl", m111301aJ());
            jSONObject.put("ujds", m111302aK());
            jSONObject.put(CampaignEx.JSON_KEY_PLCTB, m111307ad());
            jSONObject.put("tcto", m111321ar());
            jSONObject.put("mv_wildcard", m111282V());
            jSONObject.put("is_startup_crashsystem", m111272L());
            jSONObject.put("sfct", m111318ao());
            jSONObject.put("pcrn", m111286Z());
            jSONObject.put("adct", m111363l());
            jSONObject.put("atrqt", m111369o());
            jSONObject.put("omsdkjs_url", m111284X());
            jSONObject.put("mcs", m111280T());
            jSONObject.put("GDPR_area", m111299aH());
            jSONObject.put("alrbs", m111365m());
            jSONObject.put("ct", m111261A());
            jSONObject.put("isDefault", m111271K());
            jSONObject.put("st_net", m111320aq());
            jSONObject.put("vtag", m111328ay());
            return jSONObject.toString();
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("Setting", "toJSON", th);
            }
            return null;
        }
    }
}
