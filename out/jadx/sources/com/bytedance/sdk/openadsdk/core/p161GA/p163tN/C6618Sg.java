package com.bytedance.sdk.openadsdk.core.p161GA.p163tN;

import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.GA.tN.Sg */
/* JADX INFO: loaded from: classes12.dex */
public class C6618Sg {
    public static void YFl(Wwa wwa) {
        if (C6711Ne.m59213Sg(wwa)) {
            C6247tN.m57909Sg(wwa, "playable_preload", "preload_start", (JSONObject) null);
        }
    }

    public static void YFl(Wwa wwa, int i3, String str) {
        if (wwa != null) {
            if (C6711Ne.m59219tN(wwa) || C6711Ne.m59213Sg(wwa)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", i3);
                    jSONObject.put("error_reason", str);
                } catch (JSONException e3) {
                    YoT.YFl("PlayableEvent", "onFail json error", e3);
                }
                C6247tN.m57909Sg(wwa, "playable_preload", "preload_fail", jSONObject);
            }
        }
    }

    public static void YFl(Wwa wwa, long j3, long j4) {
        if (wwa != null) {
            if (C6711Ne.m59219tN(wwa) || C6711Ne.m59213Sg(wwa)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("loadzip_success_time", j3);
                    jSONObject.put("unzip_success_time", j4);
                } catch (JSONException e3) {
                    YoT.YFl("PlayableEvent", "onSuccess json error", e3);
                }
                C6247tN.m57909Sg(wwa, "playable_preload", "preload_success", jSONObject);
            }
        }
    }
}
