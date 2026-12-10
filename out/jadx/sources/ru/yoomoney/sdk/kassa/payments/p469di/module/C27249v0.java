package ru.yoomoney.sdk.kassa.payments.p469di.module;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.C27452d1;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.InterfaceC27449c1;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.InterfaceC27455e1;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.v0 */
/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27249v0 implements Factory<InterfaceC27449c1> {

    /* JADX INFO: renamed from: a */
    public final C27247u0 f192572a;

    /* JADX INFO: renamed from: b */
    public final Provider f192573b;

    /* JADX INFO: renamed from: c */
    public final Provider f192574c;

    public C27249v0(C27247u0 c27247u0, Factory factory, Provider provider) {
        this.f192572a = c27247u0;
        this.f192573b = factory;
        this.f192574c = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27247u0 c27247u0 = this.f192572a;
        Context context = (Context) this.f192573b.get();
        InterfaceC27455e1 bankListRepository = (InterfaceC27455e1) this.f192574c.get();
        c27247u0.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(bankListRepository, "bankListRepository");
        return (InterfaceC27449c1) Preconditions.m143820e(new C27452d1(context, bankListRepository));
    }
}
