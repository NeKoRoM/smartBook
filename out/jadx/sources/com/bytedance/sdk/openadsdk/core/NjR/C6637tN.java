package com.bytedance.sdk.openadsdk.core.NjR;

import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.sdk.component.utils.C6136wN;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.json.C14332zm;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.NjR.tN */
/* JADX INFO: loaded from: classes14.dex */
public class C6637tN {
    private static boolean YFl;

    public static String AlY() {
        return C6707lG.AlY().fIu() ? C6632Sg.m58929Sg().m58934wN() : "";
    }

    public static String DSW() {
        if (C6707lG.AlY().fIu()) {
            return C6632Sg.m58929Sg().AlY();
        }
        return null;
    }

    /* JADX INFO: renamed from: Sg */
    public static void m58943Sg() {
        if (C6707lG.AlY().fIu()) {
            C6632Sg.m58929Sg().YFl();
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static void m58944Sg(String str) {
        if (TextUtils.isEmpty(str) || !C6707lG.AlY().fIu()) {
            return;
        }
        C6632Sg.m58929Sg().m58930Sg(str);
    }

    public static Map<String, String> YFl(String str, String str2) {
        if (C6707lG.AlY().fIu()) {
            return C6632Sg.m58929Sg().YFl(str, str2 != null ? str2.getBytes() : new byte[0]);
        }
        return new HashMap();
    }

    public static void YFl() {
        if (!YFl && C6707lG.AlY().fIu()) {
            C6632Sg.m58929Sg();
            YFl = C6632Sg.m58929Sg().m58932tN();
        }
    }

    public static void YFl(MotionEvent motionEvent) {
        if (C6707lG.AlY().fIu()) {
            C6632Sg.m58929Sg().YFl(motionEvent);
        }
    }

    public static void YFl(String str) {
        if (TextUtils.isEmpty(str) && C6707lG.AlY().fIu()) {
            C6632Sg.m58929Sg().YFl(str);
        }
    }

    public static void YFl(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            if (!C6707lG.AlY().fIu()) {
                jSONObject.put("pglx", "6");
                return;
            }
            YFl();
            if (m58946vc() != 0) {
                jSONObject.put("pglx", String.valueOf(m58946vc()));
                return;
            }
            jSONObject.put("sec_did", C6632Sg.m58929Sg().AlY());
            String strYFl = C6136wN.YFl(jSONObject.toString());
            Map<String, String> mapYFl = C6632Sg.m58929Sg().YFl("https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250", strYFl != null ? strYFl.getBytes() : new byte[0]);
            if (mapYFl == null || mapYFl.size() <= 0) {
                jSONObject.put("pglx", "8");
            } else {
                for (String str : mapYFl.keySet()) {
                    jSONObject.put(str, mapYFl.get(str));
                }
                jSONObject.put("url", "https://api16-access-sg.pangle.io/api/ad/union/sdk/get_ads/?aid=1371&device_platform=android&version_code=4250");
                jSONObject.put("pangle_m", strYFl);
            }
            jSONObject.put("ec", C6632Sg.m58929Sg().m58933vc());
        } catch (Throwable th) {
            YoT.YFl("SecSdkHelperUtil", th.getMessage());
            try {
                jSONObject.put("pglx", C14332zm.f104889e);
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: tN */
    public static void m58945tN() {
        if (C6707lG.AlY().fIu()) {
            C6632Sg.m58929Sg().m58931tN("AdShow");
        }
    }

    /* JADX INFO: renamed from: vc */
    public static int m58946vc() {
        if (C6707lG.AlY().fIu()) {
            return C6632Sg.m58929Sg().DSW();
        }
        return 6;
    }

    /* JADX INFO: renamed from: wN */
    public static long m58947wN() {
        if (C6707lG.AlY().fIu()) {
            return C6632Sg.m58929Sg().m58933vc();
        }
        return 0L;
    }
}
