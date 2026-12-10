package ru.yoomoney.sdk.kassa.payments.p469di.module;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.config.InterfaceC27026e;
import ru.yoomoney.sdk.kassa.payments.model.InterfaceC27407q;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.o */
/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27234o implements Factory<InterfaceC27407q> {

    /* JADX INFO: renamed from: a */
    public final C27231n f192544a;

    /* JADX INFO: renamed from: b */
    public final Provider f192545b;

    /* JADX INFO: renamed from: c */
    public final Provider f192546c;

    /* JADX INFO: renamed from: d */
    public final Provider f192547d;

    /* JADX INFO: renamed from: e */
    public final Provider f192548e;

    public C27234o(C27231n c27231n, Factory factory, Provider provider, Provider provider2, Factory factory2) {
        this.f192544a = c27231n;
        this.f192545b = factory;
        this.f192546c = provider;
        this.f192547d = provider2;
        this.f192548e = factory2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27231n c27231n = this.f192544a;
        Context context = (Context) this.f192545b.get();
        PaymentParameters paymentParameters = (PaymentParameters) this.f192546c.get();
        InterfaceC27026e configRepository = (InterfaceC27026e) this.f192547d.get();
        TestParameters testParameters = (TestParameters) this.f192548e.get();
        c27231n.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(paymentParameters, "paymentParameters");
        Intrinsics.m151744j(configRepository, "configRepository");
        Intrinsics.m151744j(testParameters, "testParameters");
        return (InterfaceC27407q) Preconditions.m143820e(new C27228m(context, paymentParameters, testParameters, configRepository));
    }
}
