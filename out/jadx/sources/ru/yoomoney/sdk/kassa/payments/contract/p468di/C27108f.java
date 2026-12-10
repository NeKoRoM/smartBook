package ru.yoomoney.sdk.kassa.payments.contract.p468di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27004c;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.MockConfiguration;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.C27519a;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.C27520b;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.InterfaceC27525g;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27561g1;
import ru.yoomoney.sdk.kassa.payments.tmx.C27729a;
import ru.yoomoney.sdk.yooprofiler.YooProfiler;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.di.f */
/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27108f implements Factory<InterfaceC27525g> {

    /* JADX INFO: renamed from: a */
    public final C27105c f192088a;

    /* JADX INFO: renamed from: b */
    public final Provider f192089b;

    /* JADX INFO: renamed from: c */
    public final Provider f192090c;

    /* JADX INFO: renamed from: d */
    public final Provider f192091d;

    /* JADX INFO: renamed from: e */
    public final Provider f192092e;

    /* JADX INFO: renamed from: f */
    public final Provider f192093f;

    /* JADX INFO: renamed from: g */
    public final Provider f192094g;

    public C27108f(C27105c c27105c, Factory factory, Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
        this.f192088a = c27105c;
        this.f192089b = factory;
        this.f192090c = provider;
        this.f192091d = provider2;
        this.f192092e = provider3;
        this.f192093f = provider4;
        this.f192094g = provider5;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27105c c27105c = this.f192088a;
        TestParameters testParameters = (TestParameters) this.f192089b.get();
        PaymentParameters paymentParameters = (PaymentParameters) this.f192090c.get();
        YooProfiler profiler = (YooProfiler) this.f192091d.get();
        InterfaceC27004c paymentsApi = (InterfaceC27004c) this.f192092e.get();
        InterfaceC27561g1 paymentAuthTokenRepository = (InterfaceC27561g1) this.f192093f.get();
        C27729a profilingSessionIdStorage = (C27729a) this.f192094g.get();
        c27105c.getClass();
        Intrinsics.m151744j(testParameters, "testParameters");
        Intrinsics.m151744j(paymentParameters, "paymentParameters");
        Intrinsics.m151744j(profiler, "profiler");
        Intrinsics.m151744j(paymentsApi, "paymentsApi");
        Intrinsics.m151744j(paymentAuthTokenRepository, "paymentAuthTokenRepository");
        Intrinsics.m151744j(profilingSessionIdStorage, "profilingSessionIdStorage");
        MockConfiguration mockConfiguration = testParameters.getMockConfiguration();
        return (InterfaceC27525g) Preconditions.m143820e(mockConfiguration != null ? new C27520b(mockConfiguration.getCompleteWithError()) : new C27519a(profilingSessionIdStorage, profiler, paymentsApi, paymentParameters.getCustomerId(), paymentAuthTokenRepository));
    }
}
