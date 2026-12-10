package com.mbridge.msdk.foundation.same.net.p266f;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.authoritycontroller.AbstractC16312b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C16313c;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16508f;
import com.mbridge.msdk.foundation.tools.C16528z;
import com.mbridge.msdk.p229c.C16180g;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.f.g */
/* JADX INFO: loaded from: classes11.dex */
public final class C16438g {

    /* JADX INFO: renamed from: a */
    private static String f123307a = "";

    /* JADX INFO: renamed from: b */
    private static String f123308b = "";

    /* JADX INFO: renamed from: a */
    public static void m112617a(C16436e c16436e) {
    }

    /* JADX INFO: renamed from: a */
    public static void m112618a(C16436e c16436e, Context context) {
    }

    /* JADX INFO: renamed from: a */
    public static void m112619a(C16436e c16436e, Context context, boolean z2, C16180g c16180g) {
        if (c16436e == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put("dmt", C16485ab.m112918o() + "");
                jSONObject.put("dmf", C16485ab.m112900f());
                jSONObject.put("adid_limit", C16508f.m113128a() + "");
                jSONObject.put("adid_limit_dev", AbstractC16312b.m112006b() ? "1" : "0");
            }
            if (c16180g.m111325av() == 1 && !TextUtils.isEmpty(C16508f.m113137d()) && C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                jSONObject.put("az_aid_info", C16508f.m113137d());
            }
            if (TextUtils.isEmpty(jSONObject.toString())) {
                return;
            }
            if (!jSONObject.equals(f123308b)) {
                f123307a = C16528z.m113185b(jSONObject.toString());
            }
            if (TextUtils.isEmpty(f123307a)) {
                return;
            }
            c16436e.m112603a("dvi", f123307a);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("CommonRequestParamsForAddDiff", e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m112620b(C16436e c16436e) {
    }

    /* JADX INFO: renamed from: c */
    public static void m112621c(C16436e c16436e) {
    }
}
