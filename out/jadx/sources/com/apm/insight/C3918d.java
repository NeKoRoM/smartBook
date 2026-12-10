package com.apm.insight;

import com.apm.insight.p028f.C3932a;
import com.apm.insight.p028f.C3933b;
import com.apm.insight.p034l.C3974i;
import com.apm.insight.runtime.C4023m;
import java.util.Map;

/* JADX INFO: renamed from: com.apm.insight.d */
/* JADX INFO: loaded from: classes11.dex */
public class C3918d {
    public C3918d() {
        C3932a.m44651a();
    }

    /* JADX INFO: renamed from: a */
    public void m44535a(String str) {
        m44536a(str, "EnsureNotReachHere", null);
    }

    /* JADX INFO: renamed from: a */
    public void m44536a(String str, String str2, Map<String, String> map) {
        if (C3944i.m44758i().isEnsureEnable()) {
            C3933b.m44660a(Thread.currentThread().getStackTrace(), 5, str, str2, map);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m44537a(String str, Throwable th) {
        C4023m.m45358a(th, str);
    }

    /* JADX INFO: renamed from: a */
    public void m44538a(Throwable th, String str) {
        if (m44539a(th)) {
            C3933b.m44655a(th, str, true);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m44539a(Throwable th) {
        return C3944i.m44758i().isEnsureEnable() && !C3974i.m44966a(th);
    }
}
