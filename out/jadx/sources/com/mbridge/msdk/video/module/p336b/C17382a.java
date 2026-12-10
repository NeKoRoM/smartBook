package com.mbridge.msdk.video.module.p336b;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16500aq;

/* JADX INFO: renamed from: com.mbridge.msdk.video.module.b.a */
/* JADX INFO: loaded from: classes9.dex */
public final class C17382a {
    /* JADX INFO: renamed from: a */
    public static void m115501a(String str, CampaignEx campaignEx, C16458e c16458e) {
        String strM113098a;
        String strM113098a2;
        if (TextUtils.isEmpty(str) || campaignEx == null || c16458e == null) {
            return;
        }
        try {
            String mof_template_url = campaignEx.getMof_template_url();
            String strM113098a3 = "";
            if (TextUtils.isEmpty(mof_template_url)) {
                strM113098a = "";
                strM113098a2 = strM113098a;
            } else {
                strM113098a2 = C16500aq.m113098a(mof_template_url, "cltp");
                strM113098a = C16500aq.m113098a(mof_template_url, "xt");
            }
            if (!TextUtils.isEmpty(strM113098a2)) {
                c16458e.m112758a("cltp", strM113098a2);
            }
            if (!TextUtils.isEmpty(strM113098a)) {
                c16458e.m112758a("xt", strM113098a);
            }
            CampaignEx.C16376c rewardTemplateMode = campaignEx.getRewardTemplateMode();
            if (rewardTemplateMode != null) {
                String strM112255e = rewardTemplateMode.m112255e();
                if (!TextUtils.isEmpty(strM112255e)) {
                    strM113098a3 = C16500aq.m113098a(strM112255e, "alecfc");
                }
            }
            if (!TextUtils.isEmpty(strM113098a3)) {
                c16458e.m112758a("alecfc", strM113098a3);
            }
            C16457d.m112733a().m112742a(str, campaignEx, c16458e);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }
}
