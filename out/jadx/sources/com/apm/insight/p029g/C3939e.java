package com.apm.insight.p029g;

import com.apm.insight.C3944i;
import com.apm.insight.p034l.C3982q;
import com.apm.insight.runtime.p035a.C4001b;

/* JADX INFO: renamed from: com.apm.insight.g.e */
/* JADX INFO: loaded from: classes11.dex */
public class C3939e {
    /* JADX INFO: renamed from: a */
    public static boolean m44698a(long j3) {
        if (C3982q.m45053a(2)) {
            return true;
        }
        if (C3982q.m45053a(1024)) {
            return false;
        }
        return (C4001b.m45243c() == -1 || j3 - C4001b.m45243c() <= C3944i.m44758i().getLaunchCrashInterval()) && !(C3944i.m44762m() && C3944i.m44765p() == 0);
    }
}
