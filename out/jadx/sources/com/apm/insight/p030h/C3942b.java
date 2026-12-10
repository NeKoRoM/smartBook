package com.apm.insight.p030h;

import com.apm.insight.C3915c;
import com.apm.insight.C3944i;
import com.apm.insight.p034l.C3973h;
import com.apm.insight.p034l.C3981p;
import com.apm.insight.runtime.C4026p;
import com.apm.insight.runtime.C4028r;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: renamed from: com.apm.insight.h.b */
/* JADX INFO: loaded from: classes11.dex */
public class C3942b {

    /* JADX INFO: renamed from: a */
    private static HashMap<String, String> f52106a;

    /* JADX INFO: renamed from: a */
    public static String m44724a() {
        return C3944i.m44756g().getFilesDir() + "/apminsight/selflib/";
    }

    /* JADX INFO: renamed from: a */
    public static String m44725a(String str) {
        return C3944i.m44756g().getFilesDir() + "/apminsight/selflib/lib" + str + ".so";
    }

    /* JADX INFO: renamed from: b */
    public static void m44727b(final String str) {
        C4026p.m45415b().m45466a(new Runnable() { // from class: com.apm.insight.h.b.1

            /* JADX INFO: renamed from: a */
            boolean f52107a = false;

            @Override // java.lang.Runnable
            public void run() {
                String strM44734a;
                String str2;
                C3942b.m44731d();
                if (C3942b.m44733f(str)) {
                    return;
                }
                C4028r.m45425a("updateSo", str);
                File file = new File(C3942b.m44725a(str));
                file.getParentFile().mkdirs();
                if (file.exists()) {
                    file.delete();
                }
                C3981p.m45042a("doUnpackLibrary: " + str);
                try {
                    strM44734a = C3943c.m44734a(C3944i.m44756g(), str, file);
                } catch (Throwable th) {
                    C4028r.m45425a("updateSoError", str);
                    C3915c.m44529a().m44537a("NPTH_CATCH", th);
                    strM44734a = null;
                }
                if (strM44734a == null) {
                    C3942b.f52106a.put(file.getName(), "1.3.8.nourl-alpha.22");
                    try {
                        C3973h.m44941a(new File(C3942b.m44732e(str)), "1.3.8.nourl-alpha.22", false);
                    } catch (Throwable unused) {
                    }
                    str2 = "updateSoSuccess";
                } else {
                    if (!this.f52107a) {
                        this.f52107a = true;
                        C4028r.m45425a("updateSoPostRetry", str);
                        C4026p.m45415b().m45467a(this, 3000L);
                        return;
                    }
                    str2 = "updateSoFailed";
                }
                C4028r.m45425a(str2, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static void m44731d() {
        if (f52106a != null) {
            return;
        }
        f52106a = new HashMap<>();
        File file = new File(C3944i.m44756g().getFilesDir(), "/apminsight/selflib/");
        String[] list = file.list();
        if (list == null) {
            return;
        }
        for (String str : list) {
            if (str.endsWith(".ver")) {
                try {
                    f52106a.put(str.substring(0, str.length() - 4), C3973h.m44957c(file.getAbsolutePath() + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + str));
                } catch (Throwable th) {
                    C3915c.m44529a().m44537a("NPTH_CATCH", th);
                }
            } else if (!str.endsWith(".so")) {
                C3973h.m44949a(new File(file, str));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static String m44732e(String str) {
        return C3944i.m44756g().getFilesDir() + "/apminsight/selflib/" + str + ".ver";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static boolean m44733f(String str) {
        return "1.3.8.nourl-alpha.22".equals(f52106a.get(str)) && new File(m44725a(str)).exists();
    }
}
