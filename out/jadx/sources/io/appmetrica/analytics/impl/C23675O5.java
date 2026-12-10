package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessorsHolder;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueReporter;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.O5 */
/* JADX INFO: loaded from: classes11.dex */
public final class C23675O5 implements InterfaceC23651N5 {

    /* JADX INFO: renamed from: a */
    public final ModuleAdRevenueReporter f163645a;

    /* JADX INFO: renamed from: b */
    public final C24360p5 f163646b;

    public C23675O5(@NotNull ModuleAdRevenueReporter moduleAdRevenueReporter, @NotNull C24360p5 c24360p5) {
        this.f163645a = moduleAdRevenueReporter;
        this.f163646b = c24360p5;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23651N5, io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueContext
    @NotNull
    public final C24360p5 getAdRevenueProcessorsHolder() {
        return this.f163646b;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueContext
    public final ModuleAdRevenueProcessorsHolder getAdRevenueProcessorsHolder() {
        return this.f163646b;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23651N5, io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueContext
    @NotNull
    public final ModuleAdRevenueReporter getAdRevenueReporter() {
        return this.f163645a;
    }
}
