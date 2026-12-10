package com.apm.insight.p023c;

import com.apm.insight.C3915c;
import com.apm.insight.C3944i;
import java.io.File;

/* JADX INFO: renamed from: com.apm.insight.c.a */
/* JADX INFO: loaded from: classes9.dex */
public class C3916a {
    /* JADX INFO: renamed from: a */
    public static void m44531a() {
        File[] fileArrListFiles;
        File file = new File(C3944i.m44756g().getFilesDir(), "apminsight/crashCommand");
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                try {
                    String[] strArrSplit = file2.getName().split("_");
                    if (strArrSplit[0].equals(String.valueOf(0))) {
                        m44532a(strArrSplit);
                    }
                    file2.delete();
                } catch (Throwable th) {
                    C3915c.m44529a().m44537a("NPTH_CATCH", th);
                    try {
                        file2.delete();
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m44532a(String... strArr) {
    }
}
