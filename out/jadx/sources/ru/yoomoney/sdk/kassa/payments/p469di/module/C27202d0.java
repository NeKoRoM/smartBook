package ru.yoomoney.sdk.kassa.payments.p469di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27004c;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27010f;
import ru.yoomoney.sdk.kassa.payments.config.InterfaceC27026e;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.C27065v;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.InterfaceC27064u;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.d0 */
/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27202d0 implements Factory<InterfaceC27064u> {

    /* JADX INFO: renamed from: a */
    public final C27193a0 f192475a;

    /* JADX INFO: renamed from: b */
    public final Provider f192476b;

    /* JADX INFO: renamed from: c */
    public final Provider f192477c;

    /* JADX INFO: renamed from: d */
    public final Provider f192478d;

    public C27202d0(C27193a0 c27193a0, Provider provider, Provider provider2, Provider provider3) {
        this.f192475a = c27193a0;
        this.f192476b = provider;
        this.f192477c = provider2;
        this.f192478d = provider3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27193a0 c27193a0 = this.f192475a;
        InterfaceC27004c paymentsApi = (InterfaceC27004c) this.f192476b.get();
        InterfaceC27010f sberPayApi = (InterfaceC27010f) this.f192477c.get();
        InterfaceC27026e configRepository = (InterfaceC27026e) this.f192478d.get();
        c27193a0.getClass();
        Intrinsics.m151744j(paymentsApi, "paymentsApi");
        Intrinsics.m151744j(sberPayApi, "sberPayApi");
        Intrinsics.m151744j(configRepository, "configRepository");
        return (InterfaceC27064u) Preconditions.m143820e(new C27065v(paymentsApi, sberPayApi, configRepository));
    }
}
