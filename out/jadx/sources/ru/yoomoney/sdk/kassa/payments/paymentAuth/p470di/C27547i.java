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
import ru.yoomoney.sdk.kassa.payments.paymentAuth.C27559g;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27564h1;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.di.i */
/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27547i implements Factory<InterfaceC27564h1> {

    /* JADX INFO: renamed from: a */
    public final C27544f f193255a;

    /* JADX INFO: renamed from: b */
    public final Provider f193256b;

    /* JADX INFO: renamed from: c */
    public final Provider f193257c;

    public C27547i(C27544f c27544f, Factory factory, Provider provider) {
        this.f193255a = c27544f;
        this.f193256b = factory;
        this.f193257c = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27544f c27544f = this.f193255a;
        TestParameters testParameters = (TestParameters) this.f193256b.get();
        Object apiV3PaymentAuthRepository = (C27530b) this.f193257c.get();
        c27544f.getClass();
        Intrinsics.m151744j(testParameters, "testParameters");
        Intrinsics.m151744j(apiV3PaymentAuthRepository, "apiV3PaymentAuthRepository");
        if (testParameters.getMockConfiguration() != null) {
            apiV3PaymentAuthRepository = new C27559g();
        }
        return (InterfaceC27564h1) Preconditions.m143820e(apiV3PaymentAuthRepository);
    }
}
