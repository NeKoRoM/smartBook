package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PurchasesResponseListener;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: io.appmetrica.analytics.billingv6.impl.r */
/* JADX INFO: loaded from: classes5.dex */
public final class C23280r implements PurchasesResponseListener {

    /* JADX INFO: renamed from: a */
    public final UtilsProvider f162714a;

    /* JADX INFO: renamed from: b */
    public final Function0 f162715b;

    /* JADX INFO: renamed from: c */
    public final List f162716c;

    /* JADX INFO: renamed from: d */
    public final List f162717d;

    /* JADX INFO: renamed from: e */
    public final C23269g f162718e;

    public C23280r(UtilsProvider utilsProvider, Function0 function0, List list, List list2, C23269g c23269g) {
        this.f162714a = utilsProvider;
        this.f162715b = function0;
        this.f162716c = list;
        this.f162717d = list2;
        this.f162718e = c23269g;
    }

    @Override // com.android.billingclient.api.PurchasesResponseListener
    public final void onQueryPurchasesResponse(BillingResult billingResult, List list) {
        this.f162714a.getWorkerExecutor().execute(new C23279q(this, billingResult, list));
    }
}
