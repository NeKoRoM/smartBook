package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.c0 */
/* JADX INFO: loaded from: classes.dex */
public final class C24011c0 {

    /* JADX INFO: renamed from: a */
    public final HashMap f164455a = new HashMap();

    /* JADX INFO: renamed from: a */
    public final synchronized C23984b0 m144959a(C23937Z4 c23937z4, PublicLogger publicLogger, C24317ne c24317ne) {
        C23984b0 c23984b0;
        c23984b0 = (C23984b0) this.f164455a.get(c23937z4.toString());
        if (c23984b0 == null) {
            C23957a0 c23957a0M145578d = c24317ne.m145578d();
            c23984b0 = new C23984b0(c23957a0M145578d.f164330a, c23957a0M145578d.f164331b, new C24453sk(publicLogger, "[App Environment]"));
            this.f164455a.put(c23937z4.toString(), c23984b0);
        }
        return c23984b0;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m144960a(C23957a0 c23957a0, C24317ne c24317ne) {
        c24317ne.m145574a(c23957a0).m145629b();
    }
}
