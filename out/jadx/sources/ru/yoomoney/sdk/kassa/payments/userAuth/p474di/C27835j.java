package ru.yoomoney.sdk.kassa.payments.userAuth.p474di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.metrics.C27305c1;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27427a;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27428b;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.di.j */
/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27835j implements Factory<C27305c1> {

    /* JADX INFO: renamed from: a */
    public final C27829d f194064a;

    /* JADX INFO: renamed from: b */
    public final Provider f194065b;

    /* JADX INFO: renamed from: c */
    public final Provider f194066c;

    public C27835j(C27829d c27829d, Provider provider, Provider provider2) {
        this.f194064a = c27829d;
        this.f194065b = provider;
        this.f194066c = provider2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27829d c27829d = this.f194064a;
        InterfaceC27428b currentUserRepository = (InterfaceC27428b) this.f194065b.get();
        InterfaceC27427a checkPaymentAuthRequiredGateway = (InterfaceC27427a) this.f194066c.get();
        c27829d.getClass();
        Intrinsics.m151744j(currentUserRepository, "currentUserRepository");
        Intrinsics.m151744j(checkPaymentAuthRequiredGateway, "checkPaymentAuthRequiredGateway");
        return (C27305c1) Preconditions.m143820e(new C27305c1(currentUserRepository, checkPaymentAuthRequiredGateway));
    }
}
