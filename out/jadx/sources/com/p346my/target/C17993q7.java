package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.q7 */
/* JADX INFO: loaded from: classes2.dex */
public final class C17993q7 {

    /* JADX INFO: renamed from: a */
    public final boolean f128904a;

    /* JADX INFO: renamed from: b */
    public final C17853j f128905b;

    /* JADX INFO: renamed from: c */
    public final String f128906c;

    /* JADX INFO: renamed from: d */
    public final Context f128907d;

    public C17993q7(C17853j c17853j, String str, boolean z2, Context context) {
        this.f128905b = c17853j;
        this.f128906c = str;
        this.f128904a = z2;
        this.f128907d = context;
    }

    /* JADX INFO: renamed from: a */
    public static C17993q7 m117679a(C17853j c17853j, String str, boolean z2, Context context) {
        return new C17993q7(c17853j, str, z2, context);
    }

    /* JADX INFO: renamed from: a */
    public C17976p7 m117680a(C17976p7 c17976p7, JSONObject jSONObject) {
        if (c17976p7 == null) {
            String strOptString = jSONObject.optString("customReferenceData", null);
            if (strOptString != null && strOptString.length() > 256) {
                m117681a("Bad value", "customReferenceData more then 256 symbols");
                strOptString = null;
            }
            c17976p7 = C17976p7.m117604a(jSONObject.optString("contentUrl", null), strOptString);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resources");
        if (jSONArrayOptJSONArray != null) {
            m117682a(jSONArrayOptJSONArray, c17976p7);
        }
        return c17976p7;
    }

    /* JADX INFO: renamed from: a */
    public final void m117681a(String str, String str2) {
        if (this.f128904a) {
            C17721b5.m116490a(str).m116498e(str2).m116491a(this.f128905b.getSlotId()).m116494b(this.f128906c).m116495b(this.f128907d);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117682a(JSONArray jSONArray, C17976p7 c17976p7) {
        C17962oa c17962oaM117561a;
        int length = jSONArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
            if (jSONObjectOptJSONObject != null) {
                if (jSONObjectOptJSONObject.has("url")) {
                    String strOptString = jSONObjectOptJSONObject.optString("url");
                    if (jSONObjectOptJSONObject.has("vendorKey") && jSONObjectOptJSONObject.has("params")) {
                        String strOptString2 = jSONObjectOptJSONObject.optString("vendorKey");
                        String strOptString3 = jSONObjectOptJSONObject.optString("params");
                        if (TextUtils.isEmpty(strOptString2) || TextUtils.isEmpty(strOptString3)) {
                            AbstractC17864ja.m117087a("VerificationScriptResource has empty param: vendorKey=" + strOptString2 + ", verificationParameters=" + strOptString3);
                        } else {
                            c17962oaM117561a = C17962oa.m117562a(strOptString, strOptString2, strOptString3);
                        }
                    } else {
                        c17962oaM117561a = C17962oa.m117561a(strOptString);
                    }
                    c17976p7.f128815c.add(c17962oaM117561a);
                } else {
                    m117681a("Required field", "VerificationScriptResource has no url");
                }
            }
        }
    }
}
