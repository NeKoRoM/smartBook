package com.bytedance.sdk.openadsdk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.AttachUserData;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.MonitorCrash;
import com.bytedance.sdk.component.qsH.qsH;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.YoT;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc;
import com.bytedance.sdk.openadsdk.utils.C6963Sg;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.json.C12918ad;
import com.json.C14107tj;
import com.json.C14170v8;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public class ApmHelper {
    private static boolean AlY;
    private static YFl DSW;
    private static volatile boolean YFl;

    /* JADX INFO: renamed from: tN */
    private static String f65192tN;

    /* JADX INFO: renamed from: vc */
    private static InterfaceC6262Sg f65193vc;

    /* JADX INFO: renamed from: Sg */
    private static final AtomicBoolean f65191Sg = new AtomicBoolean(false);

    /* JADX INFO: renamed from: wN */
    private static boolean f65194wN = false;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.ApmHelper$Sg */
    /* JADX INFO: loaded from: classes9.dex */
    private interface InterfaceC6262Sg {
        void YFl(String str, String str2, Throwable th);
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static class YFl {

        /* JADX INFO: renamed from: Sg */
        public final String f65199Sg;
        public final String YFl;

        /* JADX INFO: renamed from: tN */
        public final Throwable f65200tN;

        public YFl(String str, String str2, Throwable th) {
            this.YFl = str;
            this.f65199Sg = str2;
            this.f65200tN = th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void AlY(final String str) {
        final Wwa wwaYFl = C6963Sg.YFl();
        if (wwaYFl != null) {
            String strYFl = Sco.YFl(wwaYFl);
            if (TextUtils.isEmpty(strYFl)) {
                return;
            }
            C6247tN.YFl(System.currentTimeMillis(), wwaYFl, strYFl, "sdk_crash_info", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.2
                @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
                public JSONObject YFl() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("type", str);
                        jSONObject2.put("material", com.bytedance.sdk.component.utils.YFl.YFl(wwaYFl.mo59336ni()).toString());
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (JSONException unused) {
                    }
                    return jSONObject;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, String> NjR() {
        HashMap map = new HashMap();
        Wwa wwaYFl = C6963Sg.YFl();
        if (wwaYFl != null) {
            map.put("adType", String.valueOf(wwaYFl.JGG()));
            map.put(C14107tj.SESSION_HISTORY_KEY_AD_ID, String.valueOf(wwaYFl.mo59337oa()));
            map.put(BidResponsedEx.KEY_CID, wwaYFl.mo59374zz());
            map.put("reqId", wwaYFl.ivp());
            map.put("rit", wwaYFl.UZM("-1"));
            int iUZM = wwaYFl.UZM();
            if (wwaYFl.mo59266Ne() != 2) {
                iUZM = -1;
            }
            map.put("render_type", String.valueOf(iUZM));
        }
        return map;
    }

    /* JADX INFO: renamed from: Sg */
    private static void m57959Sg(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        C6707lG.m59192tN().YFl(m57963tN(str), "https://" + str2 + "/monitor/collect/c/session?version_code=6304&device_platform=android&aid=10000001");
    }

    public static void initApm(final Context context, final InitConfig initConfig) {
        if (f65191Sg.compareAndSet(false, true) && !YFl) {
            C6979mn.YFl(new qsH("init-apm") { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!ApmHelper.YFl) {
                        InterfaceC6798vc interfaceC6798vcAlY = C6707lG.AlY();
                        boolean unused = ApmHelper.AlY = interfaceC6798vcAlY.mo59661ko();
                        if (ApmHelper.AlY && !TextUtils.isEmpty(interfaceC6798vcAlY.mo59686zB())) {
                            String unused2 = ApmHelper.f65192tN = initConfig.getAppId();
                            String[] strArr = {"com.bytedance.sdk.component", "com.bytedance.sdk.mediation", BuildConfig.LIBRARY_PACKAGE_NAME, "com.com.bytedance.overseas.sdk", "com.pgl.ssdk", "com.bykv.vk", "com.iab.omid.library.bytedance2", "com.bytedance.adsdk"};
                            String strYFl = YoT.YFl(context);
                            String strMo59686zB = interfaceC6798vcAlY.mo59686zB();
                            try {
                                final MonitorCrash monitorCrashInitSDK = MonitorCrash.initSDK(context, "10000001", 6304L, BuildConfig.VERSION_NAME, strArr);
                                monitorCrashInitSDK.setCustomDataCallback(new AttachUserData() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.1
                                    @Override // com.apm.insight.AttachUserData
                                    @Nullable
                                    public Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                                        Map<? extends String, ? extends String> mapNjR = ApmHelper.NjR();
                                        if (mapNjR.containsKey("render_type")) {
                                            monitorCrashInitSDK.addTags("render_type", mapNjR.get("render_type"));
                                        } else {
                                            monitorCrashInitSDK.addTags("render_type", "-2");
                                        }
                                        return mapNjR;
                                    }
                                });
                                if (interfaceC6798vcAlY.mo59658in()) {
                                    monitorCrashInitSDK.config().setSoList(new String[]{"libnms.so", "libtobEmbedPagEncrypt.so", "libtt_ugen_yoga.so"});
                                }
                                monitorCrashInitSDK.config().setDeviceId(strYFl);
                                monitorCrashInitSDK.setReportUrl(strMo59686zB);
                                monitorCrashInitSDK.addTags("host_appid", ApmHelper.f65192tN);
                                monitorCrashInitSDK.addTags("sdk_version", BuildConfig.VERSION_NAME);
                                InterfaceC6262Sg unused3 = ApmHelper.f65193vc = new InterfaceC6262Sg() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.2
                                    @Override // com.bytedance.sdk.openadsdk.ApmHelper.InterfaceC6262Sg
                                    public void YFl(String str, String str2, Throwable th) {
                                        monitorCrashInitSDK.reportCustomErr(str, str2, th);
                                    }
                                };
                                boolean unused4 = ApmHelper.YFl = true;
                                ApmHelper.m57964tN(strYFl, strMo59686zB);
                                monitorCrashInitSDK.registerCrashCallback(new ICrashCallback() { // from class: com.bytedance.sdk.openadsdk.ApmHelper.1.3
                                    @Override // com.apm.insight.ICrashCallback
                                    public void onCrash(@NonNull CrashType crashType, @Nullable String str, @Nullable Thread thread) {
                                        if (!ApmHelper.f65194wN) {
                                            ApmHelper.AlY(crashType.getName());
                                        }
                                        boolean unused5 = ApmHelper.f65194wN = true;
                                    }
                                }, CrashType.ALL);
                                YFl yFl = ApmHelper.DSW;
                                YFl unused5 = ApmHelper.DSW = null;
                                if (yFl != null) {
                                    ApmHelper.f65193vc.YFl(yFl.YFl, yFl.f65199Sg, yFl.f65200tN);
                                }
                            } catch (Throwable unused6) {
                                boolean unused7 = ApmHelper.YFl = false;
                            }
                        }
                    }
                    ApmHelper.f65191Sg.set(false);
                }
            });
        }
    }

    public static boolean isIsInit() {
        return YFl;
    }

    public static void reportCustomError(String str, String str2, Throwable th) {
        InterfaceC6262Sg interfaceC6262Sg = f65193vc;
        if (interfaceC6262Sg != null) {
            interfaceC6262Sg.YFl(str, str2, th);
        } else {
            DSW = new YFl(str, str2, th);
        }
    }

    public static void reportPvFromBackGround() {
        if (AlY) {
            m57959Sg(YoT.YFl(C6707lG.YFl()), C6707lG.AlY().mo59686zB());
        }
    }

    /* JADX INFO: renamed from: tN */
    private static JSONObject m57963tN(String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject3.put("host_app_id", f65192tN);
            jSONObject2.putOpt("custom", jSONObject3);
            jSONObject2.put(C12918ad.f95495y, C14170v8.f103965d);
            jSONObject2.put(CommonUrlParts.OS_VERSION, Build.VERSION.RELEASE);
            jSONObject2.put("device_model", Build.MODEL);
            jSONObject2.put("device_brand", Build.BRAND);
            jSONObject2.put("sdk_version_name", "0.0.5");
            jSONObject2.put(C14107tj.SESSION_HISTORY_KEY_AD_ID, "10000001");
            jSONObject2.put("update_version_code", BuildConfig.VERSION_CODE);
            jSONObject2.put("bd_did", str);
            jSONObject.putOpt("header", jSONObject2);
            jSONObject.putOpt("local_time", Long.valueOf(System.currentTimeMillis()));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(new JSONObject().put("local_time_ms", System.currentTimeMillis()));
            jSONObject.putOpt("launch", jSONArray);
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("ApmHelper", e3.getMessage());
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: tN */
    public static void m57964tN(String str, String str2) {
        m57959Sg(str, str2);
    }
}
