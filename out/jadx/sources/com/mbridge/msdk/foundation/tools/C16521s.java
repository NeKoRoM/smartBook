package com.mbridge.msdk.foundation.tools;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C16521s {
    /* JADX INFO: renamed from: a */
    public static String m113169a(int i3, int i4, int i5, int i6, int i7) {
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                jSONObject.put("code", 0);
                jSONObject.put(PglCryptUtils.KEY_MESSAGE, "Success");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("rotateAngle", i3);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put(TtmlNode.LEFT, i4);
                jSONObject3.put(TtmlNode.RIGHT, i5);
                jSONObject3.put("top", i6);
                jSONObject3.put("bottom", i7);
                jSONObject2.put("cutoutInfo", jSONObject3);
                jSONObject.put("data", jSONObject2);
            } catch (Exception e3) {
                C16489af.m112967b("JSONUtils", e3.getMessage());
            }
        } catch (Throwable th) {
            C16489af.m112967b("JSONUtils", th.getMessage());
            try {
                jSONObject.put("code", 1);
                jSONObject.put(PglCryptUtils.KEY_MESSAGE, "Fail");
            } catch (JSONException e4) {
                C16489af.m112967b("JSONUtils", e4.getMessage());
            }
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: a */
    public static ArrayList<String> m113170a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        int length = jSONArray.length();
        ArrayList<String> arrayList = new ArrayList<>(length);
        for (int i3 = 0; i3 < length; i3++) {
            arrayList.add(jSONArray.optString(i3));
        }
        return arrayList;
    }
}
