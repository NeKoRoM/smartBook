package com.apm.insight.runtime;

import com.apm.insight.C3944i;
import com.apm.insight.p034l.C3973h;
import com.apm.insight.p034l.C3979n;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.apm.insight.runtime.b */
/* JADX INFO: loaded from: classes9.dex */
public class C4012b {

    /* JADX INFO: renamed from: a */
    private static long f52366a = -30000;

    /* JADX INFO: renamed from: b */
    private static File f52367b;

    /* JADX INFO: renamed from: a */
    public static String m45302a(long j3, String str) {
        try {
            return C3973h.m44956c(new File(C3979n.m45031j(C3944i.m44756g()), "apminsight/TrackInfo/" + ((j3 - (j3 % 86400000)) / 86400000) + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + str));
        } catch (Throwable th) {
            return th.getMessage();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m45303a() {
        File file = new File(C3979n.m45031j(C3944i.m44756g()), "apminsight/TrackInfo/");
        String[] list = file.list();
        if (list != null && list.length > 5) {
            Arrays.sort(list);
            for (int i3 = 0; i3 < list.length - 5; i3++) {
                C3973h.m44949a(new File(file, list[i3]));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m45304a(long j3) throws Throwable {
        if (j3 - f52366a < 30000) {
            return;
        }
        f52366a = j3;
        try {
            C3973h.m44941a(m45305b(), String.valueOf(System.currentTimeMillis()), false);
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private static File m45305b() {
        if (f52367b == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            f52367b = new File(C3979n.m45031j(C3944i.m44756g()), "apminsight/TrackInfo/" + ((jCurrentTimeMillis - (jCurrentTimeMillis % 86400000)) / 86400000) + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + C3944i.m44755f());
        }
        return f52367b;
    }
}
