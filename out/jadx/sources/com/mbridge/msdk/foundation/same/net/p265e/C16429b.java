package com.mbridge.msdk.foundation.same.net.p265e;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16499ap;
import com.mbridge.msdk.foundation.tools.C16500aq;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.e.b */
/* JADX INFO: loaded from: classes13.dex */
public class C16429b {

    /* JADX INFO: renamed from: a */
    private static final String f123227a = "b";

    /* JADX INFO: renamed from: a */
    public static void m112578a(C16436e c16436e, String str, String str2) {
        if (c16436e != null) {
            try {
                if (!C16499ap.m113095a(str) && !C16499ap.m113095a(str2)) {
                    c16436e.m112603a(str, str2);
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m112579a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (str.startsWith("http")) {
                str = C16500aq.m113097a(str);
            }
            TextUtils.isEmpty(str);
        } catch (Throwable th) {
            C16489af.m112967b(f123227a, th.getMessage());
        }
    }
}
