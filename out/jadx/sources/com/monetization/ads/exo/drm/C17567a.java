package com.monetization.ads.exo.drm;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.mobile.ads.impl.oo0;
import com.yandex.mobile.ads.impl.u12;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.monetization.ads.exo.drm.a */
/* JADX INFO: loaded from: classes2.dex */
final class C17567a {
    /* JADX INFO: renamed from: a */
    public static byte[] m116090a(byte[] bArr) {
        if (u12.f159069a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(u12.m141293a(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                if (i3 != 0) {
                    sb.append(StringUtils.COMMA);
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                sb.append("{\"k\":\"");
                sb.append(jSONObject2.getString(CampaignEx.JSON_KEY_AD_K).replace('-', '+').replace('_', '/'));
                sb.append("\",\"kid\":\"");
                sb.append(jSONObject2.getString("kid").replace('-', '+').replace('_', '/'));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return u12.m141318c(sb.toString());
        } catch (JSONException e3) {
            oo0.m139502a("ClearKeyUtil", "Failed to adjust response data: ".concat(u12.m141293a(bArr)), e3);
            return bArr;
        }
    }
}
