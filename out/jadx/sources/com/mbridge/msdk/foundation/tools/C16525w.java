package com.mbridge.msdk.foundation.tools;

import android.net.ConnectivityManager;
import com.mbridge.msdk.foundation.controller.C16315c;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.w */
/* JADX INFO: loaded from: classes12.dex */
public final class C16525w {

    /* JADX INFO: renamed from: a */
    private static ConnectivityManager f123652a;

    /* JADX INFO: renamed from: a */
    public static synchronized ConnectivityManager m113180a() {
        try {
            if (f123652a == null && C16315c.m112030m().m111984c() != null) {
                f123652a = (ConnectivityManager) C16315c.m112030m().m111984c().getSystemService("connectivity");
            }
        } catch (Exception e3) {
            C16489af.m112967b("NetManager", e3.getMessage());
        }
        return f123652a;
    }
}
