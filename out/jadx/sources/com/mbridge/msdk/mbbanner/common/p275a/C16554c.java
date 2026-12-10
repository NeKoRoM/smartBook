package com.mbridge.msdk.mbbanner.common.p275a;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.p265e.C16429b;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.same.p254a.C16395b;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;

/* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.a.c */
/* JADX INFO: loaded from: classes10.dex */
public class C16554c extends C16555d {

    /* JADX INFO: renamed from: a */
    private static final String f123827a = "c";

    /* JADX INFO: renamed from: a */
    public static C16436e m113290a(boolean z2, Context context, String str, String str2, int i3, C16552a c16552a) {
        String strM111997k = C16315c.m112030m().m111997k();
        String md5 = SameMD5.getMD5(C16315c.m112030m().m111997k() + C16315c.m112030m().m111980b());
        String strM113024a = C16494ak.m113024a(context, str);
        String strM112475a = C16395b.m112475a(str, "banner");
        String closeIds = BannerUtils.getCloseIds(str);
        C16436e c16436e = new C16436e();
        C16429b.m112578a(c16436e, "app_id", strM111997k);
        C16429b.m112578a(c16436e, MBridgeConstans.PROPERTIES_UNIT_ID, str);
        if (!TextUtils.isEmpty(c16552a.m113280d())) {
            C16429b.m112578a(c16436e, MBridgeConstans.PLACEMENT_ID, c16552a.m113280d());
        }
        C16429b.m112578a(c16436e, "sign", md5);
        C16429b.m112578a(c16436e, "only_impression", "1");
        C16429b.m112578a(c16436e, "ping_mode", "1");
        C16429b.m112578a(c16436e, C16436e.f123300e, strM113024a);
        C16429b.m112578a(c16436e, CampaignEx.JSON_KEY_AD_SOURCE_ID, "1");
        C16429b.m112578a(c16436e, C16436e.f123301f, str2);
        C16429b.m112578a(c16436e, "ad_type", "296");
        C16429b.m112578a(c16436e, "offset", i3 + "");
        C16429b.m112578a(c16436e, C16436e.f123299d, strM112475a);
        C16429b.m112578a(c16436e, "close_id", closeIds);
        C16429b.m112578a(c16436e, AbstractC16378b.JSON_KEY_UNIT_SIZE, c16552a.m113273a() + "");
        C16429b.m112578a(c16436e, "refresh_time", c16552a.m113276b() + "");
        if (!TextUtils.isEmpty(c16552a.m113278c())) {
            C16429b.m112578a(c16436e, "token", c16552a.m113278c() + "");
        }
        if (!TextUtils.isEmpty(c16552a.m113281e())) {
            C16429b.m112578a(c16436e, CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, c16552a.m113281e());
        }
        return c16436e;
    }
}
