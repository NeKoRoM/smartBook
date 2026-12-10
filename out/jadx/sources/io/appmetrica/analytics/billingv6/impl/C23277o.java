package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.QueryProductDetailsParams;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.billingv6.impl.o */
/* JADX INFO: loaded from: classes9.dex */
public final class C23277o extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23278p f162703a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List f162704b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C23273k f162705c;

    public C23277o(C23278p c23278p, List list, C23273k c23273k) {
        this.f162703a = c23278p;
        this.f162704b = list;
        this.f162705c = c23273k;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        if (!this.f162703a.f162707b.isReady()) {
            this.f162703a.f162708c.getWorkerExecutor().execute(new C23276n(this.f162703a, this.f162705c));
            return;
        }
        BillingClient billingClient = this.f162703a.f162707b;
        QueryProductDetailsParams.Builder builderNewBuilder = QueryProductDetailsParams.newBuilder();
        List list = this.f162704b;
        C23278p c23278p = this.f162703a;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(QueryProductDetailsParams.Product.newBuilder().setProductId((String) it.next()).setProductType(c23278p.f162709d).build());
        }
        billingClient.queryProductDetailsAsync(builderNewBuilder.setProductList(arrayList).build(), this.f162705c);
    }
}
