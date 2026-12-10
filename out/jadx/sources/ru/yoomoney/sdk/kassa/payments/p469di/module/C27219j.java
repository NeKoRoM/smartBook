package ru.yoomoney.sdk.kassa.payments.p469di.module;

import android.content.SharedPreferences;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.MockConfiguration;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.payment.C27432f;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27428b;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.j */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27219j implements Factory<InterfaceC27428b> {

    /* JADX INFO: renamed from: a */
    public final C27216i f192508a;

    /* JADX INFO: renamed from: b */
    public final Provider f192509b;

    /* JADX INFO: renamed from: c */
    public final Provider f192510c;

    /* JADX INFO: renamed from: d */
    public final Provider f192511d;

    public C27219j(C27216i c27216i, Provider provider, Provider provider2, Provider provider3) {
        this.f192508a = c27216i;
        this.f192509b = provider;
        this.f192510c = provider2;
        this.f192511d = provider3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27216i c27216i = this.f192508a;
        C27728i tokensStorage = (C27728i) this.f192509b.get();
        SharedPreferences sharedPreferences = (SharedPreferences) this.f192510c.get();
        TestParameters testParameters = (TestParameters) this.f192511d.get();
        c27216i.getClass();
        Intrinsics.m151744j(tokensStorage, "tokensStorage");
        Intrinsics.m151744j(sharedPreferences, "sharedPreferences");
        Intrinsics.m151744j(testParameters, "testParameters");
        MockConfiguration mockConfiguration = testParameters.getMockConfiguration();
        return (InterfaceC27428b) Preconditions.m143820e((mockConfiguration == null || !mockConfiguration.getPaymentAuthPassed()) ? new C27432f(tokensStorage, sharedPreferences) : new C27213h());
    }
}
