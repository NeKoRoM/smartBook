package com.p346my.target;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.w6 */
/* JADX INFO: loaded from: classes5.dex */
public class C18090w6 extends AbstractC18035t.a {
    /* JADX INFO: renamed from: b */
    public static C18090w6 m118160b() {
        return new C18090w6();
    }

    @Override // com.p346my.target.AbstractC18035t.a
    /* JADX INFO: renamed from: a */
    public int mo117944a(C17853j c17853j, Context context) {
        return C17702a8.m116432a(context).m116441c();
    }

    @Override // com.p346my.target.AbstractC18035t.a
    /* JADX INFO: renamed from: a */
    public Map mo116976a(C17853j c17853j, C18024s5 c18024s5, Context context) {
        Map mapMo116976a = super.mo116976a(c17853j, c18024s5, context);
        Map mapSnapshot = C18074v6.m118066d().snapshot();
        if (mapSnapshot != null && mapSnapshot.size() > 0) {
            StringBuilder sb = new StringBuilder();
            boolean z2 = false;
            for (String str : mapSnapshot.keySet()) {
                if (z2) {
                    sb.append(StringUtils.COMMA);
                } else {
                    z2 = true;
                }
                sb.append(str);
            }
            String string = sb.toString();
            mapMo116976a.put("exb", string);
            AbstractC17864ja.m117087a("NativeAdServiceBuilder: Exclude list - " + string);
        }
        return mapMo116976a;
    }
}
