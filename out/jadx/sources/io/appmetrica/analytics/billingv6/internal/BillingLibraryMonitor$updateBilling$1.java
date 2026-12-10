package io.appmetrica.analytics.billingv6.internal;

import com.android.billingclient.api.BillingClient;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoManager;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoSender;
import io.appmetrica.analytics.billinginterface.internal.update.UpdatePolicy;
import io.appmetrica.analytics.billingv6.impl.C23266d;
import io.appmetrica.analytics.billingv6.impl.C23269g;
import io.appmetrica.analytics.billingv6.impl.C23281s;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, m150671d2 = {"io/appmetrica/analytics/billingv6/internal/BillingLibraryMonitor$updateBilling$1", "Lio/appmetrica/analytics/coreutils/internal/executors/SafeRunnable;", "", "runSafety", "billing-v6_release"}, m150672k = 1, m150673mv = {1, 6, 0})
public final class BillingLibraryMonitor$updateBilling$1 extends SafeRunnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ BillingLibraryMonitor f162727a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ BillingConfig f162728b;

    BillingLibraryMonitor$updateBilling$1(BillingLibraryMonitor billingLibraryMonitor, BillingConfig billingConfig) {
        this.f162727a = billingLibraryMonitor;
        this.f162728b = billingConfig;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [io.appmetrica.analytics.billingv6.internal.BillingLibraryMonitor$updateBilling$1$runSafety$1] */
    @Override // io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable
    public void runSafety() {
        BillingClient billingClientBuild = BillingClient.newBuilder(this.f162727a.f162720a).setListener(new C23281s()).enablePendingPurchases().build();
        BillingConfig billingConfig = this.f162728b;
        final BillingLibraryMonitor billingLibraryMonitor = this.f162727a;
        ?? r3 = new UtilsProvider() { // from class: io.appmetrica.analytics.billingv6.internal.BillingLibraryMonitor$updateBilling$1$runSafety$1
            @Override // io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider
            @NotNull
            public BillingInfoManager getBillingInfoManager() {
                return billingLibraryMonitor.f162724e;
            }

            @Override // io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider
            @NotNull
            public BillingInfoSender getBillingInfoSender() {
                return billingLibraryMonitor.f162723d;
            }

            @Override // io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider
            @NotNull
            public Executor getUiExecutor() {
                return billingLibraryMonitor.f162722c;
            }

            @Override // io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider
            @NotNull
            public UpdatePolicy getUpdatePolicy() {
                return billingLibraryMonitor.f162725f;
            }

            @Override // io.appmetrica.analytics.billinginterface.internal.library.UtilsProvider
            @NotNull
            public Executor getWorkerExecutor() {
                return billingLibraryMonitor.f162721b;
            }
        };
        billingClientBuild.startConnection(new C23266d(billingConfig, billingClientBuild, r3, new C23269g(billingClientBuild, r3)));
    }
}
