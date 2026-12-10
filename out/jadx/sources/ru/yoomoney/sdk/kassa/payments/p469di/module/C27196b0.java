package ru.yoomoney.sdk.kassa.payments.p469di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27004c;
import ru.yoomoney.sdk.kassa.payments.confirmation.sbp.C27088s;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.b0 */
/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27196b0 implements Factory<C27088s> {

    /* JADX INFO: renamed from: a */
    public final C27193a0 f192463a;

    /* JADX INFO: renamed from: b */
    public final Provider f192464b;

    public C27196b0(C27193a0 c27193a0, Provider provider) {
        this.f192463a = c27193a0;
        this.f192464b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27193a0 c27193a0 = this.f192463a;
        InterfaceC27004c paymentsApi = (InterfaceC27004c) this.f192464b.get();
        c27193a0.getClass();
        Intrinsics.m151744j(paymentsApi, "paymentsApi");
        return (C27088s) Preconditions.m143820e(new C27088s(paymentsApi));
    }
}
