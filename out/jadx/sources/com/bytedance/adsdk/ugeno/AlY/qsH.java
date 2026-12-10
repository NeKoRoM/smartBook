package com.bytedance.adsdk.ugeno.AlY;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.p106tN.C5888Sg;
import java.util.HashMap;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class qsH {
    public static C5831Sg.YFl YFl(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C5831Sg.YFl yFl = new C5831Sg.YFl();
        Uri uri = Uri.parse(str);
        if (uri == null) {
            return null;
        }
        if (!TextUtils.isEmpty(uri.getScheme())) {
            yFl.YFl(uri.getScheme());
        }
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            authority = uri.getPath();
        }
        yFl.m56473Sg(authority);
        HashMap map = new HashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null && queryParameterNames.size() > 0) {
            for (String str2 : queryParameterNames) {
                map.put(str2, C5888Sg.YFl(uri.getQueryParameter(str2), jSONObject));
            }
        }
        yFl.YFl(map);
        return yFl;
    }
}
