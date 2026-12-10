package ru.yoomoney.sdk.kassa.payments.p469di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.config.InterfaceC27026e;
import ru.yoomoney.sdk.kassa.payments.http.C27272b;
import ru.yoomoney.sdk.kassa.payments.http.InterfaceC27271a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.q */
/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27238q implements Factory<InterfaceC27271a> {

    /* JADX INFO: renamed from: a */
    public final C27236p f192553a;

    /* JADX INFO: renamed from: b */
    public final Provider f192554b;

    /* JADX INFO: renamed from: c */
    public final Provider f192555c;

    public C27238q(C27236p c27236p, Provider provider, Provider provider2) {
        this.f192553a = c27236p;
        this.f192554b = provider;
        this.f192555c = provider2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27236p c27236p = this.f192553a;
        TestParameters testParameters = (TestParameters) this.f192554b.get();
        InterfaceC27026e configRepository = (InterfaceC27026e) this.f192555c.get();
        c27236p.getClass();
        Intrinsics.m151744j(testParameters, "testParameters");
        Intrinsics.m151744j(configRepository, "configRepository");
        return (InterfaceC27271a) Preconditions.m143820e(new C27272b(configRepository, testParameters.getHostParameters()));
    }
}
