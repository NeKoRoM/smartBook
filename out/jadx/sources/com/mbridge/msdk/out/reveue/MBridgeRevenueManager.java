package com.mbridge.msdk.out.reveue;

import android.content.Context;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.same.report.C16460e;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;

/* JADX INFO: loaded from: classes14.dex */
public class MBridgeRevenueManager {
    public static void track(Context context, MBridgeRevenueParamsEntity mBridgeRevenueParamsEntity) {
        if (C16315c.m112030m().m111984c() == null) {
            C16315c.m112030m().m111982b(context);
        }
        try {
            C16458e c16458e = new C16458e();
            c16458e.m112758a("name", mBridgeRevenueParamsEntity.getMediationName());
            C16456c c16456c = new C16456c();
            c16456c.m112686a("m_start_ad_rev", c16458e);
            C16457d.m112733a().m112743a("m_start_ad_rev", c16456c);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        C16460e.m112773a().m112787a(mBridgeRevenueParamsEntity.getReportData());
    }
}
