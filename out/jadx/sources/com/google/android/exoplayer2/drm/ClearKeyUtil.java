package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
final class ClearKeyUtil {
    /* JADX INFO: renamed from: a */
    public static byte[] m69085a(byte[] bArr) {
        return Util.f80617a >= 27 ? bArr : Util.m74034i0(m69087c(Util.m73965E(bArr)));
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m69086b(byte[] bArr) {
        if (Util.f80617a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(Util.m73965E(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                if (i3 != 0) {
                    sb.append(StringUtils.COMMA);
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                sb.append("{\"k\":\"");
                sb.append(m69088d(jSONObject2.getString(CampaignEx.JSON_KEY_AD_K)));
                sb.append("\",\"kid\":\"");
                sb.append(m69088d(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return Util.m74034i0(sb.toString());
        } catch (JSONException e3) {
            Log.m73737d("ClearKeyUtil", "Failed to adjust response data: " + Util.m73965E(bArr), e3);
            return bArr;
        }
    }

    /* JADX INFO: renamed from: c */
    private static String m69087c(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    /* JADX INFO: renamed from: d */
    private static String m69088d(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
