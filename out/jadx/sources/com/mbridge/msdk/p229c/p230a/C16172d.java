package com.mbridge.msdk.p229c.p230a;

import android.content.Context;
import com.json.C12918ad;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16508f;

/* JADX INFO: renamed from: com.mbridge.msdk.c.a.d */
/* JADX INFO: loaded from: classes8.dex */
public final class C16172d {
    /* JADX INFO: renamed from: a */
    public static void m111257a(Context context, C16436e c16436e) {
        if (c16436e == null) {
            return;
        }
        try {
            c16436e.m112603a(C12918ad.f95392D0, C16508f.m113135c());
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("SettingRequestDiff", e3.getMessage());
            }
        }
    }
}
