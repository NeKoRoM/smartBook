package ru.yoomoney.sdk.kassa.payments.p469di.module;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27004c;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.config.InterfaceC27026e;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27341r;
import ru.yoomoney.sdk.kassa.payments.model.C27405p;
import ru.yoomoney.sdk.kassa.payments.payment.loadOptionList.InterfaceC27434b;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.C27618a;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.C27630d;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.C27642g;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.h0 */
/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27214h0 implements Factory<InterfaceC27434b> {

    /* JADX INFO: renamed from: a */
    public final C27211g0 f192496a;

    /* JADX INFO: renamed from: b */
    public final Provider f192497b;

    /* JADX INFO: renamed from: c */
    public final Provider f192498c;

    /* JADX INFO: renamed from: d */
    public final Provider f192499d;

    /* JADX INFO: renamed from: e */
    public final Provider f192500e;

    /* JADX INFO: renamed from: f */
    public final Provider f192501f;

    /* JADX INFO: renamed from: g */
    public final Provider f192502g;

    public C27214h0(C27211g0 c27211g0, Factory factory, Factory factory2, Factory factory3, Provider provider, Provider provider2, Provider provider3) {
        this.f192496a = c27211g0;
        this.f192497b = factory;
        this.f192498c = factory2;
        this.f192499d = factory3;
        this.f192500e = provider;
        this.f192501f = provider2;
        this.f192502g = provider3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27211g0 c27211g0 = this.f192496a;
        Context context = (Context) this.f192497b.get();
        PaymentParameters paymentParameters = (PaymentParameters) this.f192498c.get();
        TestParameters testParameters = (TestParameters) this.f192499d.get();
        InterfaceC27341r errorReporter = (InterfaceC27341r) this.f192500e.get();
        InterfaceC27026e configRepository = (InterfaceC27026e) this.f192501f.get();
        InterfaceC27004c paymentsApi = (InterfaceC27004c) this.f192502g.get();
        c27211g0.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(paymentParameters, "paymentParameters");
        Intrinsics.m151744j(testParameters, "testParameters");
        Intrinsics.m151744j(errorReporter, "errorReporter");
        Intrinsics.m151744j(configRepository, "configRepository");
        Intrinsics.m151744j(paymentsApi, "paymentsApi");
        return (InterfaceC27434b) Preconditions.m143820e(testParameters.getMockConfiguration() != null ? new C27642g(testParameters.getMockConfiguration().getLinkedCardsCount(), new C27405p(testParameters.getMockConfiguration().getServiceFee(), 2), paymentParameters.getCustomerId()) : new C27630d(context, new C27618a(paymentsApi, configRepository, paymentParameters.getGatewayId(), paymentParameters.getSavePaymentMethod(), paymentParameters.getCustomerId()), errorReporter));
    }
}
