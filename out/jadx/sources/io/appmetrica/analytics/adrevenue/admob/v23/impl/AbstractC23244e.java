package io.appmetrica.analytics.adrevenue.admob.v23.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.modulesapi.internal.client.ClientContext;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenue;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor;

/* JADX INFO: renamed from: io.appmetrica.analytics.adrevenue.admob.v23.impl.e */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC23244e implements ModuleAdRevenueProcessor {

    /* JADX INFO: renamed from: a */
    @NonNull
    protected final C23241b f162645a;

    /* JADX INFO: renamed from: b */
    public final ClientContext f162646b;

    public AbstractC23244e(@NonNull C23241b c23241b, @NonNull ClientContext clientContext) {
        this.f162645a = c23241b;
        this.f162646b = clientContext;
    }

    /* JADX INFO: renamed from: a */
    public final void m143900a(@NonNull ModuleAdRevenue moduleAdRevenue) {
        this.f162646b.getModuleAdRevenueContext().getAdRevenueReporter().reportAutoAdRevenue(moduleAdRevenue);
        LoggerStorage.getMainPublicOrAnonymousLogger().info("Ad Revenue from AdMob was reported", new Object[0]);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor
    @NonNull
    public final String getDescription() {
        return "AdMob";
    }
}
