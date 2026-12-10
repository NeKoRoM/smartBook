package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.json.C13467f5;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.i9 */
/* JADX INFO: loaded from: classes12.dex */
public final class C17846i9 {

    /* JADX INFO: renamed from: a */
    public final Context f128280a;

    /* JADX INFO: renamed from: b */
    public final C18018s f128281b;

    /* JADX INFO: renamed from: c */
    public final C17853j f128282c;

    public C17846i9(C18018s c18018s, C17853j c17853j, Context context) {
        this.f128281b = c18018s;
        this.f128282c = c17853j;
        this.f128280a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C17846i9 m117014a(C18018s c18018s, C17853j c17853j, Context context) {
        return new C17846i9(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public C17829h9 m117015a(JSONObject jSONObject, String str) {
        String str2;
        C17762da c17762daM116681c = C17762da.m116681c();
        C17813ga c17813gaM116866a = C17813ga.m116866a(this.f128281b, this.f128282c, this.f128280a);
        boolean zHas = jSONObject.has("statistics");
        if (zHas) {
            c17813gaM116866a.m116870a(c17762daM116681c, jSONObject, str, -1.0f);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
        if (jSONArrayOptJSONArray == null) {
            str2 = "ShoppableAdsDataParser: can't parse – ShoppableAdItems'";
        } else {
            int length = jSONArrayOptJSONArray.length();
            if (length == 0) {
                str2 = "ShoppableAdsDataParser: can't parse – shoppableAdItems size is 0";
            } else {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < length; i3++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                    if (jSONObjectOptJSONObject == null) {
                        AbstractC17864ja.m117087a("ShoppableAdsDataParser: can't parse – hasn't shoppableItemJson");
                    } else {
                        C17955o3 c17955o3M117016a = m117016a(jSONObjectOptJSONObject, c17813gaM116866a, str);
                        if (c17955o3M117016a == null) {
                            str2 = "ShoppableAdsDataParser: can't parse shoppableAdsItem";
                        } else {
                            arrayList.add(c17955o3M117016a);
                        }
                    }
                }
                if (arrayList.size() == 0) {
                    str2 = "ShoppableAdsDataParser: can't parse – no one valid shoppableAdItem";
                } else {
                    if (!zHas || c17762daM116681c.m116690b("shoppableAdsItemShow").size() != 0 || c17762daM116681c.m116690b(C13467f5.f100134u).size() != 0) {
                        return C17829h9.m116943a(arrayList, c17762daM116681c);
                    }
                    str2 = "ShoppableAdsDataParser: hasn't show stat'";
                }
            }
        }
        AbstractC17864ja.m117087a(str2);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public C17955o3 m117016a(JSONObject jSONObject, C17813ga c17813ga, String str) {
        try {
            String string = jSONObject.getString("url");
            if (TextUtils.isEmpty(string)) {
                AbstractC17864ja.m117087a("ShoppableAdsDataParser: can't parse ShoppableAdsItem – hasn't url");
                return null;
            }
            String string2 = jSONObject.getString("id");
            if (TextUtils.isEmpty(string2)) {
                AbstractC17864ja.m117087a("ShoppableAdsDataParser: can't parse ShoppableAdsItem – hasn't id");
                return null;
            }
            String string3 = jSONObject.getString("picture");
            if (TextUtils.isEmpty(string3)) {
                AbstractC17864ja.m117087a("ShoppableAdsDataParser: can't parse ShoppableAdsItem – hasn't picture");
                return null;
            }
            String string4 = jSONObject.getString("text");
            if (TextUtils.isEmpty(string4)) {
                AbstractC17864ja.m117087a("ShoppableAdsDataParser: can't parse ShoppableAdsItem – hasn't text");
                return null;
            }
            String string5 = jSONObject.has("oldPrice") ? jSONObject.getString("oldPrice") : null;
            String string6 = jSONObject.has("price") ? jSONObject.getString("price") : null;
            String string7 = jSONObject.has("deeplink") ? jSONObject.getString("deeplink") : null;
            String string8 = jSONObject.has("deeplink_fallback_url") ? jSONObject.getString("deeplink_fallback_url") : null;
            C17762da c17762daM116681c = C17762da.m116681c();
            c17813ga.m116870a(c17762daM116681c, jSONObject, str, -1.0f);
            return C17955o3.m117526a(string, string2, string3, string4, string6, string5, string7, string8, c17762daM116681c);
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("ShoppableAdsDataParser: can't parse ShoppableAdsItem – " + th.getMessage());
            return null;
        }
    }
}
