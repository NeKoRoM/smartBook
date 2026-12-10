package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.AlY.C6228Sg;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.widget.InterfaceC6844vc;
import com.bytedance.sdk.openadsdk.pDU.YFl.C6894Sg;
import com.bytedance.sdk.openadsdk.utils.C6983qO;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public class Wwa {
    public static void YFl(Context context, boolean z2, JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, String str, int i3, WebView webView, InterfaceC6844vc interfaceC6844vc) {
        int iOptInt = jSONObject.optInt("landingStyle");
        String strOptString = jSONObject.optString("url");
        String strOptString2 = jSONObject.optString("fallback_url");
        try {
            jSONObject.put("is_activity", z2);
        } catch (JSONException unused) {
        }
        boolean z3 = true;
        C6247tN.YFl(wwa, str, 1, jSONObject);
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        if (iOptInt == 0) {
            if (webView != null) {
                webView.loadUrl(strOptString);
                C6247tN.YFl(wwa, str, 2, (JSONObject) null);
            } else {
                C6247tN.YFl(wwa, str, -1, (JSONObject) null);
            }
        } else if (iOptInt == 1 || iOptInt == 8) {
            C6894Sg c6894Sg = new C6894Sg();
            c6894Sg.YFl(C6228Sg.YFl.f64942Sg);
            c6894Sg.YFl(wwa);
            c6894Sg.m59853Sg(str);
            c6894Sg.YFl(-1);
            c6894Sg.YFl(false);
            c6894Sg.m59852Sg(wwa.mo59320ko());
            C6247tN.YFl(c6894Sg);
            C6983qO.YFl(context, strOptString, wwa, C6228Sg.YFl.f64942Sg);
        } else if (iOptInt == 2) {
            if (!C6983qO.m60189Sg(context, strOptString, wwa, str)) {
                C6894Sg c6894Sg2 = new C6894Sg();
                c6894Sg2.YFl(C6228Sg.YFl.f64942Sg);
                c6894Sg2.YFl(wwa);
                c6894Sg2.m59853Sg(str);
                c6894Sg2.YFl(-1);
                c6894Sg2.YFl(false);
                c6894Sg2.m59852Sg(wwa.mo59320ko());
                C6247tN.YFl(c6894Sg2);
                HashMap map = new HashMap();
                map.put("deeplink_url", strOptString);
                map.put("fallback_url", strOptString2);
                map.put("jsb_deeplink", 1);
                C6247tN.YFl(wwa, str, "open_fallback_url", map);
                C6983qO.YFl(context, strOptString2, wwa, C6228Sg.YFl.f64942Sg);
            }
        } else if (iOptInt != 3) {
            z3 = false;
        } else if (C6708mn.m59195Sg(context, strOptString, wwa, i3, str, false)) {
            C6247tN.YFl(wwa, str, 3, (JSONObject) null);
        } else {
            C6247tN.YFl(wwa, str, -2, (JSONObject) null);
        }
        if (interfaceC6844vc == null || !z3) {
            return;
        }
        interfaceC6844vc.YFl();
    }
}
