package com.bytedance.sdk.openadsdk.Wwa.YFl.YFl;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.C6708mn;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.google.android.gms.drive.DriveFile;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.tN */
/* JADX INFO: loaded from: classes10.dex */
public class C6290tN {
    private static Intent YFl(Context context, String str) {
        try {
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            if (!(context instanceof Activity)) {
                intent.addFlags(DriveFile.MODE_READ_ONLY);
            }
            return intent;
        } catch (Throwable th) {
            YoT.YFl("DeepLinkUtils", th.getMessage());
            return null;
        }
    }

    private static void YFl(Context context, Wwa wwa, Map<String, Object> map) {
        if (wwa != null && wwa.mo59257Ja() == 0) {
            map.put("auto_click", Boolean.valueOf(!wwa.AlY()));
        }
        map.put("can_query_install", Integer.valueOf(Sco.qsH(context) ? 1 : 0));
    }

    public static boolean YFl() {
        return com.bytedance.sdk.openadsdk.aIu.YFl.YFl("deeplink_utils_new", 0) == 1;
    }

    public static boolean YFl(Context context, String str, Wwa wwa, int i3, Map<String, Object> map, boolean z2) {
        String strYFl = Sco.YFl(wwa);
        com.bytedance.sdk.openadsdk.core.AlY.YFl(wwa, strYFl, 1, null);
        Intent intentYFl = YFl(context, str);
        if (TextUtils.isEmpty(str) || intentYFl == null) {
            com.bytedance.sdk.openadsdk.core.AlY.YFl(wwa, strYFl, -2, wwa.mo59237Bn().AlY());
            return false;
        }
        boolean zQsH = Sco.qsH(context);
        if (map == null) {
            map = new HashMap<>();
        }
        if (wwa != null && wwa.mo59257Ja() == 0) {
            map.put("auto_click", Boolean.valueOf(!wwa.AlY()));
        }
        map.put("can_query_install", Integer.valueOf(zQsH ? 1 : 0));
        map.put("url", str);
        if (zQsH) {
            Sco.C6961Sg c6961SgM60105Sg = Sco.m60105Sg(context, intentYFl);
            if (c6961SgM60105Sg.f67534Sg <= 0) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("intent", intentYFl.toString());
                    jSONObject.put("can_query_install", 1);
                } catch (Exception unused) {
                }
                com.bytedance.sdk.openadsdk.core.AlY.YFl(wwa, strYFl, -3, jSONObject);
                return false;
            }
            try {
                YFl(context, wwa, map);
                map.put("matched_count", Integer.valueOf(c6961SgM60105Sg.f67534Sg));
                ComponentName componentName = c6961SgM60105Sg.YFl;
                if (componentName != null) {
                    intentYFl.setComponent(componentName);
                }
            } catch (Throwable th) {
                YoT.YFl("DeepLinkUtils", th.getMessage());
            }
        }
        if (C6707lG.AlY().qsH()) {
            Sco.YFl(wwa, strYFl);
        }
        try {
            C6247tN.YFl(wwa, strYFl, "open_url_app", map);
            context.startActivity(intentYFl);
            com.bytedance.sdk.openadsdk.AlY.YoT.YFl().YFl(map).YFl(wwa, strYFl);
            C6247tN.YFl("dp_start_act_success", wwa, strYFl, map);
            return true;
        } catch (Throwable th2) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("exception", th2.getMessage());
                jSONObject2.put("intent", intentYFl.toString());
                jSONObject2.put("can_query_install", zQsH ? 1 : 0);
            } catch (Exception unused2) {
            }
            com.bytedance.sdk.openadsdk.core.AlY.YFl(wwa, strYFl, -4, jSONObject2);
            if (zQsH && !C6707lG.AlY().qsH()) {
                C6708mn.YFl(context, wwa.Cqy(), wwa, i3, strYFl, z2);
            }
            return false;
        }
    }
}
