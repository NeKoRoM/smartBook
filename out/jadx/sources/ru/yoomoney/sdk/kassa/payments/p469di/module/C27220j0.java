package ru.yoomoney.sdk.kassa.payments.p469di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.config.InterfaceC27026e;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.C27626c;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27622b;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.j0 */
/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27220j0 implements Factory<InterfaceC27622b> {

    /* JADX INFO: renamed from: a */
    public final C27217i0 f192512a;

    /* JADX INFO: renamed from: b */
    public final Provider f192513b;

    public C27220j0(C27217i0 c27217i0, Provider provider) {
        this.f192512a = c27217i0;
        this.f192513b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27217i0 c27217i0 = this.f192512a;
        InterfaceC27026e configRepository = (InterfaceC27026e) this.f192513b.get();
        c27217i0.getClass();
        Intrinsics.m151744j(configRepository, "configRepository");
        return (InterfaceC27622b) Preconditions.m143820e(new C27626c(configRepository));
    }
}
