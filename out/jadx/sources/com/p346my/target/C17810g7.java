package com.p346my.target;

import android.content.Context;
import android.util.Pair;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.g7 */
/* JADX INFO: loaded from: classes11.dex */
public class C17810g7 {
    public C17810g7(C18018s c18018s, C17853j c17853j, Context context) {
    }

    /* JADX INFO: renamed from: a */
    public static C17810g7 m116851a(C18018s c18018s, C17853j c17853j, Context context) {
        return new C17810g7(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public void m116852a(JSONObject jSONObject, C17793f7 c17793f7) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject != null) {
            m116853b(jSONObjectOptJSONObject, c17793f7);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m116853b(JSONObject jSONObject, C17793f7 c17793f7) {
        c17793f7.m116782h(jSONObject.optString("title", c17793f7.m116786l()));
        c17793f7.m116776e(jSONObject.optString("icon_hd", c17793f7.m116777f()));
        c17793f7.m116772c(jSONObject.optString("bubble_icon_hd", c17793f7.m116773d()));
        c17793f7.m116780g(jSONObject.optString("label_icon_hd", c17793f7.m116781h()));
        c17793f7.m116774d(jSONObject.optString("goto_app_icon_hd", c17793f7.m116775e()));
        c17793f7.m116778f(jSONObject.optString("item_highlight_icon", c17793f7.m116779g()));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("icon_status");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    c17793f7.m116785k().add(new Pair(jSONObjectOptJSONObject.optString("value"), jSONObjectOptJSONObject.optString("icon_hd")));
                }
            }
        }
    }
}
