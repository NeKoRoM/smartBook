package com.p346my.target;

import android.content.Context;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.t6 */
/* JADX INFO: loaded from: classes5.dex */
public class C18042t6 extends AbstractC17951o implements C17974p5.a {
    /* JADX INFO: renamed from: a */
    public static AbstractC17951o m117967a() {
        return new C18042t6();
    }

    @Override // com.p346my.target.C17974p5.a
    /* JADX INFO: renamed from: a */
    public AbstractC17985q mo116718a(JSONObject jSONObject, C18018s c18018s, C17853j c17853j, C17921n c17921n, Context context) {
        C18074v6 c18074v6M118067f = C18074v6.m118067f();
        C17860j6 c17860j6M117071a = C17860j6.m117071a(c18018s, c17853j, context);
        C17843i6 c17843i6NewBanner = C17843i6.newBanner();
        c17860j6M117071a.m117074a(jSONObject, c17843i6NewBanner, c17921n);
        c18074v6M118067f.m118068a(c17843i6NewBanner);
        return c18074v6M118067f;
    }

    @Override // com.p346my.target.AbstractC17951o
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C18074v6 mo116413a(String str, C18018s c18018s, C18074v6 c18074v6, C17853j c17853j, C18024s5.a aVar, C18024s5 c18024s5, List list, C17921n c17921n, Context context) {
        C17904m c17904m;
        JSONObject jSONObjectOptJSONObject;
        C17842i5 c17842i5M117600b;
        JSONObject jSONObjectM117485a = AbstractC17951o.m117485a(str, aVar, c18024s5, list, c17921n);
        if (jSONObjectM117485a == null) {
            c17904m = C17904m.f128499j;
        } else {
            if (c18074v6 == null) {
                c18074v6 = C18074v6.m118067f();
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObjectM117485a.optJSONObject(c17853j.getFormat());
            if (jSONObjectOptJSONObject2 != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("banners");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                    c17904m = C17904m.f128507r;
                } else {
                    C17860j6 c17860j6M117071a = C17860j6.m117071a(c18018s, c17853j, context);
                    int bannersCount = c17853j.getBannersCount();
                    if (bannersCount > 0) {
                        int length = jSONArrayOptJSONArray.length();
                        if (bannersCount > length) {
                            bannersCount = length;
                        }
                    } else {
                        bannersCount = 1;
                    }
                    for (int i3 = 0; i3 < bannersCount; i3++) {
                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i3);
                        if (jSONObjectOptJSONObject3 != null) {
                            C17843i6 c17843i6NewBanner = C17843i6.newBanner();
                            c17860j6M117071a.m117074a(jSONObjectOptJSONObject3, c17843i6NewBanner, c17921n);
                            c18074v6.m118068a(c17843i6NewBanner);
                        }
                    }
                    if (c18074v6.mo116565a() > 0) {
                        return c18074v6;
                    }
                    c17904m = C17904m.f128498i;
                }
            } else {
                if (c17853j.isMediationEnabled() && (jSONObjectOptJSONObject = jSONObjectM117485a.optJSONObject("mediation")) != null && (c17842i5M117600b = C17974p5.m117597a(this, c18018s, c17853j, context).m117600b(jSONObjectOptJSONObject, c17921n)) != null) {
                    c18074v6.m117613a(c17842i5M117600b);
                    return c18074v6;
                }
                c17904m = C17904m.f128502m;
            }
        }
        c17921n.m117358a(c17904m);
        return null;
    }
}
