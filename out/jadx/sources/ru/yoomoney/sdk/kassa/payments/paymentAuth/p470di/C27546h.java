package ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27561g1;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.di.h */
/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27546h implements Factory<InterfaceC27561g1> {

    /* JADX INFO: renamed from: a */
    public final C27544f f193252a;

    /* JADX INFO: renamed from: b */
    public final Provider f193253b;

    /* JADX INFO: renamed from: c */
    public final Provider f193254c;

    public C27546h(C27544f c27544f, Factory factory, Provider provider) {
        this.f193252a = c27544f;
        this.f193253b = factory;
        this.f193254c = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27544f c27544f = this.f193252a;
        TestParameters testParameters = (TestParameters) this.f193253b.get();
        Object tokensStorage = (C27728i) this.f193254c.get();
        c27544f.getClass();
        Intrinsics.m151744j(testParameters, "testParameters");
        Intrinsics.m151744j(tokensStorage, "tokensStorage");
        if (testParameters.getMockConfiguration() != null) {
            tokensStorage = new C27539a();
        }
        return (InterfaceC27561g1) Preconditions.m143820e(tokensStorage);
    }
}
