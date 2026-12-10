package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.QueryPurchaseHistoryParams;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.billingv6.impl.c */
/* JADX INFO: loaded from: classes9.dex */
public final class C23265c extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23266d f162668a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f162669b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C23278p f162670c;

    public C23265c(C23266d c23266d, String str, C23278p c23278p) {
        this.f162668a = c23266d;
        this.f162669b = str;
        this.f162670c = c23278p;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        if (this.f162668a.f162672b.isReady()) {
            this.f162668a.f162672b.queryPurchaseHistoryAsync(QueryPurchaseHistoryParams.newBuilder().setProductType(this.f162669b).build(), this.f162670c);
        } else {
            this.f162668a.f162673c.getWorkerExecutor().execute(new C23264b(this.f162668a, this.f162670c));
        }
    }
}
