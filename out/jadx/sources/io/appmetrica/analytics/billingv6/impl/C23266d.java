package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.billingv6.internal.BillingLibraryMonitor$updateBilling$1$runSafety$1;

/* JADX INFO: renamed from: io.appmetrica.analytics.billingv6.impl.d */
/* JADX INFO: loaded from: classes14.dex */
public final class C23266d implements BillingClientStateListener {

    /* JADX INFO: renamed from: a */
    public final BillingConfig f162671a;

    /* JADX INFO: renamed from: b */
    public final BillingClient f162672b;

    /* JADX INFO: renamed from: c */
    public final UtilsProvider f162673c;

    /* JADX INFO: renamed from: d */
    public final C23269g f162674d;

    public C23266d(BillingConfig billingConfig, BillingClient billingClient, BillingLibraryMonitor$updateBilling$1$runSafety$1 billingLibraryMonitor$updateBilling$1$runSafety$1, C23269g c23269g) {
        this.f162671a = billingConfig;
        this.f162672b = billingClient;
        this.f162673c = billingLibraryMonitor$updateBilling$1$runSafety$1;
        this.f162674d = c23269g;
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public final void onBillingServiceDisconnected() {
    }

    @Override // com.android.billingclient.api.BillingClientStateListener
    public final void onBillingSetupFinished(BillingResult billingResult) {
        this.f162673c.getWorkerExecutor().execute(new C23263a(this, billingResult));
    }
}
