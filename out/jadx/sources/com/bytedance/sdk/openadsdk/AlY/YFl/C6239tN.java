package com.bytedance.sdk.openadsdk.AlY.YFl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.JProtect;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.AlY.C6248vc;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc;
import com.bytedance.sdk.openadsdk.utils.C6957GS;
import com.bytedance.sdk.openadsdk.utils.C6969YI;
import com.bytedance.sdk.openadsdk.utils.C6973bZ;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.bytedance.sdk.openadsdk.utils.wXo;
import com.json.C12918ad;
import com.json.C14107tj;
import com.json.C14170v8;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.YFl.tN */
/* JADX INFO: loaded from: classes9.dex */
public class C6239tN {
    private final boolean AlY;

    /* JADX INFO: renamed from: Sg */
    private int f64991Sg;
    private long YFl;

    /* JADX INFO: renamed from: tN */
    private final Context f64992tN;

    /* JADX INFO: renamed from: wN */
    private final String f64993wN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.YFl.tN$YFl */
    private static class YFl {
        private static final C6239tN YFl = new C6239tN();
    }

    private C6239tN() {
        this.AlY = m57870tN();
        this.f64992tN = C6707lG.YFl().getApplicationContext();
        this.f64993wN = m57872wN();
    }

    private int AlY() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    public static C6239tN YFl() {
        return YFl.YFl;
    }

    private String YFl(int i3) {
        if (i3 == 120) {
            return "ldpi";
        }
        if (i3 == 160) {
            return "mdpi";
        }
        if (i3 == 240) {
            return "hdpi";
        }
        if (i3 == 320) {
            return "xhdpi";
        }
        if (i3 != 480) {
            return i3 != 640 ? "mdpi" : "xxxhdpi";
        }
        return "xxhdpi";
    }

    private String YFl(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return telephonyManager == null ? "" : telephonyManager.getSimOperator();
        } catch (Throwable unused) {
            return "";
        }
    }

    private void YFl(com.bytedance.sdk.openadsdk.AlY.YFl yFl, boolean z2) {
        if (yFl == null) {
            return;
        }
        try {
            String strOptString = z2 ? yFl.mo57846tN().optJSONObject("params").optString("log_extra", "") : yFl.mo57846tN().optString("log_extra", "");
            long jYFl = Wwa.YFl(strOptString);
            int iAlY = Wwa.AlY(strOptString);
            if (jYFl == 0) {
                jYFl = this.YFl;
            }
            this.YFl = jYFl;
            if (iAlY == 0) {
                iAlY = this.f64991Sg;
            }
            this.f64991Sg = iAlY;
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("AdLogParamsGenerate", "getInfoFromLogExtra exception", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: tN */
    private boolean m57870tN() {
        try {
            return new File("/system/bin/su").exists() || new File("/system/xbin/su").exists();
        } catch (Exception unused) {
            return false;
        }
    }

    @JProtect
    /* JADX INFO: renamed from: vc */
    private String m57871vc() {
        StringBuilder sb = new StringBuilder();
        try {
            if (C6973bZ.m60165wN()) {
                sb.append("MIUI-");
            } else if (C6973bZ.m60157Sg()) {
                sb.append("FLYME-");
            } else {
                String strPDU = C6973bZ.pDU();
                if (C6973bZ.YFl(strPDU)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(strPDU)) {
                    sb.append(strPDU);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: wN */
    private String m57872wN() {
        if (DeviceUtils.m60067tN(this.f64992tN)) {
            return "tv";
        }
        return DeviceUtils.m60057Sg(this.f64992tN) ? "android_pad" : "android";
    }

    /* JADX INFO: renamed from: Sg */
    public List<com.bytedance.sdk.openadsdk.AlY.YFl> m57873Sg(List<com.bytedance.sdk.openadsdk.AlY.YFl> list) {
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.AlY.YFl yFl : list) {
            try {
                JSONObject jSONObjectMo57846tN = yFl.mo57846tN();
                jSONObjectMo57846tN.putOpt("_ad_staging_flag", 1);
                arrayList.add(new com.bytedance.sdk.openadsdk.AlY.YFl(yFl.YFl, jSONObjectMo57846tN));
            } catch (Exception e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("AdLogParamsGenerate", e3.getMessage());
            }
        }
        return arrayList;
    }

    @SuppressLint({"HardwareIds"})
    @JProtect
    /* JADX INFO: renamed from: Sg */
    public JSONObject m57874Sg() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C12918ad.f95425U, Sco.m60122tN());
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("app_version", Sco.DSW());
            jSONObject.put("sim_op", YFl(this.f64992tN));
            jSONObject.put("root", this.AlY ? 1 : 0);
            jSONObject.put("timezone", AlY());
            jSONObject.put("access", wXo.YFl(this.f64992tN));
            jSONObject.put(C12918ad.f95495y, C14170v8.f103965d);
            jSONObject.put(CommonUrlParts.OS_VERSION, Build.VERSION.RELEASE);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put(CommonUrlParts.DEVICE_TYPE, this.f64993wN);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put("language", Locale.getDefault().getLanguage());
            jSONObject.put("resolution", C6957GS.AlY(this.f64992tN) + "x" + C6957GS.m60089tN(this.f64992tN));
            jSONObject.put("display_density", YFl(C6957GS.DSW(this.f64992tN)));
            jSONObject.put("density_dpi", C6957GS.DSW(this.f64992tN));
            jSONObject.put(C14107tj.SESSION_HISTORY_KEY_AD_ID, "1371");
            jSONObject.put("device_id", com.bytedance.sdk.openadsdk.core.YoT.YFl(this.f64992tN));
            jSONObject.put("rom", m57871vc());
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("ut", this.f64991Sg);
            jSONObject.put("uid", this.YFl);
            jSONObject.put("google_aid", com.bytedance.sdk.openadsdk.Wwa.YFl.p152Sg.YFl.YFl().m58006Sg());
            jSONObject.put("locale_language", DeviceUtils.AlY());
            jSONObject.put("screen_bright", Math.ceil(DeviceUtils.m60070wN() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", !DeviceUtils.m60056Sg() ? 1 : 0);
            InterfaceC6798vc interfaceC6798vcAlY = C6707lG.AlY();
            jSONObject.put("force_language", C6133qO.YFl(this.f64992tN, "tt_choose_language"));
            if (interfaceC6798vcAlY.dXO("mnc")) {
                jSONObject.put("mnc", C6969YI.m60142tN());
            }
            if (interfaceC6798vcAlY.dXO("mcc")) {
                jSONObject.put("mcc", C6969YI.m60141Sg());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String YFl(List<com.bytedance.sdk.openadsdk.AlY.YFl> list) {
        return Sco.m60133wN((list.size() <= 0 || list.get(0) == null || list.get(0).mo57846tN() == null) ? "" : list.get(0).mo57846tN().optString("app_log_url"));
    }

    public List<com.bytedance.sdk.openadsdk.AlY.YFl> YFl(List<com.bytedance.sdk.openadsdk.AlY.YFl> list, boolean z2) {
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.AlY.YFl yFl : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObjectMo57846tN = yFl.mo57846tN();
                jSONObject.putOpt(NotificationCompat.CATEGORY_EVENT, jSONObjectMo57846tN.optString("label"));
                long jOptLong = jSONObjectMo57846tN.optLong("event_ts", System.currentTimeMillis());
                jSONObject.putOpt("local_time_ms", Long.valueOf(jOptLong));
                jSONObject.putOpt("datetime", C6248vc.f65149tN.format(new Date(jOptLong)));
                JSONObject jSONObject2 = new JSONObject();
                Iterator<String> itKeys = jSONObjectMo57846tN.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!TextUtils.equals(next, "label")) {
                        jSONObject2.putOpt(next, jSONObjectMo57846tN.opt(next));
                    }
                }
                if (z2) {
                    jSONObject2.putOpt("_ad_staging_flag", 3);
                }
                jSONObject.putOpt("params", jSONObject2);
                arrayList.add(new C6248vc(yFl.YFl, jSONObject));
            } catch (Exception e3) {
                com.bytedance.sdk.component.utils.YoT.YFl("AdLogParamsGenerate", e3.getMessage());
            }
        }
        return arrayList;
    }

    public JSONObject YFl(List<com.bytedance.sdk.openadsdk.AlY.YFl> list, long j3, JSONObject jSONObject, boolean z2) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            YFl(list.get(0), z2);
            jSONObject2.put("header", jSONObject);
            JSONArray jSONArray = new JSONArray();
            Iterator<com.bytedance.sdk.openadsdk.AlY.YFl> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().YFl(z2));
            }
            if (z2) {
                jSONObject2.put("event_v3", jSONArray);
                jSONObject2.put("magic_tag", "ss_app_log");
            } else {
                jSONObject2.put(NotificationCompat.CATEGORY_EVENT, jSONArray);
            }
            jSONObject2.put("_gen_time", j3);
            jSONObject2.put("local_time", j3 / 1000);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }
}
