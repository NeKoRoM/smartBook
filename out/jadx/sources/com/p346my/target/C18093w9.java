package com.p346my.target;

import android.content.Context;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.w9 */
/* JADX INFO: loaded from: classes10.dex */
public class C18093w9 extends AbstractC17951o implements C17974p5.a {

    /* JADX INFO: renamed from: a */
    public String f129417a;

    /* JADX INFO: renamed from: a */
    public static AbstractC17951o m118184a() {
        return new C18093w9();
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m118185a(JSONObject jSONObject, String str) {
        str.hashCode();
        switch (str) {
            case "standard_320x50":
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("standard");
                return jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject : jSONObject.optJSONObject("standard_320x50");
            case "standard_728x90":
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("standard");
                return jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2 : jSONObject.optJSONObject("standard_728x90");
            case "standard":
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("standard");
                if (jSONObjectOptJSONObject3 == null) {
                    jSONObjectOptJSONObject3 = jSONObject.optJSONObject("standard_320x50");
                }
                return jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3 : jSONObject.optJSONObject("standard_728x90");
            default:
                return jSONObject.optJSONObject(str);
        }
    }

    @Override // com.p346my.target.C17974p5.a
    /* JADX INFO: renamed from: a */
    public AbstractC17985q mo116718a(JSONObject jSONObject, C18018s c18018s, C17853j c17853j, C17921n c17921n, Context context) {
        C17904m c17904m;
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("banners", jSONArray);
            new JSONObject().put(c17853j.getFormat(), jSONObject2);
            C18125y9 c18125y9M118366e = C18125y9.m118366e();
            C18011r9 c18011r9M118187b = m118187b(jSONObject, c18018s, c17853j, c17921n, context);
            if (c18011r9M118187b != null) {
                c18125y9M118366e.m118367a(c18011r9M118187b);
                return c18125y9M118366e;
            }
            c17904m = C17904m.f128507r;
            c17921n.m117358a(c17904m);
            return null;
        } catch (Throwable unused) {
            c17904m = C17904m.f128500k;
        }
    }

    @Override // com.p346my.target.AbstractC17951o
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C18125y9 mo116413a(String str, C18018s c18018s, C18125y9 c18125y9, C17853j c17853j, C18024s5.a aVar, C18024s5 c18024s5, List list, C17921n c17921n, Context context) {
        C17904m c17904m;
        JSONObject jSONObjectOptJSONObject;
        C18011r9 c18011r9M118187b;
        JSONObject jSONObjectOptJSONObject2;
        C17842i5 c17842i5M117600b;
        JSONObject jSONObjectM117485a = AbstractC17951o.m117485a(str, aVar, c18024s5, list, c17921n);
        if (jSONObjectM117485a == null) {
            c17904m = C17904m.f128499j;
        } else {
            if (c18125y9 == null) {
                c18125y9 = C18125y9.m118366e();
            }
            this.f129417a = jSONObjectM117485a.optString("mraid.js");
            JSONObject jSONObjectM118185a = m118185a(jSONObjectM117485a, c17853j.getFormat());
            if (jSONObjectM118185a != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectM118185a.optJSONArray("banners");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                    C18141z9.m118412a().m118413a(jSONObjectM118185a, c18125y9);
                    if (jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null && (c18011r9M118187b = m118187b(jSONObjectOptJSONObject, c18018s, c17853j, c17921n, context)) != null) {
                        c18125y9.m118367a(c18011r9M118187b);
                        return c18125y9;
                    }
                }
                c17904m = C17904m.f128507r;
            } else {
                if (c17853j.isMediationEnabled() && (jSONObjectOptJSONObject2 = jSONObjectM117485a.optJSONObject("mediation")) != null && (c17842i5M117600b = C17974p5.m117597a(this, c18018s, c17853j, context).m117600b(jSONObjectOptJSONObject2, c17921n)) != null) {
                    c18125y9.m117613a(c17842i5M117600b);
                    return c18125y9;
                }
                c17904m = C17904m.f128502m;
            }
        }
        c17921n.m117358a(c17904m);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final C18011r9 m118187b(JSONObject jSONObject, C18018s c18018s, C17853j c17853j, C17921n c17921n, Context context) {
        C18028s9 c18028s9M117933a = C18028s9.m117933a(c18018s, c17853j, context);
        C18011r9 c18011r9NewBanner = C18011r9.newBanner();
        if (c18028s9M117933a.m117935a(jSONObject, c18011r9NewBanner, this.f129417a, c17921n)) {
            return c18011r9NewBanner;
        }
        return null;
    }
}
