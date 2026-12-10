package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.o */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractC17951o {
    /* JADX INFO: renamed from: a */
    public static JSONObject m117485a(String str, C18024s5.a aVar, C18024s5 c18024s5, List list, C17921n c17921n) {
        C17904m c17904m;
        String strTrim = str != null ? str.trim() : null;
        if (strTrim == null || "".equals(strTrim)) {
            AbstractC17864ja.m117087a("AdResponseParser: Parsing ad response: empty data");
            c17904m = C17904m.f128499j;
        } else {
            AbstractC17864ja.m117087a("AdResponseParser: Converting to JSON...");
            try {
                JSONObject jSONObject = new JSONObject(strTrim);
                m117489b(jSONObject);
                if (!m117488a(jSONObject)) {
                    AbstractC17864ja.m117087a("AdResponseParser: Invalid json version");
                    c17921n.m117358a(C17904m.f128500k);
                    return null;
                }
                m117486a(list, jSONObject);
                boolean zOptBoolean = jSONObject.optBoolean("sdk_ms", false);
                aVar.m117906a(zOptBoolean);
                c18024s5.m117900a(zOptBoolean);
                AbstractC17864ja.m117087a("AdResponseParser: Done");
                return jSONObject;
            } catch (Throwable th) {
                AbstractC17864ja.m117087a("AdResponseParser: Parsing ad response error: " + th.getMessage());
                c17904m = C17904m.f128500k;
            }
        }
        c17921n.m117358a(c17904m);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m117486a(List list, JSONObject jSONObject) {
        if (list == null) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("hosts");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i3, null);
                    if (TextUtils.isEmpty(strOptString)) {
                        AbstractC17864ja.m117087a("AdResponseParser: Invalid host-string at position " + i3);
                    } else {
                        list.add(strOptString);
                    }
                }
            }
        } catch (Throwable unused) {
            AbstractC17864ja.m117087a("AdResponseParser Error: Exception while handling hosts");
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m117487a(String str) {
        String str2;
        String str3;
        if (str == null) {
            str2 = "AdResponseParser: Null data";
        } else {
            String strTrim = str.trim();
            if (strTrim.length() != 0) {
                if (isVast(strTrim)) {
                    str3 = "AdResponseParser: Vast is received";
                } else if (strTrim.startsWith("{") && strTrim.endsWith("}")) {
                    str3 = "AdResponseParser: JSON is received";
                } else {
                    str2 = "AdResponseParser: Unsupported data is received";
                }
                AbstractC17864ja.m117087a(str3);
                return true;
            }
            str2 = "AdResponseParser: Empty data";
        }
        AbstractC17864ja.m117087a(str2);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m117488a(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("version");
            AbstractC17864ja.m117087a("AdResponseParser: JSON version " + string);
            int iIndexOf = string.indexOf(".");
            return iIndexOf > 0 && Integer.parseInt(string.substring(0, iIndexOf), 10) == 2;
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("AdResponseParser Error: Check version failed - " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m117489b(JSONObject jSONObject) {
        if (!AbstractC17864ja.f128336a && jSONObject.optBoolean("sdk_debug_mode", false)) {
            AbstractC17864ja.f128336a = true;
        }
    }

    public static boolean isVast(@NonNull String str) {
        String strTrim = str.trim();
        return strTrim.startsWith("<VAST") || strTrim.startsWith("<?xml");
    }

    /* JADX INFO: renamed from: a */
    public abstract AbstractC17985q mo116413a(String str, C18018s c18018s, AbstractC17985q abstractC17985q, C17853j c17853j, C18024s5.a aVar, C18024s5 c18024s5, List list, C17921n c17921n, Context context);
}
