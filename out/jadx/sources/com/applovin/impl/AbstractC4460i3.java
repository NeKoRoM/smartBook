package com.applovin.impl;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.i3 */
/* JADX INFO: loaded from: classes5.dex */
abstract class AbstractC4460i3 {
    /* JADX INFO: renamed from: a */
    private static String m48680a(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m48681a(byte[] bArr) {
        return AbstractC5288xp.f60487a >= 27 ? bArr : AbstractC5288xp.m53982c(m48680a(AbstractC5288xp.m53937a(bArr)));
    }

    /* JADX INFO: renamed from: b */
    private static String m48682b(String str) {
        return str.replace('-', '+').replace('_', '/');
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m48683b(byte[] bArr) {
        if (AbstractC5288xp.f60487a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(AbstractC5288xp.m53937a(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                if (i3 != 0) {
                    sb.append(StringUtils.COMMA);
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                sb.append("{\"k\":\"");
                sb.append(m48682b(jSONObject2.getString(CampaignEx.JSON_KEY_AD_K)));
                sb.append("\",\"kid\":\"");
                sb.append(m48682b(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return AbstractC5288xp.m53982c(sb.toString());
        } catch (JSONException e3) {
            AbstractC4791oc.m50446a("ClearKeyUtil", "Failed to adjust response data: " + AbstractC5288xp.m53937a(bArr), e3);
            return bArr;
        }
    }
}
