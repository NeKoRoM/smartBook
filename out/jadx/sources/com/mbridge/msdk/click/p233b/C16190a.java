package com.mbridge.msdk.click.p233b;

import android.content.Context;
import android.webkit.URLUtil;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16487ad;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.click.b.a */
/* JADX INFO: loaded from: classes.dex */
public final class C16190a {

    /* JADX INFO: renamed from: a */
    public static int f121972a = 1;

    /* JADX INFO: renamed from: b */
    public static int f121973b = 2;

    /* JADX INFO: renamed from: c */
    public static int f121974c = 1500;

    /* JADX INFO: renamed from: d */
    private static String f121975d = "2000109";

    /* JADX INFO: renamed from: e */
    private static String f121976e = "DspFilterUtils";

    /* JADX INFO: renamed from: a */
    public static boolean m111600a(CampaignEx campaignEx, String str, int i3) {
        boolean z2 = false;
        if (campaignEx != null && campaignEx.getTpOffer() == 1) {
            z2 = campaignEx.getFac() != 0;
            try {
                Context contextM111984c = C16315c.m112030m().m111984c();
                if (contextM111984c != null) {
                    if (URLUtil.isFileUrl(str)) {
                        File file = new File(str.replace("file:////", "").replace("file:///", "").replace("file://", ""));
                        if (file.exists()) {
                            str = C16487ad.m112951b(file);
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(C14170v8.h.f104159W, f121975d);
                    jSONObject.put("type", i3);
                    jSONObject.put("html", str);
                    jSONObject.put("network_type", C16485ab.m112914m(contextM111984c));
                    jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, campaignEx.getCampaignUnitId());
                    jSONObject.put("rid", campaignEx.getRequestId());
                    jSONObject.put("rid_n", campaignEx.getRequestIdNotice());
                    jSONObject.put(BidResponsedEx.KEY_CID, campaignEx.getId());
                    if (campaignEx.isBidCampaign()) {
                        jSONObject.put(CampaignEx.JSON_KEY_HB, 1);
                    }
                    C16457d.m112733a().m112748a(jSONObject);
                }
            } catch (Throwable th) {
                C16489af.m112967b(f121976e, th.getMessage());
            }
        }
        return z2;
    }
}
