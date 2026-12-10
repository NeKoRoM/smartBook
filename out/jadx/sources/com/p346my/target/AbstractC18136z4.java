package com.p346my.target;

import android.graphics.Color;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.z4 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC18136z4 {
    /* JADX INFO: renamed from: a */
    public static int m118397a(JSONObject jSONObject, String str, int i3) {
        String strOptString = jSONObject.optString(str);
        if (TextUtils.isEmpty(strOptString)) {
            return i3;
        }
        try {
            return Color.parseColor(strOptString);
        } catch (Throwable unused) {
            AbstractC17864ja.m117088b("JsonParser: Error parsing color " + strOptString);
            return i3;
        }
    }
}
