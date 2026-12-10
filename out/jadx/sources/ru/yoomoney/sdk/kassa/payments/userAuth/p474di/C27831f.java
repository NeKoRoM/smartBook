package ru.yoomoney.sdk.kassa.payments.userAuth.p474di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.MockConfiguration;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27427a;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.di.f */
/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27831f implements Factory<InterfaceC27427a> {

    /* JADX INFO: renamed from: a */
    public final C27829d f194054a;

    /* JADX INFO: renamed from: b */
    public final Provider f194055b;

    /* JADX INFO: renamed from: c */
    public final Provider f194056c;

    public C27831f(C27829d c27829d, Factory factory, Provider provider) {
        this.f194054a = c27829d;
        this.f194055b = factory;
        this.f194056c = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27829d c27829d = this.f194054a;
        TestParameters testParameters = (TestParameters) this.f194055b.get();
        Object tokensStorage = (C27728i) this.f194056c.get();
        c27829d.getClass();
        Intrinsics.m151744j(testParameters, "testParameters");
        Intrinsics.m151744j(tokensStorage, "tokensStorage");
        MockConfiguration mockConfiguration = testParameters.getMockConfiguration();
        if (mockConfiguration != null && mockConfiguration.getPaymentAuthPassed()) {
            tokensStorage = new C27826a();
        }
        return (InterfaceC27427a) Preconditions.m143820e(tokensStorage);
    }
}
