package io.appmetrica.analytics.billingv6.impl;

import com.android.billingclient.api.QueryPurchasesParams;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: renamed from: io.appmetrica.analytics.billingv6.impl.j */
/* JADX INFO: loaded from: classes9.dex */
public final class C23272j extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23273k f162687a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23280r f162688b;

    public C23272j(C23273k c23273k, C23280r c23280r) {
        this.f162687a = c23273k;
        this.f162688b = c23280r;
    }

    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public final void runSafety() {
        if (this.f162687a.f162690b.isReady()) {
            this.f162687a.f162690b.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(this.f162687a.f162689a).build(), this.f162688b);
        } else {
            this.f162687a.f162691c.getWorkerExecutor().execute(new C23271i(this.f162687a, this.f162688b));
        }
    }
}
