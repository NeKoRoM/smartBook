package com.bytedance.sdk.openadsdk.AlY;

import android.app.Application;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.WorkerThread;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.bykv.p040vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.openadsdk.DSW.C6263Sg;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.DSW.C6593tN;
import com.bytedance.sdk.openadsdk.core.NjR.C6637tN;
import com.bytedance.sdk.openadsdk.core.VOe;
import com.bytedance.sdk.openadsdk.core.YoT.p166Sg.C6649tN;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.C6717nc;
import com.bytedance.sdk.openadsdk.core.model.UZM;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.pDU.YFl.C6894Sg;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.C6987zB;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.bytedance.sdk.openadsdk.utils.aIu;
import com.json.C13467f5;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.pgl.ssdk.ces.out.DungeonFlag;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.tN */
/* JADX INFO: loaded from: classes10.dex */
public class C6247tN {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.tN$YFl */
    /* JADX INFO: loaded from: classes3.dex */
    public static class YFl {
        public static void YFl(final int i3, final int i4, final int i5, final int i6, final Wwa wwa, String str, final int i7) {
            if (str == null || TextUtils.isEmpty(wwa.DjU())) {
                return;
            }
            C6247tN.YFl(System.currentTimeMillis(), wwa, str, "landing_page_resource_detail", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.YFl.4
                @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
                public JSONObject YFl() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("next_url", wwa.Cqy());
                        jSONObject2.put("channel_name", wwa.DjU());
                        jSONObject2.put("preload_status", i3 <= 0 ? 0 : 2);
                        jSONObject2.put("first_page", i7);
                        jSONObject2.put("preload_h5_type", wwa.rnG());
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("channel_response", i3);
                        jSONObject3.put("failResourceCount", i4);
                        jSONObject3.put("successCount", i5);
                        jSONObject3.put("failCount", i6);
                        jSONObject2.put("resource_info", jSONObject3);
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    }
                    return jSONObject;
                }
            });
        }

        public static void YFl(final int i3, final int i4, Wwa wwa) {
            String strYFl = Sco.YFl(wwa);
            if (strYFl == null) {
                return;
            }
            C6247tN.YFl(System.currentTimeMillis(), wwa, strYFl + "_landingpage", "local_res_hit_rate", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.YFl.2
                @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
                public JSONObject YFl() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("all_times", i4);
                        jSONObject2.put("hit_times", i3);
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    }
                    return jSONObject;
                }
            });
        }

        public static void YFl(final long j3, final Wwa wwa, String str, final ILoader iLoader, final String str2) {
            if (str == null) {
                return;
            }
            C6247tN.YFl(System.currentTimeMillis(), wwa, str, "landingpage_init", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.YFl.3
                @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
                public JSONObject YFl() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        int iYFl = C6263Sg.YFl().YFl(iLoader, str2);
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObject3 = new JSONObject();
                        int i3 = 0;
                        jSONObject3.put(Wwa.f66698Sg, wwa.mo59311iY() ? 1 : 0);
                        jSONObject2.put("pag_json_data", jSONObject3.toString());
                        jSONObject2.put("url", wwa.Cqy());
                        jSONObject2.put("channel_name", wwa.DjU());
                        if (!TextUtils.isEmpty(wwa.DjU()) && iYFl > 0) {
                            i3 = 1;
                        }
                        jSONObject2.put("interceptor_status", i3);
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("resource_count", iYFl);
                        jSONObject2.put("resource_info", jSONObject4);
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, j3);
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.localResHitRate error", th);
                    }
                    return jSONObject;
                }
            });
        }

        public static void YFl(String str, final JSONObject jSONObject, Wwa wwa) {
            String strYFl = Sco.YFl(wwa);
            if (strYFl == null) {
                return;
            }
            C6247tN.YFl(System.currentTimeMillis(), wwa, strYFl + "_landingpage", str, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.YFl.1
                @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
                public JSONObject YFl() {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                    } catch (Throwable th) {
                        Log.d("TTAD.AdEvent", "Gecko.loadEvent error", th);
                    }
                    return jSONObject2;
                }
            });
        }
    }

    public static void AlY(Wwa wwa, final com.bytedance.sdk.openadsdk.pDU.YFl.YFl yFl, final String str) {
        YFl(System.currentTimeMillis(), wwa, str, "web_behavior_scroll", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.27
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", yFl.m59870tN());
                    jSONObject2.put("current_url_index", yFl.AlY());
                    jSONObject2.put("trigger_scroll_x", yFl.NjR());
                    jSONObject2.put("trigger_scroll_y", yFl.m59867nc());
                    jSONObject2.put("arbi_offset_y", yFl.m59865eT());
                    jSONObject2.put("scroll_type", yFl.YoT());
                    jSONObject2.put("scroll_duration", yFl.m59860GA());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    aIu.m60149Sg("TTAD.AdEvent", "onWebBehaviorScroll", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    @DungeonFlag
    private static void AlY(final Wwa wwa, final String str, final String str2, final JSONObject jSONObject) {
        if (wwa == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (wwa.mo59250GT() && C13467f5.f100134u.equals(str)) {
            return;
        }
        if (C13467f5.f100134u.equals(str)) {
            wwa.qsH(true);
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        YFl(new com.bytedance.sdk.component.qsH.qsH("onShow") { // from class: com.bytedance.sdk.openadsdk.AlY.tN.46
            @Override // java.lang.Runnable
            public void run() {
                C6247tN.YFl(jCurrentTimeMillis, wwa, str2, str, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.46.1
                    @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
                    public JSONObject YFl() {
                        Object obj;
                        try {
                            VOe.m58967Sg(wwa);
                            String strYFl = C6707lG.AlY().uGS() ? com.bytedance.sdk.openadsdk.core.NjR.YFl.YFl.YFl((Application) C6707lG.YFl()).YFl(str2, DeviceUtils.YFl(), wwa.mo59319kU()) : "none";
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                AnonymousClass46 anonymousClass46 = AnonymousClass46.this;
                                JSONObject jSONObject3 = jSONObject;
                                if (jSONObject3 != null) {
                                    jSONObject3.put("interaction_method", wwa.mo59322lG());
                                    AnonymousClass46 anonymousClass47 = AnonymousClass46.this;
                                    jSONObject.put("real_interaction_method", wwa.rkt());
                                    jSONObject.put("video_skip_result", C6707lG.AlY().mo59626GA(String.valueOf(wwa.mo59319kU())));
                                    jSONObject.put("au_show", strYFl);
                                    AnonymousClass46 anonymousClass48 = AnonymousClass46.this;
                                    com.bytedance.sdk.openadsdk.p185qO.YFl.YFl.YFl(wwa, jSONObject);
                                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                                } else {
                                    JSONObject jSONObject4 = new JSONObject();
                                    jSONObject4.put("interaction_method", wwa.mo59322lG());
                                    jSONObject4.put("real_interaction_method", wwa.rkt());
                                    jSONObject4.put("video_skip_result", C6707lG.AlY().mo59626GA(String.valueOf(wwa.mo59319kU())));
                                    jSONObject4.put("au_show", strYFl);
                                    com.bytedance.sdk.openadsdk.p185qO.YFl.YFl.YFl(wwa, jSONObject4);
                                    jSONObject2.put("ad_extra_data", jSONObject4.toString());
                                }
                                jSONObject2.putOpt("log_extra", wwa.uGS());
                                float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - wwa.mo59321ks()).floatValue();
                                if (fFloatValue <= 0.0f) {
                                    fFloatValue = 0.0f;
                                }
                                jSONObject2.putOpt("show_time", Float.valueOf(fFloatValue));
                                jSONObject2.putOpt("ua_policy", Integer.valueOf(wwa.mo59248GS()));
                                String strMo59251Ga = wwa.mo59251Ga();
                                if (!TextUtils.isEmpty(strMo59251Ga) && !TextUtils.isEmpty(strMo59251Ga)) {
                                    try {
                                        jSONObject2.put("ttdsp_price", Math.round(Float.parseFloat(strMo59251Ga) * 100000.0f));
                                    } catch (Throwable th) {
                                        jSONObject2.put("ttdsp_price", 0);
                                        com.bytedance.sdk.component.utils.YoT.YFl("TTAD.AdEvent", th.getMessage());
                                    }
                                }
                                if (wwa.AfY() == null) {
                                    return jSONObject2;
                                }
                                try {
                                    Object obj2 = wwa.AfY().get(TTAdConstant.SDK_BIDDING_TYPE);
                                    if (obj2 == null || Integer.parseInt(obj2.toString()) != 2 || (obj = wwa.AfY().get("price")) == null) {
                                        return jSONObject2;
                                    }
                                    jSONObject2.put("ttdsp_price", Math.round(Double.parseDouble(obj.toString()) * 100000.0d));
                                    return jSONObject2;
                                } catch (Throwable th2) {
                                    com.bytedance.sdk.component.utils.YoT.YFl("TTAD.AdEvent", "client bidding price error: ", th2);
                                    return jSONObject2;
                                }
                            } catch (Exception unused) {
                                return jSONObject2;
                            }
                        } catch (Exception unused2) {
                            return null;
                        }
                    }
                });
                if (C13467f5.f100134u.equals(str)) {
                    if (!wwa.JwO()) {
                        if (wwa.mo59270Pj()) {
                            C6649tN.YFl(wwa.mo59271RX(), new C6649tN.Sg("show_urls", wwa));
                        } else {
                            C6247tN.YFl(wwa);
                        }
                    }
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 != null) {
                        int iOptInt = jSONObject2.optInt("dynamic_show_type");
                        if (wwa.ynx() == 1 && (iOptInt == 7 || iOptInt == 10)) {
                            com.bytedance.sdk.component.utils.DSW.YFl().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.46.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    JSONObject jSONObject3 = new JSONObject();
                                    try {
                                        jSONObject3.put("auto_click", true);
                                        AnonymousClass46 anonymousClass46 = AnonymousClass46.this;
                                        C6247tN.m57909Sg(wwa, str2, "click", jSONObject3);
                                    } catch (Exception unused) {
                                        com.bytedance.sdk.component.utils.YoT.YFl("TTAD.AdEvent", "ugen click exception");
                                    }
                                }
                            }, com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().mo59659jz());
                        }
                    }
                    C6637tN.m58945tN();
                }
            }
        });
    }

    public static void AlY(Wwa wwa, String str, JSONObject jSONObject) {
        if (wwa == null) {
            return;
        }
        YFl(wwa, str, -1L, jSONObject);
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57903Sg(final long j3, final Wwa wwa, String str, final String str2) {
        YFl(System.currentTimeMillis(), wwa, str, "endcard_feeling_duraion", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.21
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j3);
                    if (Wwa.m59380tN(wwa)) {
                        if (wwa.HaH() != null) {
                            jSONObject2.putOpt("url", wwa.HaH().m59143tN());
                            jSONObject2.putOpt("id", wwa.HaH().YFl());
                            jSONObject2.putOpt("md5", wwa.HaH().m59141Sg());
                        }
                        jSONObject2.putOpt("from", str2);
                        if (wwa.BPI() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.put("url", wwa.BPI().m55739t());
                        jSONObject2.put("style_id", wwa.mo59298bg());
                        if (wwa.BPI() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Exception e3) {
                    com.bytedance.sdk.component.utils.YoT.m57490Sg(e3.getMessage());
                }
                return jSONObject;
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57904Sg(Wwa wwa, final com.bytedance.sdk.openadsdk.pDU.YFl.YFl yFl, final String str) {
        YFl(System.currentTimeMillis(), wwa, str, "web_behavior_load", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.25
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", yFl.m59870tN());
                    jSONObject2.put("current_url_index", yFl.AlY());
                    jSONObject2.put("arbi_load_duration", yFl.Wwa());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    aIu.m60149Sg("TTAD.AdEvent", "onWebBehaviorLoad", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57905Sg(final Wwa wwa, String str) {
        YFl(System.currentTimeMillis(), wwa, str, "picture_click", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.12
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("ad_slot_type", wwa.mo59342pq().getNativeAdType());
                    jSONObject.put("interaction_method", wwa.mo59322lG());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.m57490Sg(th.toString());
                }
                return jSONObject2;
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57906Sg(Wwa wwa, String str, final int i3) {
        YFl(System.currentTimeMillis(), wwa, str, "check_meta", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.6
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("error_code", i3);
                    jSONObject.put("check_url", com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().mo59685yn());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.m57490Sg(th.toString());
                }
                return jSONObject2;
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57907Sg(Wwa wwa, String str, int i3, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i3);
        } catch (JSONException unused) {
        }
        m57909Sg(wwa, str, "download_app_ad_track", jSONObject);
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57908Sg(Wwa wwa, String str, final long j3) {
        if (wwa != null && j3 > 0 && j3 < 200000) {
            YFl(System.currentTimeMillis(), wwa, str, "video_click_duration", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.3
                @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
                public JSONObject YFl() {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject.put("video_click_duration_time", j3);
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                    } catch (Throwable unused) {
                    }
                    return jSONObject2;
                }
            });
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57909Sg(Wwa wwa, String str, String str2, final JSONObject jSONObject) {
        YFl(System.currentTimeMillis(), wwa, str, str2, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.17
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    }
                } catch (Exception unused) {
                }
                return jSONObject2;
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57910Sg(Wwa wwa, String str, String str2, final JSONObject jSONObject, final long j3) {
        if (wwa == null || jSONObject == null) {
            return;
        }
        YFl(System.currentTimeMillis(), wwa, str, str2, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.32
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j3);
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    /* JADX INFO: renamed from: Sg */
    public static void m57911Sg(Wwa wwa, final String str, final JSONObject jSONObject) {
        YFl(System.currentTimeMillis(), wwa, str, C6228Sg.f64939wN, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.35
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("pag_json_data", jSONObject);
                    jSONObject2.put("ad_extra_data", jSONObject3);
                } catch (JSONException unused) {
                }
                String str2 = C6228Sg.YFl;
                return jSONObject2;
            }
        });
    }

    @WorkerThread
    public static void YFl() {
        try {
            Class.forName(C6247tN.class.getName());
        } catch (ClassNotFoundException unused) {
        }
    }

    public static void YFl(final long j3, final Wwa wwa, String str) {
        if (wwa == null || !Wwa.m59380tN(wwa) || wwa.HaH() == null) {
            return;
        }
        YFl(System.currentTimeMillis(), wwa, str, "endcard_close", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.29
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", wwa.HaH().m59143tN());
                    jSONObject2.putOpt("id", wwa.HaH().YFl());
                    jSONObject2.putOpt("md5", wwa.HaH().m59141Sg());
                    if (wwa.BPI() != null) {
                        jSONObject2.putOpt("render_type", Integer.valueOf(wwa.BPI().m55720a()));
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j3);
                } catch (Exception e3) {
                    com.bytedance.sdk.component.utils.YoT.m57490Sg(e3.getMessage());
                }
                return jSONObject;
            }
        });
    }

    @DungeonFlag
    public static void YFl(long j3, Wwa wwa, String str, String str2) {
        YFl(j3, wwa, str, str2, (com.bytedance.sdk.openadsdk.pDU.p184tN.YFl) null);
    }

    @DungeonFlag
    public static void YFl(final long j3, final Wwa wwa, final String str, final String str2, final com.bytedance.sdk.openadsdk.pDU.p184tN.YFl yFl) {
        if (wwa == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || YFl(wwa.mo59264NW(), str2)) {
            return;
        }
        YFl(new com.bytedance.sdk.component.qsH.qsH(str2) { // from class: com.bytedance.sdk.openadsdk.AlY.tN.20
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject;
                try {
                    com.bytedance.sdk.openadsdk.pDU.p184tN.YFl yFl2 = yFl;
                    if (yFl2 != null) {
                        jSONObject = yFl2.YFl();
                        if (jSONObject == null) {
                            try {
                                jSONObject = new JSONObject();
                            } catch (Exception unused) {
                            }
                        }
                    } else {
                        jSONObject = new JSONObject();
                    }
                    jSONObject.putOpt("log_extra", wwa.uGS());
                    jSONObject.putOpt("ua_policy", Integer.valueOf(wwa.mo59248GS()));
                } catch (Exception unused2) {
                    jSONObject = null;
                }
                new com.bytedance.sdk.openadsdk.AlY.YFl.C28291YFl(j3, wwa).m57856Sg(str).m57857tN(str2).m57859wN(wwa.mo59374zz()).qsH(wwa.kYz()).YFl(wwa.Vmj()).YFl(jSONObject).DSW(wwa.ivp()).YFl((com.bytedance.sdk.openadsdk.AlY.p144Sg.YFl) null);
            }
        });
    }

    public static void YFl(long j3, Wwa wwa, String str, String str2, final JSONObject jSONObject, DSW dsw, com.bytedance.sdk.openadsdk.AlY.p144Sg.YFl yFl) {
        YFl(j3, wwa, str, str2, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.45
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                return jSONObject;
            }
        });
    }

    public static void YFl(final com.bytedance.sdk.component.qsH.qsH qsh) {
        if (qsh == null) {
            return;
        }
        if (C6979mn.m60185wN()) {
            com.bytedance.sdk.component.utils.DSW.YFl().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.39
                @Override // java.lang.Runnable
                public void run() {
                    C6979mn.m60175Sg(qsh, 10);
                }
            });
        } else if (C6979mn.m60183vc()) {
            qsh.run();
        } else {
            C6979mn.m60175Sg(qsh, 10);
        }
    }

    public static void YFl(Wwa wwa) {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.YoT.YFl(C6707lG.YFl()))) {
            return;
        }
        com.bytedance.sdk.openadsdk.AlY.YFl.AlY.YFl(com.bytedance.sdk.openadsdk.VOe.YFl.YFl(wwa.mo59271RX(), true), 1, wwa.mo59374zz());
    }

    public static void YFl(Wwa wwa, final com.bytedance.sdk.openadsdk.pDU.YFl.YFl yFl, final String str) {
        YFl(System.currentTimeMillis(), wwa, str, "web_behavior_keyword", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.24
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", yFl.m59870tN());
                    jSONObject2.put("keyword", yFl.m59866lG());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    aIu.m60149Sg("TTAD.AdEvent", "onWebBehaviorKeyword", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void YFl(final Wwa wwa, String str) {
        YFl(System.currentTimeMillis(), wwa, str, "endcard_load_start", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.11
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (Wwa.m59380tN(wwa)) {
                        if (wwa.HaH() != null) {
                            jSONObject2.putOpt("url", wwa.HaH().m59143tN());
                            jSONObject2.putOpt("id", wwa.HaH().YFl());
                            jSONObject2.putOpt("md5", wwa.HaH().m59141Sg());
                        }
                        if (wwa.BPI() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.putOpt("url", wwa.BPI().m55739t());
                        jSONObject2.putOpt("style_id", wwa.mo59298bg());
                        if (wwa.BPI() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                } catch (Exception e3) {
                    com.bytedance.sdk.component.utils.YoT.m57490Sg(e3.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void YFl(Wwa wwa, String str, final int i3) {
        YFl(System.currentTimeMillis(), wwa, str, "open_url_h5", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.1
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("render_type", "h5");
                    jSONObject2.putOpt("render_type_2", 0);
                    jSONObject2.putOpt("preload_status", Integer.valueOf(i3));
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void YFl(Wwa wwa, String str, final int i3, final long j3) {
        YFl(System.currentTimeMillis(), wwa, str, "video_choose", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.15
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("video_choose", i3);
                    jSONObject2.put("video_choose_duration", j3);
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.m57490Sg(th.toString());
                }
                return jSONObject;
            }
        });
    }

    public static void YFl(Wwa wwa, final String str, final int i3, final String str2) {
        YFl(System.currentTimeMillis(), wwa, str, C6228Sg.YFl, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.8
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("index", i3);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.m57490Sg(th.toString());
                }
                return jSONObject2;
            }
        });
    }

    public static void YFl(Wwa wwa, final String str, final int i3, final String str2, final float f3) {
        YFl(System.currentTimeMillis(), wwa, str, C6228Sg.f64936Sg, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.9
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("index", i3);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject.put("arbi_load_duration", f3);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.m57490Sg(th.toString());
                }
                return jSONObject2;
            }
        });
    }

    public static void YFl(Wwa wwa, final String str, final int i3, final String str2, final long j3, final boolean z2, final int i4, final long j4) {
        YFl(System.currentTimeMillis(), wwa, str, C6228Sg.AlY, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.4
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("invisible_scene", i3);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject.put("loading_visible_time", j3);
                    jSONObject.put("arbi_trigger_start", z2);
                    jSONObject.put("arbi_convert_count", i4);
                    jSONObject.put("loading_start_timestamp", j4);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.m57490Sg(th.toString());
                }
                return jSONObject2;
            }
        });
    }

    public static void YFl(Wwa wwa, final String str, final int i3, final String str2, final String str3, final int i4) {
        YFl(System.currentTimeMillis(), wwa, str, C6228Sg.f64937tN, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.10
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("index", i3);
                    jSONObject.put("arbi_current_url", str2);
                    jSONObject.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_LOAD_URL, str3);
                    jSONObject.put("url_flag", i4);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.m57490Sg(th.toString());
                }
                return jSONObject2;
            }
        });
    }

    public static void YFl(Wwa wwa, String str, int i3, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i3);
        } catch (JSONException unused) {
        }
        m57909Sg(wwa, str, "open_ad_land_page_links", jSONObject);
    }

    public static void YFl(final Wwa wwa, String str, final long j3) {
        YFl(System.currentTimeMillis(), wwa, str, "endcard_load_finish", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.22
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (Wwa.m59380tN(wwa)) {
                        if (wwa.HaH() != null) {
                            jSONObject2.putOpt("url", wwa.HaH().m59143tN());
                            jSONObject2.putOpt("id", wwa.HaH().YFl());
                            jSONObject2.putOpt("md5", wwa.HaH().m59141Sg());
                        }
                        if (wwa.BPI() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.putOpt("url", wwa.BPI().m55739t());
                        jSONObject2.putOpt("style_id", wwa.mo59298bg());
                        if (wwa.BPI() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j3);
                } catch (Exception e3) {
                    com.bytedance.sdk.component.utils.YoT.m57490Sg(e3.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void YFl(final Wwa wwa, String str, final long j3, final int i3, final int i4) {
        YFl(System.currentTimeMillis(), wwa, str, "load", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.43
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("render_type", "h5");
                    jSONObject2.putOpt("render_type_2", 0);
                    jSONObject2.putOpt("interaction_method", Integer.valueOf(wwa.mo59322lG()));
                    jSONObject2.put("first_page", i4);
                    jSONObject2.put("preload_h5_type", wwa.rnG());
                    int i5 = i3;
                    if (i5 >= 0) {
                        jSONObject2.putOpt("preload_status", Integer.valueOf(i5));
                    }
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, Math.min(j3, TTAdConstant.AD_MAX_EVENT_TIME));
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void YFl(final Wwa wwa, String str, final long j3, final int i3, final String str2, final String str3) {
        YFl(System.currentTimeMillis(), wwa, str, "endcard_load_fail", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.33
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    if (Wwa.m59380tN(wwa)) {
                        if (wwa.HaH() != null) {
                            jSONObject2.putOpt("url", wwa.HaH().m59143tN());
                            jSONObject2.putOpt("id", wwa.HaH().YFl());
                            jSONObject2.putOpt("md5", wwa.HaH().m59141Sg());
                        }
                        if (wwa.BPI() != null) {
                            jSONObject2.putOpt("render_type", 7);
                        }
                    } else {
                        jSONObject2.putOpt("url", wwa.BPI().m55739t());
                        jSONObject2.putOpt("style_id", wwa.mo59298bg());
                        if (!TextUtils.isEmpty(str3)) {
                            jSONObject2.putOpt("error_url", str3);
                        }
                        if (wwa.BPI() != null) {
                            jSONObject2.putOpt("render_type", 0);
                        }
                    }
                    jSONObject2.put("error_code", i3);
                    jSONObject2.put("error_msg", str2);
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j3);
                } catch (Exception e3) {
                    com.bytedance.sdk.component.utils.YoT.m57490Sg(e3.getMessage());
                }
                return jSONObject;
            }
        });
    }

    public static void YFl(Wwa wwa, String str, final long j3, final JSONObject jSONObject) {
        YFl(System.currentTimeMillis(), wwa, "open_ad", str, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.38
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    long j4 = j3;
                    if (j4 != -1) {
                        jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j4);
                    }
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    } else {
                        jSONObject2.put("ad_extra_data", new JSONObject().toString());
                    }
                } catch (Exception e3) {
                    com.bytedance.sdk.component.utils.YoT.YFl("TTAD.AdEvent", e3.getMessage());
                }
                return jSONObject2;
            }
        });
    }

    public static void YFl(Wwa wwa, String str, final long j3, final boolean z2) {
        YFl(System.currentTimeMillis(), wwa, str, "lp_loading", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.5
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("if_lp_loading_success", z2 ? 1 : 2);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j3);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.m57490Sg(th.toString());
                }
                return jSONObject2;
            }
        });
    }

    public static void YFl(final Wwa wwa, final String str, final C6987zB c6987zB) {
        if (wwa == null) {
            return;
        }
        final long jM60195tN = c6987zB.m60195tN();
        YFl(System.currentTimeMillis(), wwa, str, "stay_duration", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.2
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("click_stay_time", jM60195tN);
                    jSONObject.put("click_time", c6987zB.YFl);
                    if (str.equals("open_ad")) {
                        jSONObject.put("is_icon_only", wwa.mo59293Zu() ? 1 : 0);
                    }
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable unused) {
                }
                return jSONObject2;
            }
        });
    }

    public static void YFl(Wwa wwa, String str, final String str2) {
        YFl(System.currentTimeMillis(), wwa, str, "show_error", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.30
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.putOpt("error_msg", str2);
                    jSONObject.putOpt("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void YFl(Wwa wwa, String str, final String str2, final long j3, final int i3, JSONObject jSONObject, final DSW dsw) {
        final JSONObject jSONObject2 = jSONObject == null ? new JSONObject() : jSONObject;
        YFl(System.currentTimeMillis(), wwa, str, str2, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.16
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                DSW dsw2;
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put(IronSourceConstants.EVENTS_DURATION, j3);
                    jSONObject3.put("percent", i3);
                    if (("feed_break".equals(str2) || "feed_over".equals(str2)) && (dsw2 = dsw) != null) {
                        dsw2.YFl(jSONObject2);
                    }
                    jSONObject3.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable unused) {
                }
                return jSONObject3;
            }
        });
    }

    public static void YFl(Wwa wwa, String str, String str2, final long j3, final JSONObject jSONObject) {
        if (wwa == null || jSONObject == null) {
            return;
        }
        YFl(System.currentTimeMillis(), wwa, str, str2, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.31
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j3);
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Exception e3) {
                    com.bytedance.sdk.component.utils.YoT.YFl("TTAD.AdEvent", e3.getMessage());
                }
                return jSONObject2;
            }
        });
    }

    @DungeonFlag
    public static void YFl(final Wwa wwa, final String str, final String str2, final String str3, final long j3, final long j4, final JSONObject jSONObject, final boolean z2) {
        if (wwa == null || YFl(wwa.mo59264NW(), str3)) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        YFl(new com.bytedance.sdk.component.qsH.qsH("sendJsAdEvent") { // from class: com.bytedance.sdk.openadsdk.AlY.tN.37
            @Override // java.lang.Runnable
            public void run() {
                JSONArray jSONArrayOptJSONArray;
                String strVmj = wwa.Vmj();
                if (jSONObject != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        String strOptString = jSONObject.optString("ad_extra_data");
                        if (!TextUtils.isEmpty(strOptString)) {
                            jSONObject2 = new JSONObject(strOptString);
                        }
                        if (!"click".equals(str3)) {
                            jSONObject2.put(C14170v8.h.f104137G, DeviceUtils.m60071wN(C6707lG.YFl()).toString());
                        }
                        if ("click".equals(str3)) {
                            if (z2) {
                                jSONObject2.put("click_scence", 1);
                            } else if (C6711Ne.m59213Sg(wwa)) {
                                jSONObject2.put("click_scence", 3);
                            }
                        }
                        if (wwa.jqV()) {
                            try {
                                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("pag_json_data");
                                if (jSONObjectOptJSONObject == null) {
                                    jSONObjectOptJSONObject = new JSONObject();
                                }
                                jSONObjectOptJSONObject.put("is_new_playable", 1);
                                jSONObject2.put("pag_json_data", jSONObjectOptJSONObject.toString());
                            } catch (Throwable unused) {
                            }
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                        jSONObject.put("tag", str2);
                        int iOptInt = jSONObject2.optInt("agg_request_type", -1);
                        if (z2 && iOptInt == 2) {
                            strVmj = jSONObject2.optString("app_log_url");
                        }
                        int i3 = 0;
                        if ("click".equals(str3)) {
                            VOe.m58969tN(wwa);
                            float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - Wwa.m59375Sg(jSONObject.optString("log_extra"))).floatValue();
                            JSONObject jSONObject3 = jSONObject;
                            if (fFloatValue <= 0.0f) {
                                fFloatValue = 0.0f;
                            }
                            jSONObject3.putOpt("show_time", Float.valueOf(fFloatValue));
                            if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.YoT.YFl(C6707lG.YFl()))) {
                                if (z2 && iOptInt == 2) {
                                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("click_tracking_url");
                                    if (jSONArrayOptJSONArray2 != null) {
                                        ArrayList arrayList = new ArrayList();
                                        while (i3 < jSONArrayOptJSONArray2.length()) {
                                            arrayList.add(jSONArrayOptJSONArray2.optString(i3));
                                            i3++;
                                        }
                                        com.bytedance.sdk.openadsdk.AlY.YFl.AlY.YFl(com.bytedance.sdk.openadsdk.VOe.YFl.YFl(arrayList, true), 2, String.valueOf(j3));
                                    }
                                } else {
                                    Wwa wwa2 = wwa;
                                    if (wwa2 != null) {
                                        com.bytedance.sdk.openadsdk.AlY.YFl.AlY.YFl(com.bytedance.sdk.openadsdk.VOe.YFl.YFl(wwa2.mo59356tQ(), true), 2, wwa.mo59374zz());
                                    }
                                }
                            }
                        } else if (C13467f5.f100134u.equals(str3) && !TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.YoT.YFl(C6707lG.YFl())) && z2 && iOptInt == 2 && (jSONArrayOptJSONArray = jSONObject2.optJSONArray("show_tracking_url")) != null) {
                            ArrayList arrayList2 = new ArrayList();
                            while (i3 < jSONArrayOptJSONArray.length()) {
                                arrayList2.add(jSONArrayOptJSONArray.optString(i3));
                                i3++;
                            }
                            com.bytedance.sdk.openadsdk.AlY.YFl.AlY.YFl(com.bytedance.sdk.openadsdk.VOe.YFl.YFl(arrayList2, true), 1, String.valueOf(j3));
                        }
                    } catch (Exception unused2) {
                    }
                }
                new com.bytedance.sdk.openadsdk.AlY.YFl.C28291YFl(jCurrentTimeMillis, wwa).AlY(str).m57856Sg(str2).m57857tN(str3).m57859wN(String.valueOf(j3)).m57858vc(String.valueOf(j4)).YFl(strVmj).YFl(jSONObject).qsH(wwa.kYz()).DSW(wwa.ivp()).YFl((com.bytedance.sdk.openadsdk.AlY.p144Sg.YFl) null);
            }
        });
    }

    public static void YFl(final Wwa wwa, String str, String str2, final Map<String, Object> map) {
        YFl(System.currentTimeMillis(), wwa, str, str2, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.19
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    Map map2 = map;
                    if (map2 != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                    jSONObject2.put("dp_creative_type", wwa.mo59257Ja());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void YFl(Wwa wwa, String str, String str2, final JSONObject jSONObject) {
        YFl(System.currentTimeMillis(), wwa, str, str2, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.14
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                if (jSONObject == null) {
                    return null;
                }
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                    if (jSONObject.has(IronSourceConstants.EVENTS_DURATION)) {
                        jSONObject2.put(IronSourceConstants.EVENTS_DURATION, jSONObject.get(IronSourceConstants.EVENTS_DURATION));
                    }
                } catch (Exception e3) {
                    com.bytedance.sdk.component.utils.YoT.YFl("TTAD.AdEvent", e3.getMessage());
                }
                return jSONObject2;
            }
        });
        if ("click".equals(str2)) {
            VOe.m58969tN(wwa);
        }
    }

    public static void YFl(Wwa wwa, String str, String str2, final JSONObject jSONObject, final long j3) {
        YFl(System.currentTimeMillis(), wwa, str, str2, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.18
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    JSONObject jSONObject3 = jSONObject;
                    if (jSONObject3 != null) {
                        jSONObject2.put("ad_extra_data", jSONObject3.toString());
                    }
                    jSONObject2.put(IronSourceConstants.EVENTS_DURATION, j3);
                } catch (Exception unused) {
                }
                return jSONObject2;
            }
        });
    }

    @DungeonFlag
    public static void YFl(Wwa wwa, String str, JSONObject jSONObject) {
        AlY(wwa, C13467f5.f100134u, str, jSONObject);
    }

    public static void YFl(Wwa wwa, String str, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final int i3, final Map<String, Object> map) {
        YFl(System.currentTimeMillis(), wwa, str, "start_show_plb", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.41
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("isSkip", z2);
                    jSONObject2.put("force", z3);
                    jSONObject2.put("isFromLandingPage", z4);
                    jSONObject2.put("finishing", z5);
                    jSONObject2.put("from", i3);
                    Map map2 = map;
                    if (map2 != null) {
                        for (Map.Entry entry : map2.entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void YFl(final Wwa wwa, final boolean z2, String str, final String str2, final long j3, final String str3, final String str4, final int i3, final String str5) {
        YFl(System.currentTimeMillis(), wwa, str, "load_ugen_template", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.42
            /* JADX WARN: Code duplicated, block: B:21:0x0046  */
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                byte b3;
                UZM uzmMo59280UI;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    String str6 = str4;
                    int iHashCode = str6.hashCode();
                    if (iHashCode != -1606803861) {
                        if (iHashCode != 3107) {
                            if (iHashCode == 2989536 && str6.equals("adv3")) {
                                b3 = 2;
                            } else {
                                b3 = -1;
                            }
                        } else if (str6.equals("ad")) {
                            b3 = 1;
                        } else {
                            b3 = -1;
                        }
                    } else if (str6.equals(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD)) {
                        b3 = 0;
                    } else {
                        b3 = -1;
                    }
                    if (b3 != 0) {
                        if (b3 == 1) {
                            Wwa.YFl yFlMo59327lu = wwa.mo59327lu();
                            if (yFlMo59327lu != null) {
                                jSONObject2.putOpt("url", yFlMo59327lu.m59386EH());
                                jSONObject2.putOpt("id", yFlMo59327lu.m59397vc());
                                jSONObject2.putOpt("md5", yFlMo59327lu.rkt());
                            }
                        } else if (b3 == 2 && (uzmMo59280UI = wwa.mo59280UI()) != null) {
                            jSONObject2.putOpt("url", uzmMo59280UI.m59229tN());
                            jSONObject2.putOpt("id", uzmMo59280UI.YFl());
                            jSONObject2.putOpt("md5", uzmMo59280UI.m59228Sg());
                        }
                    } else if (z2) {
                        com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl yFlMo59238CR = wwa.mo59238CR();
                        if (yFlMo59238CR != null) {
                            jSONObject2.putOpt("url", yFlMo59238CR.m59143tN());
                            jSONObject2.putOpt("id", yFlMo59238CR.YFl());
                            jSONObject2.putOpt("md5", yFlMo59238CR.m59141Sg());
                        }
                    } else {
                        com.bytedance.sdk.openadsdk.core.p168eT.p171vc.YFl yFlHaH = wwa.HaH();
                        if (yFlHaH != null) {
                            jSONObject2.putOpt("url", yFlHaH.m59143tN());
                            jSONObject2.putOpt("id", yFlHaH.YFl());
                            jSONObject2.putOpt("md5", yFlHaH.m59141Sg());
                        }
                    }
                    jSONObject2.put("ugen_status", str2);
                    jSONObject2.put("from", str3);
                    jSONObject2.put("ugen_scene", str4);
                    if (C14170v8.f.f104067e.equals(str2)) {
                        jSONObject2.put("error_code", i3);
                        jSONObject2.put("error_msg", str5);
                    }
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j3);
                } catch (Throwable th) {
                    try {
                        jSONObject2.put("error_code", 133);
                        jSONObject2.put("error_msg", "send template error " + th.getMessage());
                    } catch (Throwable unused) {
                    }
                }
                try {
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable unused2) {
                }
                return jSONObject;
            }
        });
    }

    public static void YFl(final C6894Sg c6894Sg) {
        if (c6894Sg == null || c6894Sg.m59851Sg() == null) {
            return;
        }
        final Wwa wwaM59851Sg = c6894Sg.m59851Sg();
        final int iMo59320ko = wwaM59851Sg.mo59320ko();
        if (iMo59320ko == 2 || iMo59320ko == 8 || (Sco.AlY(wwaM59851Sg) && C6228Sg.YFl.AlY.equals(c6894Sg.YFl()))) {
            YFl(System.currentTimeMillis(), wwaM59851Sg, c6894Sg.m59854tN(), "open_browser", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.40
                @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
                public JSONObject YFl() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        int iAlY = c6894Sg.AlY();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("count", Sco.pDU(C6707lG.YFl()));
                        jSONObject2.put("interceptor", iAlY);
                        jSONObject2.put("success", c6894Sg.m59858wN());
                        jSONObject2.put("link", c6894Sg.YFl());
                        jSONObject2.put("interaction_type", iMo59320ko);
                        jSONObject2.put("real_interaction_type", c6894Sg.DSW());
                        if (c6894Sg.AlY() == 9) {
                            jSONObject2.put("is_act_signals_api_available", c6894Sg.qsH());
                            jSONObject2.put("is_act_signals_callback", c6894Sg.NjR());
                        }
                        if (!TextUtils.isEmpty(c6894Sg.m59857vc())) {
                            jSONObject2.put("exception_msg", c6894Sg.m59857vc());
                        }
                        if (iAlY == 2 || iAlY == 5) {
                            jSONObject2.put("meta", wwaM59851Sg.mo59336ni().toString());
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    } catch (Exception e3) {
                        com.bytedance.sdk.component.utils.YoT.YFl("TTAD.AdEvent", e3.getMessage());
                    }
                    return jSONObject;
                }
            });
        }
    }

    public static void YFl(String str, long j3) {
        C6593tN.YFl(str, j3);
    }

    @DungeonFlag
    public static void YFl(final String str, final Wwa wwa, final C6717nc c6717nc, final String str2, final boolean z2, final Map<String, Object> map, final int i3) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        YFl(new com.bytedance.sdk.component.qsH.qsH("onClick") { // from class: com.bytedance.sdk.openadsdk.AlY.tN.13
            @Override // java.lang.Runnable
            public void run() {
                Wwa wwa2 = wwa;
                if (wwa2 == null) {
                    return;
                }
                C6247tN.YFl(jCurrentTimeMillis, wwa2, str2, str, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.13.1
                    @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
                    public JSONObject YFl() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            C6717nc c6717nc2 = c6717nc;
                            if (c6717nc2 != null) {
                                JSONObject jSONObjectYFl = c6717nc2.YFl();
                                jSONObjectYFl.put("is_valid", z2);
                                int i4 = i3;
                                if (i4 > 0 && i4 <= 2) {
                                    jSONObjectYFl.put("user_behavior_type", i4);
                                }
                                Map map2 = map;
                                if (map2 != null) {
                                    if (map2.containsKey(IronSourceConstants.EVENTS_DURATION)) {
                                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, map.get(IronSourceConstants.EVENTS_DURATION));
                                    }
                                    for (Map.Entry entry : map.entrySet()) {
                                        if (!IronSourceConstants.EVENTS_DURATION.equals(entry.getKey())) {
                                            jSONObjectYFl.put((String) entry.getKey(), entry.getValue());
                                        }
                                    }
                                }
                                jSONObjectYFl.put("interaction_method", wwa.mo59322lG());
                                if (str2.equals("open_ad")) {
                                    jSONObjectYFl.put("is_icon_only", wwa.mo59293Zu() ? 1 : 0);
                                }
                                jSONObject.put("ad_extra_data", jSONObjectYFl.toString());
                            }
                            jSONObject.putOpt("log_extra", wwa.uGS());
                            float fFloatValue = Double.valueOf((System.currentTimeMillis() / 1000) - wwa.mo59321ks()).floatValue();
                            if (fFloatValue <= 0.0f) {
                                fFloatValue = 0.0f;
                            }
                            jSONObject.putOpt("show_time", Float.valueOf(fFloatValue));
                            jSONObject.putOpt("ua_policy", Integer.valueOf(wwa.mo59248GS()));
                        } catch (Exception unused) {
                        }
                        return jSONObject;
                    }
                });
                if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.YoT.YFl(C6707lG.YFl())) && "click".equals(str)) {
                    com.bytedance.sdk.openadsdk.AlY.YFl.AlY.YFl(com.bytedance.sdk.openadsdk.VOe.YFl.YFl(wwa.mo59356tQ(), true), 2, wwa.mo59374zz());
                }
                if ("click".equals(str)) {
                    VOe.m58969tN(wwa);
                }
            }
        });
    }

    @DungeonFlag
    public static void YFl(final String str, final Wwa wwa, final String str2, final DSW dsw) {
        if (wwa == null || dsw == null || !dsw.YFl()) {
            return;
        }
        YFl(System.currentTimeMillis(), wwa, str2, "ad_show_time", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.47
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, str);
                    DSW dsw2 = dsw;
                    if (dsw2 != null && dsw2.m57837Sg() != null) {
                        JSONObject jSONObjectM57837Sg = dsw.m57837Sg();
                        if (str2.equals("open_ad")) {
                            jSONObjectM57837Sg.put("is_icon_only", wwa.mo59293Zu() ? 1 : 0);
                        }
                        jSONObject.put("ad_extra_data", jSONObjectM57837Sg.toString());
                    }
                } catch (Throwable unused) {
                }
                return jSONObject;
            }
        });
    }

    public static void YFl(String str, Wwa wwa, String str2, final Map<String, Object> map) {
        YFl(System.currentTimeMillis(), wwa, str2, str, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.44
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                try {
                    if (map != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        for (Map.Entry entry : map.entrySet()) {
                            jSONObject2.put((String) entry.getKey(), entry.getValue());
                        }
                        jSONObject.put("ad_extra_data", jSONObject2.toString());
                    }
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    private static boolean YFl(int i3, String str) {
        int iCfr;
        try {
            Set<String> setMo59671pm = com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().mo59671pm();
            if ((i3 == 1 && setMo59671pm != null && setMo59671pm.contains(str)) || (iCfr = com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().Cfr(str)) == 0) {
                return true;
            }
            return iCfr != 100 && ((int) ((Math.random() * 100.0d) + 1.0d)) > iCfr;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("TTAD.AdEvent", th.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: tN */
    public static void m57912tN(Wwa wwa, final com.bytedance.sdk.openadsdk.pDU.YFl.YFl yFl, final String str) {
        YFl(System.currentTimeMillis(), wwa, str, "web_behavior_stay", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.26
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", yFl.m59870tN());
                    jSONObject2.put("current_url_index", yFl.AlY());
                    jSONObject2.put("arbi_stay_duration", yFl.pDU());
                    jSONObject2.put("browsing_percentage", yFl.m59859EH());
                    jSONObject2.put("out_focus_scene", yFl.rkt());
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    aIu.m60149Sg("TTAD.AdEvent", "onWebBehaviorStay", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    /* JADX INFO: renamed from: tN */
    public static void m57913tN(final Wwa wwa, String str) {
        if (wwa == null || !Wwa.m59380tN(wwa) || wwa.HaH() == null) {
            return;
        }
        YFl(System.currentTimeMillis(), wwa, str, CampaignEx.JSON_NATIVE_VIDEO_ENDCARD_SHOW, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.23
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", wwa.HaH().m59143tN());
                    jSONObject2.putOpt("id", wwa.HaH().YFl());
                    jSONObject2.putOpt("md5", wwa.HaH().m59141Sg());
                    if (wwa.BPI() != null) {
                        jSONObject2.putOpt("render_type", Integer.valueOf(wwa.BPI().m55720a()));
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Exception unused) {
                }
                return jSONObject;
            }
        });
    }

    /* JADX INFO: renamed from: tN */
    public static void m57914tN(Wwa wwa, String str, final int i3) {
        YFl(System.currentTimeMillis(), wwa, str, "check_meta_more", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.7
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("error_code", i3);
                    jSONObject.put("check_url", com.bytedance.sdk.openadsdk.core.settings.rkt.JwO().mo59685yn());
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.YoT.m57490Sg(th.toString());
                }
                return jSONObject2;
            }
        });
    }

    /* JADX INFO: renamed from: tN */
    public static void m57915tN(Wwa wwa, final String str, final String str2, final JSONObject jSONObject) {
        if (wwa == null || jSONObject == null) {
            return;
        }
        YFl(System.currentTimeMillis(), wwa, str, str2, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.34
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("ad_extra_data", jSONObject.toString());
                } catch (JSONException unused) {
                }
                return jSONObject2;
            }
        });
    }

    /* JADX INFO: renamed from: tN */
    public static void m57916tN(Wwa wwa, final String str, final JSONObject jSONObject) {
        YFl(System.currentTimeMillis(), wwa, str, C6228Sg.f64938vc, new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.36
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("pag_json_data", jSONObject);
                    jSONObject2.put("ad_extra_data", jSONObject3);
                } catch (JSONException unused) {
                }
                String str2 = C6228Sg.YFl;
                return jSONObject2;
            }
        });
    }

    /* JADX INFO: renamed from: wN */
    public static void m57917wN(Wwa wwa, final com.bytedance.sdk.openadsdk.pDU.YFl.YFl yFl, final String str) {
        YFl(System.currentTimeMillis(), wwa, str, "web_behavior_click", new com.bytedance.sdk.openadsdk.pDU.p184tN.YFl() { // from class: com.bytedance.sdk.openadsdk.AlY.tN.28
            @Override // com.bytedance.sdk.openadsdk.pDU.p184tN.YFl
            public JSONObject YFl() {
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("arbi_current_url", yFl.m59870tN());
                    jSONObject2.put("current_url_index", yFl.AlY());
                    jSONObject2.put("arbi_start_x", yFl.m59877wN());
                    jSONObject2.put("arbi_start_y", yFl.m59874vc());
                    jSONObject2.put("click_duration", yFl.DSW());
                    jSONObject2.put("is_trigger_jump", yFl.qsH());
                    jSONObject2.put("click_type", String.valueOf(yFl.m59869qO()));
                    if (yFl.YFl() != -1) {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("hit_type", yFl.YFl());
                        jSONObject3.put("hit_extra", yFl.m59861Sg());
                        jSONObject2.put("pag_json_data", jSONObject3.toString());
                    }
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                } catch (Throwable th) {
                    aIu.m60149Sg("TTAD.AdEvent", "onWebBehaviorClick", th.getMessage());
                }
                return jSONObject;
            }
        });
    }

    /* JADX INFO: renamed from: wN */
    public static void m57918wN(Wwa wwa, String str, JSONObject jSONObject) {
        AlY(wwa, "activity_recreate", str, jSONObject);
    }
}
