package com.apm.insight.p034l;

import android.os.Process;
import java.io.File;

/* JADX INFO: renamed from: com.apm.insight.l.g */
/* JADX INFO: loaded from: classes14.dex */
public final class C3972g {
    /* JADX INFO: renamed from: a */
    public static int m44931a() {
        try {
            return new File("/proc/" + Process.myPid() + "/fd").listFiles().length;
        } catch (Throwable unused) {
            return -1;
        }
    }
}
