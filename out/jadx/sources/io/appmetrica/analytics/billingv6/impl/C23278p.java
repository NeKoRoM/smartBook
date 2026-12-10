package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PurchaseHistoryResponseListener;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.billingv6.impl.p */
/* JADX INFO: loaded from: classes14.dex */
public final class C23278p implements PurchaseHistoryResponseListener {

    /* JADX INFO: renamed from: a */
    public final BillingConfig f162706a;

    /* JADX INFO: renamed from: b */
    public final BillingClient f162707b;

    /* JADX INFO: renamed from: c */
    public final UtilsProvider f162708c;

    /* JADX INFO: renamed from: d */
    public final String f162709d;

    /* JADX INFO: renamed from: e */
    public final C23269g f162710e;

    public C23278p(BillingConfig billingConfig, BillingClient billingClient, UtilsProvider utilsProvider, String str, C23269g c23269g) {
        this.f162706a = billingConfig;
        this.f162707b = billingClient;
        this.f162708c = utilsProvider;
        this.f162709d = str;
        this.f162710e = c23269g;
    }

    @Override // com.android.billingclient.api.PurchaseHistoryResponseListener
    public final void onPurchaseHistoryResponse(BillingResult billingResult, List list) {
        this.f162708c.getWorkerExecutor().execute(new C23274l(this, billingResult, list));
    }
}
