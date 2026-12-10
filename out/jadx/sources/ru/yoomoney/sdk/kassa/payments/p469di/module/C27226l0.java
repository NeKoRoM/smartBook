package ru.yoomoney.sdk.kassa.payments.p469di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c;
import ru.yoomoney.sdk.kassa.payments.payment.unbindCard.InterfaceC27526a;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.unbind.C27703b;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.unbind.InterfaceC27702a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.l0 */
/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27226l0 implements Factory<InterfaceC27702a> {

    /* JADX INFO: renamed from: a */
    public final C27217i0 f192531a;

    /* JADX INFO: renamed from: b */
    public final Provider f192532b;

    /* JADX INFO: renamed from: c */
    public final Provider f192533c;

    public C27226l0(C27217i0 c27217i0, Provider provider, Provider provider2) {
        this.f192531a = c27217i0;
        this.f192532b = provider;
        this.f192533c = provider2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27217i0 c27217i0 = this.f192531a;
        InterfaceC27526a unbindCardInfoGateway = (InterfaceC27526a) this.f192532b.get();
        InterfaceC27429c getLoadedPaymentOptionListRepository = (InterfaceC27429c) this.f192533c.get();
        c27217i0.getClass();
        Intrinsics.m151744j(unbindCardInfoGateway, "unbindCardInfoGateway");
        Intrinsics.m151744j(getLoadedPaymentOptionListRepository, "getLoadedPaymentOptionListRepository");
        return (InterfaceC27702a) Preconditions.m143820e(new C27703b(unbindCardInfoGateway, getLoadedPaymentOptionListRepository));
    }
}
