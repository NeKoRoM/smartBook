package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.g3 */
/* JADX INFO: loaded from: classes14.dex */
public class C17806g3 extends AbstractC17951o {

    /* JADX INFO: renamed from: a */
    public final int f128132a;

    public C17806g3(int i3) {
        this.f128132a = i3;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC17951o m116828a(int i3) {
        return new C17806g3(i3);
    }

    @Override // com.p346my.target.AbstractC17951o
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C17823h3 mo116413a(String str, C18018s c18018s, C17823h3 c17823h3, C17853j c17853j, C18024s5.a aVar, C18024s5 c18024s5, List list, C17921n c17921n, Context context) {
        C17904m c17904m;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectM117485a = AbstractC17951o.m117485a(str, aVar, c18024s5, list, c17921n);
        if (jSONObjectM117485a == null) {
            c17904m = C17904m.f128499j;
        } else {
            JSONObject jSONObjectOptJSONObject2 = jSONObjectM117485a.optJSONObject(c17853j.getFormat());
            if (jSONObjectOptJSONObject2 == null) {
                c17904m = C17904m.f128502m;
            } else {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("banners");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                    c17904m = C17904m.f128507r;
                } else {
                    C17772e3 c17772e3NewBanner = C17772e3.newBanner();
                    String strOptString = jSONObjectOptJSONObject.optString("id");
                    if (TextUtils.isEmpty(strOptString)) {
                        strOptString = jSONObjectOptJSONObject.optString("bannerID", c17772e3NewBanner.getId());
                    }
                    c17772e3NewBanner.setId(strOptString);
                    String strOptString2 = jSONObjectOptJSONObject.optString("type");
                    if (!TextUtils.isEmpty(strOptString2)) {
                        c17772e3NewBanner.setType(strOptString2);
                    }
                    if (jSONObjectOptJSONObject.optJSONArray("statistics") != null) {
                        C17703a9.m116451b(c18018s, c17853j, context).m116870a(c17772e3NewBanner.getStatHolder(), jSONObjectOptJSONObject, strOptString, this.f128132a);
                    }
                    if (c17772e3NewBanner.getStatHolder().m116693b()) {
                        C17823h3 c17823h3M116910d = C17823h3.m116910d();
                        c17823h3M116910d.m116911a(c17772e3NewBanner);
                        return c17823h3M116910d;
                    }
                    c17904m = C17904m.f128498i;
                }
            }
        }
        c17921n.m117358a(c17904m);
        return null;
    }
}
