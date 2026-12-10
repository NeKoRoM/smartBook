package com.mbridge.msdk.video.dynview.p324f;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.click.InterfaceC16199i;
import com.mbridge.msdk.click.p232a.C16186a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16493aj;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.out.Campaign;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.f.a */
/* JADX INFO: loaded from: classes12.dex */
public class C17263a {

    /* JADX INFO: renamed from: a */
    private static final String f126086a = "com.mbridge.msdk.video.dynview.f.a";

    /* JADX INFO: renamed from: a */
    public static void m115180a(Context context, CampaignEx campaignEx, String str, View view) {
        if (context == null || campaignEx == null) {
            return;
        }
        if (campaignEx.getNativeVideoTracking() != null && campaignEx.getNativeVideoTracking().m112367l() != null) {
            C16185a.m111529a(context, campaignEx, campaignEx.getCampaignUnitId(), campaignEx.getNativeVideoTracking().m112367l(), false, false);
        }
        C16185a c16185a = new C16185a(context, str);
        if (view instanceof ViewGroup) {
            final ViewGroup viewGroup = (ViewGroup) view;
            c16185a.m111554a(new InterfaceC16199i() { // from class: com.mbridge.msdk.video.dynview.f.a.1
                @Override // com.mbridge.msdk.out.BaseTrackingListener
                public final void onFinishRedirection(Campaign campaign, String str2) {
                    if (campaign == null) {
                        return;
                    }
                    C16493aj.m113007a(campaign, viewGroup);
                }

                @Override // com.mbridge.msdk.out.BaseTrackingListener
                public final void onRedirectionFailed(Campaign campaign, String str2) {
                    if (campaign == null) {
                        return;
                    }
                    C16493aj.m113007a(campaign, viewGroup);
                }

                @Override // com.mbridge.msdk.out.BaseTrackingListener
                public final void onStartRedirection(Campaign campaign, String str2) {
                    if (campaign == null) {
                        return;
                    }
                    C16493aj.m113009b(campaign, viewGroup);
                }
            });
        }
        c16185a.m111555a(campaignEx);
    }

    /* JADX INFO: renamed from: a */
    public static void m115181a(CampaignEx campaignEx, Context context, String str, String str2, String str3) {
        if (context != null) {
            try {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C14170v8.h.f104159W, "2000091");
                jSONObject.put("network_type", C16485ab.m112914m(context));
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, str2);
                if (!TextUtils.isEmpty(C16393a.f123074V)) {
                    jSONObject.put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C16393a.f123074V);
                }
                if (!TextUtils.isEmpty(C16393a.f123083g)) {
                    jSONObject.put("c", C16393a.f123083g);
                }
                jSONObject.put(CampaignEx.JSON_KEY_HB, 0);
                jSONObject.put("rid_n", str3);
                jSONObject.put("reason", str);
                if (campaignEx != null && campaignEx.getRewardTemplateMode() != null) {
                    jSONObject.put("dyview", C16494ak.m113044b(campaignEx.getRewardTemplateMode().m112255e()));
                }
                C16457d.m112733a().m112748a(jSONObject);
            } catch (Throwable th) {
                C16489af.m112967b(f126086a, th.getMessage());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0099  */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static void m115182a(CampaignUnit campaignUnit, int i3, int i4, String str) {
        int i5;
        String impressionURL;
        int i6;
        String str2;
        if (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() <= 0 || campaignUnit.getAds().get(i3) == null) {
            return;
        }
        if (i4 == 0 && campaignUnit.getAds().get(i3).mMoreOfferImpShow) {
            return;
        }
        String strM113098a = C16500aq.m113098a(campaignUnit.getAds().get(i3).getendcard_url(), "mof_testuid");
        if (TextUtils.isEmpty(strM113098a)) {
            strM113098a = C16500aq.m113098a(campaignUnit.getAds().get(i3).getendcard_url(), "mof_uid");
        }
        String str3 = TextUtils.isEmpty(strM113098a) ? str : strM113098a;
        if (i4 != 0) {
            if (i4 != 1) {
                str2 = "";
                i6 = 0;
            } else {
                i5 = C16186a.f121944h;
                impressionURL = campaignUnit.getAds().get(i3).getOnlyImpressionURL();
            }
            if (TextUtils.isEmpty(str2)) {
            }
            C16185a.m111528a(C16315c.m112030m().m111984c(), campaignUnit.getAds().get(i3), str3, str2, false, true, i6);
        }
        i5 = C16186a.f121943g;
        impressionURL = campaignUnit.getAds().get(i3).getImpressionURL();
        i6 = i5;
        str2 = impressionURL;
        if (TextUtils.isEmpty(str2)) {
            C16185a.m111528a(C16315c.m112030m().m111984c(), campaignUnit.getAds().get(i3), str3, str2, false, true, i6);
        }
    }
}
