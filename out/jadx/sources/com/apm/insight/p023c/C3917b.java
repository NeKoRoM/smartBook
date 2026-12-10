package com.apm.insight.p023c;

import com.apm.insight.C3944i;
import com.apm.insight.runtime.C3999a;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.apm.insight.c.b */
/* JADX INFO: loaded from: classes9.dex */
public class C3917b {

    /* JADX INFO: renamed from: a */
    private static AtomicBoolean f52017a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public static boolean m44533a() {
        synchronized (f52017a) {
            try {
                if (f52017a.get()) {
                    return false;
                }
                f52017a.set(true);
                return m44534b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m44534b() {
        if (!C3999a.m45220h()) {
            return false;
        }
        try {
            File file = new File(C3944i.m44757h().getFilesDir(), "apminsight/crashCommand");
            file.mkdirs();
            new File(file, "0_" + System.currentTimeMillis()).createNewFile();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
