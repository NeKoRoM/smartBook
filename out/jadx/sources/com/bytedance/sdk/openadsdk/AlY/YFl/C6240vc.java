package com.bytedance.sdk.openadsdk.AlY.YFl;

import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.YFl.vc */
/* JADX INFO: loaded from: classes5.dex */
public class C6240vc {
    public static AtomicInteger YFl = new AtomicInteger(0);

    /* JADX INFO: renamed from: Sg */
    public static AtomicInteger f64994Sg = new AtomicInteger(0);

    /* JADX INFO: renamed from: tN */
    public static AtomicInteger f64995tN = new AtomicInteger(0);
    public static AtomicInteger AlY = new AtomicInteger(0);

    /* JADX INFO: renamed from: wN */
    public static AtomicInteger f64997wN = new AtomicInteger(0);

    /* JADX INFO: renamed from: vc */
    public static AtomicInteger f64996vc = new AtomicInteger(0);
    public static AtomicInteger DSW = new AtomicInteger(0);
    public static AtomicInteger qsH = new AtomicInteger(0);
    public static AtomicInteger NjR = new AtomicInteger(0);

    public static JSONObject AlY() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("load_times", YFl.get());
            jSONObject.put("load_success", f64994Sg.get());
            jSONObject.put("load_fail", f64995tN.get());
            jSONObject.put("load_fail_in_background", NjR.get());
            jSONObject.put("load_success_and_parse_success", AlY.get());
            jSONObject.put("load_success_and_parse_fail", f64997wN.get());
            jSONObject.put("load_success_and_no_ad", f64996vc.get());
            jSONObject.put("load_fail_by_no_net", DSW.get());
            jSONObject.put("load_fail_by_io", qsH.get());
            jSONObject.put("load_get_ad_version", BuildConfig.VERSION_CODE);
            return jSONObject;
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57875Sg() {
        try {
            C6897tN.YFl().YFl("pangle_sdk_get_ad_track", com.bytedance.sdk.openadsdk.multipro.AlY.YFl.m59807Sg("tt_sdk_event_get_ad", "get_ad_event_key", ""));
            com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("tt_sdk_event_get_ad");
        } catch (Throwable unused) {
        }
    }

    public static void YFl() {
        try {
            long jYFl = com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("tt_sdk_event_get_ad", "get_ad_event_time_key", 0L);
            if (jYFl > 0 && System.currentTimeMillis() - jYFl >= 86400000) {
                m57875Sg();
                com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));
                return;
            }
            if (jYFl <= 0 || jYFl > System.currentTimeMillis()) {
                com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));
            }
            JSONObject jSONObject = new JSONObject(com.bytedance.sdk.openadsdk.multipro.AlY.YFl.m59807Sg("tt_sdk_event_get_ad", "get_ad_event_key", ""));
            int iOptInt = jSONObject.optInt("load_get_ad_version", 0);
            if (iOptInt >= 5702 && (iOptInt < 5800 || iOptInt >= 5802)) {
                YFl.addAndGet(jSONObject.optInt("load_times"));
                f64994Sg.addAndGet(jSONObject.optInt("load_success"));
                f64995tN.addAndGet(jSONObject.optInt("load_fail"));
                AlY.addAndGet(jSONObject.optInt("load_success_and_parse_success"));
                f64997wN.addAndGet(jSONObject.optInt("load_success_and_parse_fail"));
                f64996vc.addAndGet(jSONObject.optInt("load_success_and_no_ad"));
                DSW.addAndGet(jSONObject.optInt("load_fail_by_no_net"));
                qsH.addAndGet(jSONObject.optInt("load_fail_by_io"));
                NjR.addAndGet(jSONObject.optInt("load_fail_in_background"));
                return;
            }
            com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("tt_sdk_event_get_ad");
        } catch (Throwable unused) {
        }
    }

    public static void YFl(int i3, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i3);
            jSONObject.put(NotificationCompat.CATEGORY_MESSAGE, str);
            C6897tN.YFl().YFl("pangle_sdk_client_load_error", jSONObject);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: tN */
    public static void m57876tN() {
        try {
            com.bytedance.sdk.openadsdk.multipro.AlY.YFl.YFl("tt_sdk_event_get_ad", "get_ad_event_key", AlY().toString());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: wN */
    public static void m57877wN() {
        try {
            if (DeviceUtils.m60056Sg()) {
                return;
            }
            NjR.incrementAndGet();
        } catch (Throwable unused) {
        }
    }
}
