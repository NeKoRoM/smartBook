package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.res.Resources;
import com.mbridge.msdk.foundation.controller.C16315c;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.x */
/* JADX INFO: loaded from: classes2.dex */
public final class C16526x {
    /* JADX INFO: renamed from: a */
    public static int m113181a(Context context, String str, String str2) {
        String packageName = "";
        try {
            try {
                packageName = C16315c.m112030m().m111993g();
            } catch (Exception unused) {
                C16489af.m112967b("ResourceUtil", "MBSDKContext.getInstance() is null resName:" + str);
            }
            if (C16499ap.m113095a(packageName) && context != null) {
                packageName = context.getPackageName();
            }
            if (C16499ap.m113095a(packageName) || context == null) {
                return -1;
            }
            return context.getResources().getIdentifier(str, str2, packageName);
        } catch (Exception unused2) {
            C16489af.m112967b("ResourceUtil", "Resource not found resName:" + str);
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Resources m113182a(Context context) {
        if (context != null) {
            try {
                return context.getResources();
            } catch (Exception e3) {
                C16489af.m112967b("ResourceUtil", "Resource error:" + e3.getMessage());
            }
        }
        return null;
    }
}
