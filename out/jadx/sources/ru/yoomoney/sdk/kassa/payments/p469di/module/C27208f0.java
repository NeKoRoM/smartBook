package ru.yoomoney.sdk.kassa.payments.p469di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27004c;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.payment.loadPaymentInfo.InterfaceC27435a;
import ru.yoomoney.sdk.kassa.payments.paymentMethodInfo.C27613a;
import ru.yoomoney.sdk.kassa.payments.paymentMethodInfo.C27614b;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.f0 */
/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27208f0 implements Factory<InterfaceC27435a> {

    /* JADX INFO: renamed from: a */
    public final C27205e0 f192484a;

    /* JADX INFO: renamed from: b */
    public final Provider f192485b;

    /* JADX INFO: renamed from: c */
    public final Provider f192486c;

    public C27208f0(C27205e0 c27205e0, Provider provider, Factory factory) {
        this.f192484a = c27205e0;
        this.f192485b = provider;
        this.f192486c = factory;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27205e0 c27205e0 = this.f192484a;
        InterfaceC27004c paymentsApi = (InterfaceC27004c) this.f192485b.get();
        TestParameters testParameters = (TestParameters) this.f192486c.get();
        c27205e0.getClass();
        Intrinsics.m151744j(paymentsApi, "paymentsApi");
        Intrinsics.m151744j(testParameters, "testParameters");
        return (InterfaceC27435a) Preconditions.m143820e(testParameters.getMockConfiguration() != null ? new C27614b() : new C27613a(paymentsApi));
    }
}
