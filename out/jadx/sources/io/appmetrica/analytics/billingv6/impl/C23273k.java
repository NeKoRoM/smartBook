package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetailsResponseListener;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: io.appmetrica.analytics.billingv6.impl.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C23273k implements ProductDetailsResponseListener {

    /* JADX INFO: renamed from: a */
    public final String f162689a;

    /* JADX INFO: renamed from: b */
    public final BillingClient f162690b;

    /* JADX INFO: renamed from: c */
    public final UtilsProvider f162691c;

    /* JADX INFO: renamed from: d */
    public final Function0 f162692d;

    /* JADX INFO: renamed from: e */
    public final List f162693e;

    /* JADX INFO: renamed from: f */
    public final C23269g f162694f;

    public C23273k(String str, BillingClient billingClient, UtilsProvider utilsProvider, C23275m c23275m, List list, C23269g c23269g) {
        this.f162689a = str;
        this.f162690b = billingClient;
        this.f162691c = utilsProvider;
        this.f162692d = c23275m;
        this.f162693e = list;
        this.f162694f = c23269g;
    }

    @Override // com.android.billingclient.api.ProductDetailsResponseListener
    public final void onProductDetailsResponse(BillingResult billingResult, List list) {
        this.f162691c.getWorkerExecutor().execute(new C23270h(this, billingResult, list));
    }
}
