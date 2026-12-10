package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.applovin.impl.ob */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4790ob {

    /* JADX INFO: renamed from: a */
    private static boolean f57143a;

    /* JADX INFO: renamed from: a */
    public static void m50439a() {
        f57143a = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m50440a(C5018j c5018j) {
        if (f57143a) {
            return;
        }
        c5018j.m51997D().m49509a(C4540ka.f55754V, "no_ads_loaded");
    }

    /* JADX INFO: renamed from: b */
    public static void m50441b(final C5018j c5018j) {
        Long l2 = (Long) c5018j.m52027a(AbstractC5166ue.f59570D7);
        if (l2.longValue() <= 0) {
            return;
        }
        c5018j.m52066i0().m52700a(new C4516jn(c5018j, true, "submitIntegrationErrorReport", new Runnable() { // from class: com.applovin.impl.s00
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4790ob.m50440a(c5018j);
            }
        }), C5137tm.b.OTHER, TimeUnit.SECONDS.toMillis(l2.longValue()));
    }
}
