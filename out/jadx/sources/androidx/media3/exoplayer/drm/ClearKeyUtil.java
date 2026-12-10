package androidx.media3.exoplayer.drm;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
final class ClearKeyUtil {
    /* JADX INFO: renamed from: a */
    public static byte[] m34877a(byte[] bArr) {
        return Util.f39943a >= 27 ? bArr : Util.m33018o0(m34879c(Util.m32929D(bArr)));
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m34878b(byte[] bArr) {
        if (Util.f39943a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(Util.m32929D(bArr));
            StringBuilder sb = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                if (i3 != 0) {
                    sb.append(StringUtils.COMMA);
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i3);
                sb.append("{\"k\":\"");
                sb.append(m34880d(jSONObject2.getString(CampaignEx.JSON_KEY_AD_K)));
                sb.append("\",\"kid\":\"");
                sb.append(m34880d(jSONObject2.getString("kid")));
                sb.append("\",\"kty\":\"");
                sb.append(jSONObject2.getString("kty"));
                sb.append("\"}");
            }
            sb.append("]}");
            return Util.m33018o0(sb.toString());
        } catch (JSONException e3) {
            Log.m32762d("ClearKeyUtil", "Failed to adjust response data: " + Util.m32929D(bArr), e3);
            return bArr;
        }
    }

    /* JADX INFO: renamed from: c */
    private static String m34879c(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    /* JADX INFO: renamed from: d */
    private static String m34880d(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
