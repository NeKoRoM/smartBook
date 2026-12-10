package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import com.mbridge.msdk.foundation.entity.C16383g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16332j;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.n */
/* JADX INFO: loaded from: classes5.dex */
public class C16516n extends C16507e {
    /* JADX INFO: renamed from: a */
    public static void m113143a(Context context, CampaignEx campaignEx) {
        if (context == null) {
            return;
        }
        C16332j c16332jM112201a = C16332j.m112201a(C16329g.m112189a(context));
        if (campaignEx == null || c16332jM112201a == null || c16332jM112201a.m112206b(campaignEx.getId())) {
            return;
        }
        C16383g c16383g = new C16383g();
        c16383g.m112316a(campaignEx.getId());
        c16383g.m112318b(campaignEx.getFca());
        c16383g.m112320c(campaignEx.getFcb());
        c16383g.m112314a(0);
        c16383g.m112322d(0);
        c16383g.m112315a(System.currentTimeMillis());
        c16332jM112201a.m112204a(c16383g);
    }
}
