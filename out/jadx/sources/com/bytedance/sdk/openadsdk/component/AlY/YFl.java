package com.bytedance.sdk.openadsdk.component.AlY;

import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.model.C6714bZ;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.AlY;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import com.bytedance.sdk.openadsdk.utils.C6987zB;
import com.json.C13467f5;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class YFl {
    /* JADX INFO: renamed from: Sg */
    public static void m58293Sg(Wwa wwa) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("openad_creative_type", Wwa.m59383wN(wwa) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException e3) {
            YoT.YFl("TTAppOpenAdReport", "reportCacheLoss json error", e3);
        }
        C6247tN.AlY(wwa, "cache_loss", jSONObject);
    }

    /* JADX INFO: renamed from: Sg */
    public static void m58294Sg(Wwa wwa, long j3, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("size", wwa.BPI().m55716K());
            jSONObject.put("video_duration", wwa.BPI().m55713H());
            jSONObject.put(C13467f5.f100133t, z2 ? 1 : 2);
        } catch (JSONException unused) {
        }
        C6247tN.YFl(wwa, "download_video_duration", j3, jSONObject);
    }

    public static void YFl(final int i3, final int i4) {
        C6897tN.YFl("openad_load_ad_timeout", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.component.AlY.YFl.1
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timeout_type", i3);
                jSONObject.put("user_timeout_time", i4);
                return AlY.m59839Sg().YFl("openad_load_ad_timeout").m59842Sg(jSONObject.toString());
            }
        });
    }

    public static void YFl(Wwa wwa) {
        C6247tN.AlY(wwa, "cache_expire", (JSONObject) null);
    }

    public static void YFl(Wwa wwa, int i3, int i4, float f3) {
        JSONObject jSONObject = new JSONObject();
        try {
            YFl(jSONObject, wwa);
            jSONObject.put("openad_creative_type", Wwa.m59383wN(wwa) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("skip_time", i3);
            jSONObject.put("skip_show_time", i4);
            jSONObject.put("total_time", f3);
        } catch (JSONException e3) {
            YoT.YFl("TTAppOpenAdReport", "reportSkip json error", e3);
        }
        C6247tN.YFl(wwa, "skip", i3, jSONObject);
    }

    public static void YFl(Wwa wwa, int i3, C6714bZ c6714bZ) {
        JSONObject jSONObject = new JSONObject();
        long jM59418vc = 0;
        try {
            jSONObject.put("openad_creative_type", Wwa.m59383wN(wwa) ? "video_normal_ad" : "image_normal_ad");
            jSONObject.put("open_ad_cache_type", i3);
            if (c6714bZ != null) {
                c6714bZ.m59416Sg(C6987zB.YFl());
                YFl(jSONObject, wwa);
                jSONObject.put("client_start_time", c6714bZ.m59415Sg());
                jSONObject.put("sever_time", c6714bZ.AlY());
                jSONObject.put("network_time", c6714bZ.m59417tN());
                jSONObject.put("client_end_time", c6714bZ.m59419wN());
                jSONObject.put("download_resource_duration", c6714bZ.DSW());
                jSONObject.put("resource_source", c6714bZ.qsH());
                jSONObject.put("is_bidding", c6714bZ.YFl ? 1 : 0);
                if (c6714bZ.YFl) {
                    jSONObject.put("load_wait_time", c6714bZ.f66721Sg);
                }
                jM59418vc = c6714bZ.m59418vc();
            }
        } catch (JSONException e3) {
            YoT.YFl("TTAppOpenAdReport", "reportLoadNetDuration json error", e3);
        }
        C6247tN.YFl(wwa, "load_net_duration", jM59418vc, jSONObject);
    }

    public static void YFl(Wwa wwa, long j3) {
        JSONObject jSONObject = new JSONObject();
        try {
            YFl(jSONObject, wwa);
            jSONObject.put("openad_creative_type", Wwa.m59383wN(wwa) ? "video_normal_ad" : "image_normal_ad");
        } catch (JSONException unused) {
            YoT.YFl("TTAppOpenAdReport", "reportLoadCacheDuration json error");
        }
        C6247tN.YFl(wwa, "load_cache_duration", j3, jSONObject);
    }

    public static void YFl(Wwa wwa, long j3, float f3, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            YFl(jSONObject, wwa);
            jSONObject.put("openad_creative_type", Wwa.m59383wN(wwa) ? "video_normal_ad" : "image_normal_ad");
            if (z2) {
                double d3 = f3;
                jSONObject.put("video_duration", d3);
                jSONObject.put("video_percent", (int) (((j3 * 1.0d) / 10.0d) / d3));
            } else {
                jSONObject.put("image_duration", f3);
            }
        } catch (JSONException e3) {
            YoT.YFl("TTAppOpenAdReport", "reportDestroy json error", e3);
        }
        C6247tN.AlY(wwa, "destroy", jSONObject);
    }

    public static void YFl(Wwa wwa, long j3, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C13467f5.f100133t, z2 ? 1 : 2);
        } catch (JSONException unused) {
        }
        C6247tN.YFl(wwa, "download_image_duration", j3, jSONObject);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    private static void YFl(JSONObject jSONObject, Wwa wwa) {
        int i3;
        if (wwa != null) {
            try {
                if (wwa.mo59293Zu()) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
            } catch (JSONException e3) {
                YoT.YFl("TTAppOpenAdReport", e3.getMessage());
                return;
            }
        } else {
            i3 = 0;
        }
        jSONObject.put("is_icon_only", i3);
    }
}
