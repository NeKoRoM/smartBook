package ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.C27530b;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.C27562h;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27573k1;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.di.k */
/* JADX INFO: loaded from: classes5.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27549k implements Factory<InterfaceC27573k1> {

    /* JADX INFO: renamed from: a */
    public final C27544f f193262a;

    /* JADX INFO: renamed from: b */
    public final Provider f193263b;

    /* JADX INFO: renamed from: c */
    public final Provider f193264c;

    public C27549k(C27544f c27544f, Factory factory, Provider provider) {
        this.f193262a = c27544f;
        this.f193263b = factory;
        this.f193264c = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27544f c27544f = this.f193262a;
        TestParameters testParameters = (TestParameters) this.f193263b.get();
        Object apiV3PaymentAuthRepository = (C27530b) this.f193264c.get();
        c27544f.getClass();
        Intrinsics.m151744j(testParameters, "testParameters");
        Intrinsics.m151744j(apiV3PaymentAuthRepository, "apiV3PaymentAuthRepository");
        if (testParameters.getMockConfiguration() != null) {
            apiV3PaymentAuthRepository = new C27562h();
        }
        return (InterfaceC27573k1) Preconditions.m143820e(apiV3PaymentAuthRepository);
    }
}
