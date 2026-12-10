package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.billingv6.internal.BillingLibraryMonitor$updateBilling$1$runSafety$1;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: io.appmetrica.analytics.billingv6.impl.g */
/* JADX INFO: loaded from: classes.dex */
public final class C23269g {

    /* JADX INFO: renamed from: a */
    public final BillingClient f162679a;

    /* JADX INFO: renamed from: b */
    public final UtilsProvider f162680b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashSet f162681c = new LinkedHashSet();

    public C23269g(BillingClient billingClient, BillingLibraryMonitor$updateBilling$1$runSafety$1 billingLibraryMonitor$updateBilling$1$runSafety$1) {
        this.f162679a = billingClient;
        this.f162680b = billingLibraryMonitor$updateBilling$1$runSafety$1;
    }

    /* JADX INFO: renamed from: a */
    public final void m143901a(Object obj) {
        this.f162681c.remove(obj);
        if (this.f162681c.size() == 0) {
            this.f162680b.getUiExecutor().execute(new C23268f(this));
        }
    }
}
