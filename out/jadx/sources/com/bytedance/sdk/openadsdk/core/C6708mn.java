package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.C6125Sg;
import com.bytedance.sdk.openadsdk.AlY.C6228Sg;
import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.C6290tN;
import com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.InterfaceC6291vc;
import com.bytedance.sdk.openadsdk.YFl.p153Sg.YFl.C6305Sg;
import com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.model.C6711Ne;
import com.bytedance.sdk.openadsdk.core.model.C6715eT;
import com.bytedance.sdk.openadsdk.core.p174tN.C6819vc;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.C6894Sg;
import com.bytedance.sdk.openadsdk.utils.C6983qO;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.google.android.gms.drive.DriveFile;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.mn */
/* JADX INFO: loaded from: classes7.dex */
public class C6708mn {
    private static boolean YFl;

    /* JADX INFO: renamed from: Sg */
    public static boolean m59195Sg(Context context, String str, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, int i3, String str2, boolean z2) {
        try {
            Intent intentYFl = YFl(context, str, wwa, i3, (PAGNativeAd) null, (PangleAd) null, str2, z2, true);
            if (!(context instanceof Activity)) {
                intentYFl.addFlags(DriveFile.MODE_READ_ONLY);
            }
            context.startActivity(intentYFl);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static Intent YFl(Context context, String str, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, int i3, @Nullable PAGNativeAd pAGNativeAd, PangleAd pangleAd, String str2, boolean z2) {
        return YFl(context, str, wwa, i3, pAGNativeAd, pangleAd, str2, z2, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Intent YFl(Context context, String str, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, int i3, @Nullable PAGNativeAd pAGNativeAd, PangleAd pangleAd, String str2, boolean z2, boolean z3) {
        Intent intent;
        if (z3 || !C6711Ne.m59213Sg(wwa) || (pAGNativeAd == 0 && pangleAd == null)) {
            intent = (z3 || wwa.mo59320ko() != 3 || !(wwa.rkt() == 2 || (wwa.rkt() == 1 && YFl)) || wwa.mo59326lX()) ? new Intent(context, (Class<?>) TTLandingPageActivity.class) : new Intent(context, (Class<?>) TTVideoLandingPageLink2Activity.class);
        } else {
            intent = new Intent(context, (Class<?>) TTPlayableLandingPageActivity.class);
            intent.putExtra("ad_pending_download", YFl(wwa, z2));
            String strYoT = C6711Ne.YoT(wwa);
            if (!TextUtils.isEmpty(strYoT)) {
                if (strYoT.contains("?")) {
                    str = strYoT + "&orientation=portrait";
                } else {
                    str = strYoT + "?orientation=portrait";
                }
            }
        }
        intent.putExtra("url", str);
        intent.putExtra("gecko_id", wwa.DjU());
        intent.putExtra("web_title", wwa.Hjb());
        intent.putExtra("sdk_version", BuildConfig.VERSION_CODE);
        intent.putExtra("adid", wwa.mo59374zz());
        intent.putExtra("log_extra", wwa.uGS());
        com.bytedance.sdk.openadsdk.multipro.p179Sg.YFl yFlM59735tN = null;
        intent.putExtra(CampaignEx.JSON_KEY_ICON_URL, wwa.dGX() == null ? null : wwa.dGX().YFl());
        intent.putExtra("event_tag", str2);
        intent.putExtra("source", i3);
        if (!(context instanceof Activity)) {
            intent.addFlags(DriveFile.MODE_READ_ONLY);
        }
        if (C6863Sg.m59812tN()) {
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, wwa.mo59336ni().toString());
        } else {
            C6679bZ.YFl().m59086vc();
            C6679bZ.YFl().YFl(wwa);
        }
        if (wwa.ZLB() == 5 || wwa.ZLB() == 15 || wwa.ZLB() == 50) {
            if (pAGNativeAd != 0) {
                if (pAGNativeAd instanceof com.bytedance.sdk.openadsdk.multipro.p179Sg.YFl.InterfaceC28313YFl) {
                    yFlM59735tN = ((com.bytedance.sdk.openadsdk.multipro.p179Sg.YFl.InterfaceC28313YFl) pAGNativeAd).mo58018vc();
                } else if (pAGNativeAd instanceof C6305Sg) {
                    yFlM59735tN = ((C6305Sg) pAGNativeAd).m58031Sg();
                }
                if (yFlM59735tN != null) {
                    intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, yFlM59735tN.YFl().toString());
                }
            }
            if ((pangleAd instanceof C6819vc) && (yFlM59735tN = ((C6819vc) pangleAd).m59735tN()) != null) {
                intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, yFlM59735tN.YFl().toString());
            }
            if (yFlM59735tN != null) {
                intent.putExtra("video_is_auto_play", yFlM59735tN.AlY);
                if (com.bytedance.sdk.component.utils.YoT.AlY()) {
                    yFlM59735tN.YFl().toString();
                }
            }
        }
        return intent;
    }

    private static C6894Sg YFl(int i3, com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        C6894Sg c6894Sg = new C6894Sg();
        c6894Sg.YFl(C6228Sg.YFl.YFl);
        c6894Sg.YFl(wwa);
        c6894Sg.m59853Sg(Sco.YFl(wwa));
        c6894Sg.YFl(i3);
        c6894Sg.YFl(false);
        c6894Sg.m59852Sg(wwa.mo59320ko());
        return c6894Sg;
    }

    private static String YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        return (!wwa.mo59368yn() || wwa.mo59235Af() == null) ? wwa.Cqy() : wwa.mo59235Af().NjR();
    }

    private static String YFl(C6715eT c6715eT, com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        return !TextUtils.isEmpty(c6715eT.m59420Sg()) ? c6715eT.m59420Sg() : YFl(wwa);
    }

    public static void YFl(boolean z2) {
        YFl = z2;
    }

    public static boolean YFl(Context context, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, int i3, @Nullable PAGNativeAd pAGNativeAd, @Nullable PangleAd pangleAd, String str, @Nullable InterfaceC6291vc interfaceC6291vc, boolean z2, int i4) {
        String strYFl;
        C6247tN.YFl(YFl(-1, wwa));
        if (context == null || wwa == null || i3 == -1) {
            C6247tN.YFl(YFl(1, wwa));
            return false;
        }
        C6715eT c6715eTMo59237Bn = wwa.mo59237Bn();
        HashMap map = new HashMap();
        if (wwa.mo59257Ja() == 0) {
            map.put("dpl_probability_jump", Boolean.valueOf(i4 >= 11));
        }
        if (i4 != 0 && wwa.mo59368yn()) {
            map.put("dsp_click_type", Integer.valueOf(i4));
        }
        if (c6715eTMo59237Bn == null || TextUtils.isEmpty(c6715eTMo59237Bn.YFl())) {
            strYFl = YFl(wwa);
        } else {
            if (YFl(context, wwa, i3, str, z2, map)) {
                C6247tN.YFl(YFl(2, wwa));
                return true;
            }
            if (c6715eTMo59237Bn.m59422tN() != 2 || wwa.ZLB() == 5 || wwa.ZLB() == 15) {
                strYFl = (c6715eTMo59237Bn.m59422tN() != 1 || TextUtils.isEmpty(c6715eTMo59237Bn.m59420Sg())) ? YFl(wwa) : c6715eTMo59237Bn.m59420Sg();
            } else if (interfaceC6291vc == null) {
                strYFl = YFl(c6715eTMo59237Bn, wwa);
            } else {
                if (interfaceC6291vc.YFl()) {
                    C6247tN.YFl(wwa, str, "open_fallback_url", map);
                    C6247tN.YFl(YFl(3, wwa));
                    return true;
                }
                if (interfaceC6291vc.mo58011wN()) {
                    C6247tN.YFl(wwa, str, "open_fallback_url", map);
                    C6247tN.YFl(YFl(3, wwa));
                    return true;
                }
                strYFl = YFl(c6715eTMo59237Bn, wwa);
                C6247tN.YFl(YFl(3, wwa));
            }
            C6247tN.YFl(wwa, str, "open_fallback_url", map);
        }
        String str2 = strYFl;
        if (wwa.mo59257Ja() != 0 || TextUtils.isEmpty(str2) || !str2.contains("play.google.com/store")) {
            return YFl(context, wwa, i3, pAGNativeAd, pangleAd, str, z2, str2);
        }
        String strSubstring = str2.substring(str2.indexOf("?id=") + 4);
        C6247tN.YFl(YFl(4, wwa));
        return com.bytedance.sdk.openadsdk.Wwa.YFl.YFl.AlY.YFl(context, str2, strSubstring, str, wwa);
    }

    public static boolean YFl(Context context, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, int i3, PAGNativeAd pAGNativeAd, PangleAd pangleAd, String str, boolean z2, String str2) {
        if (TextUtils.isEmpty(str2) && !C6711Ne.m59213Sg(wwa)) {
            C6247tN.YFl(YFl(5, wwa));
            return false;
        }
        int iMo59320ko = wwa.mo59320ko();
        if (iMo59320ko == 2 || iMo59320ko == 8) {
            return C6983qO.YFl(context, str2, wwa, C6228Sg.YFl.YFl);
        }
        C6125Sg.YFl(context, YFl(context, str2, wwa, i3, pAGNativeAd, pangleAd, str, z2), null);
        YFl = false;
        return true;
    }

    public static boolean YFl(Context context, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, int i3, String str, boolean z2, Map<String, Object> map) {
        if (wwa == null) {
            return false;
        }
        C6715eT c6715eTMo59237Bn = wwa.mo59237Bn();
        if (c6715eTMo59237Bn == null || TextUtils.isEmpty(c6715eTMo59237Bn.YFl())) {
            AlY.YFl(wwa, str, c6715eTMo59237Bn == null ? -1 : -2, c6715eTMo59237Bn != null ? c6715eTMo59237Bn.AlY() : null);
            return false;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        Map<String, Object> map2 = map;
        String strYFl = c6715eTMo59237Bn.YFl();
        if (C6290tN.YFl()) {
            return C6290tN.YFl(context, strYFl, wwa, i3, map2, z2);
        }
        Uri uri = Uri.parse(strYFl);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        if (Sco.qsH(context)) {
            Sco.C6961Sg c6961SgM60105Sg = Sco.m60105Sg(context, intent);
            if (c6961SgM60105Sg.f67534Sg > 0) {
                if (C6707lG.AlY().qsH()) {
                    Sco.YFl(wwa, str);
                }
                if (!(context instanceof Activity)) {
                    intent.addFlags(DriveFile.MODE_READ_ONLY);
                }
                map2.put("can_query_install", 1);
                map2.put("matched_count", Integer.valueOf(c6961SgM60105Sg.f67534Sg));
                map2.put("url", strYFl);
                ComponentName componentName = c6961SgM60105Sg.YFl;
                if (componentName != null) {
                    intent.setComponent(componentName);
                }
                C6247tN.YFl(wwa, str, "open_url_app", map2);
                try {
                    context.startActivity(intent);
                    com.bytedance.sdk.openadsdk.AlY.YoT.YFl().YFl(map2).YFl(wwa, str);
                    C6247tN.YFl("dp_start_act_success", wwa, str, map2);
                    return true;
                } catch (Exception e3) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("exception", e3.getMessage());
                        jSONObject.put("intent", intent.toString());
                        jSONObject.put("can_query_install", 1);
                    } catch (Exception unused) {
                    }
                    AlY.YFl(wwa, str, -4, jSONObject);
                    if (!C6707lG.AlY().qsH()) {
                        YFl(context, wwa.Cqy(), wwa, i3, str, z2);
                        com.bytedance.sdk.component.utils.YoT.YFl("WebHelper", "openDetailPage() -> context.startActivity(intent) fail :", e3);
                    }
                    return false;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("intent", intent.toString());
                jSONObject2.put("can_query_install", 1);
            } catch (Exception unused2) {
            }
            AlY.YFl(wwa, str, -3, jSONObject2);
        } else {
            try {
                if (C6707lG.AlY().qsH()) {
                    Sco.YFl(wwa, str);
                }
                if (!(context instanceof Activity)) {
                    intent.addFlags(DriveFile.MODE_READ_ONLY);
                }
                map2.put("can_query_install", 0);
                C6247tN.YFl(wwa, str, "open_url_app", map2);
                context.startActivity(intent);
                com.bytedance.sdk.openadsdk.AlY.YoT.YFl().YFl(map2).YFl(wwa, str);
                return true;
            } catch (Throwable unused3) {
            }
        }
        return false;
    }

    public static boolean YFl(Context context, String str, com.bytedance.sdk.openadsdk.core.model.Wwa wwa, int i3, String str2, boolean z2) {
        try {
            context.startActivity(YFl(context, str, wwa, i3, (PAGNativeAd) null, (PangleAd) null, str2, z2));
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    private static boolean YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa, boolean z2) {
        if (z2 && wwa != null && wwa.mo59320ko() == 4) {
            return C6711Ne.m59213Sg(wwa);
        }
        return false;
    }
}
