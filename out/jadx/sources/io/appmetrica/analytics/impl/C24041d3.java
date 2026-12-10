package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.billinginterface.internal.ProductInfo;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoSender;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.d3 */
/* JADX INFO: loaded from: classes7.dex */
public final class C24041d3 implements BillingInfoSender {

    /* JADX INFO: renamed from: a */
    public final InterfaceC23632Ma f164572a;

    /* JADX INFO: renamed from: b */
    public final ICommonExecutor f164573b;

    public C24041d3(@NonNull InterfaceC23632Ma interfaceC23632Ma) {
        this(interfaceC23632Ma, C24235ka.m145367h().m145389u().m145897e());
    }

    public C24041d3(@NonNull InterfaceC23632Ma interfaceC23632Ma, @NonNull ICommonExecutor iCommonExecutor) {
        this.f164572a = interfaceC23632Ma;
        this.f164573b = iCommonExecutor;
    }

    @Override // io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoSender
    public final void sendInfo(@NonNull List<ProductInfo> list) {
        Iterator<ProductInfo> it = list.iterator();
        while (it.hasNext()) {
            this.f164573b.execute(new C24014c3(this, it.next()));
        }
    }
}
