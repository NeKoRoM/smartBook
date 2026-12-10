package com.mbridge.msdk.mbbid.common.p283c;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;

/* JADX INFO: renamed from: com.mbridge.msdk.mbbid.common.c.a */
/* JADX INFO: loaded from: classes6.dex */
public class C16584a {

    /* JADX INFO: renamed from: a */
    private static final String f124005a = "com.mbridge.msdk.mbbid.common.c.a";

    /* JADX INFO: renamed from: a */
    public static void m113435a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            C16458e c16458e = new C16458e();
            c16458e.m112758a("result", 2);
            c16458e.m112758a("lrid", str3);
            c16458e.m112758a(MBridgeConstans.PROPERTIES_UNIT_ID, str);
            c16458e.m112758a("reason", str2);
            C16457d.m112733a().m112752b("2000064", c16458e);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m113436a(Context context, String str, String str2, String str3, String str4) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            C16458e c16458e = new C16458e();
            c16458e.m112758a("result", 1);
            c16458e.m112758a("bidid", str2);
            c16458e.m112758a("bid_tk", str4);
            c16458e.m112758a("lrid", str3);
            c16458e.m112758a(MBridgeConstans.PROPERTIES_UNIT_ID, str);
            C16457d.m112733a().m112752b("2000064", c16458e);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
        }
    }
}
