package ru.yoomoney.sdk.kassa.payments.unbind.p473di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c;
import ru.yoomoney.sdk.kassa.payments.payment.unbindCard.InterfaceC27526a;
import ru.yoomoney.sdk.kassa.payments.unbind.C27817x;
import ru.yoomoney.sdk.kassa.payments.unbind.InterfaceC27816w;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.di.e */
/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27796e implements Factory<InterfaceC27816w> {

    /* JADX INFO: renamed from: a */
    public final C27794c f193945a;

    /* JADX INFO: renamed from: b */
    public final Provider f193946b;

    /* JADX INFO: renamed from: c */
    public final Provider f193947c;

    public C27796e(C27794c c27794c, Provider provider, Provider provider2) {
        this.f193945a = c27794c;
        this.f193946b = provider;
        this.f193947c = provider2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27794c c27794c = this.f193945a;
        InterfaceC27526a unbindCardInfoGateway = (InterfaceC27526a) this.f193946b.get();
        InterfaceC27429c getLoadedPaymentOptionListRepository = (InterfaceC27429c) this.f193947c.get();
        c27794c.getClass();
        Intrinsics.m151744j(unbindCardInfoGateway, "unbindCardInfoGateway");
        Intrinsics.m151744j(getLoadedPaymentOptionListRepository, "getLoadedPaymentOptionListRepository");
        return (InterfaceC27816w) Preconditions.m143820e(new C27817x(unbindCardInfoGateway, getLoadedPaymentOptionListRepository));
    }
}
