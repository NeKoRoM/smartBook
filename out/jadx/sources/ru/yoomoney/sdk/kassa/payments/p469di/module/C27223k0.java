package ru.yoomoney.sdk.kassa.payments.p469di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27428b;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27431e;
import ru.yoomoney.sdk.kassa.payments.payment.loadOptionList.InterfaceC27434b;
import ru.yoomoney.sdk.kassa.payments.payment.loadPaymentInfo.InterfaceC27435a;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.C27657j2;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27653i2;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27669m2;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.k0 */
/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27223k0 implements Factory<InterfaceC27653i2> {

    /* JADX INFO: renamed from: a */
    public final C27217i0 f192515a;

    /* JADX INFO: renamed from: b */
    public final Provider f192516b;

    /* JADX INFO: renamed from: c */
    public final Provider f192517c;

    /* JADX INFO: renamed from: d */
    public final Provider f192518d;

    /* JADX INFO: renamed from: e */
    public final Provider f192519e;

    /* JADX INFO: renamed from: f */
    public final Provider f192520f;

    /* JADX INFO: renamed from: g */
    public final Provider f192521g;

    /* JADX INFO: renamed from: h */
    public final Provider f192522h;

    public C27223k0(C27217i0 c27217i0, Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7) {
        this.f192515a = c27217i0;
        this.f192516b = provider;
        this.f192517c = provider2;
        this.f192518d = provider3;
        this.f192519e = provider4;
        this.f192520f = provider5;
        this.f192521g = provider6;
        this.f192522h = provider7;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27217i0 c27217i0 = this.f192515a;
        PaymentParameters paymentParameters = (PaymentParameters) this.f192516b.get();
        InterfaceC27434b paymentOptionListRepository = (InterfaceC27434b) this.f192517c.get();
        InterfaceC27431e saveLoadedPaymentOptionsListRepository = (InterfaceC27431e) this.f192518d.get();
        InterfaceC27435a paymentMethodInfoGateway = (InterfaceC27435a) this.f192519e.get();
        InterfaceC27428b currentUserRepository = (InterfaceC27428b) this.f192520f.get();
        InterfaceC27429c loadedPaymentOptionListRepository = (InterfaceC27429c) this.f192521g.get();
        InterfaceC27669m2 shopPropertiesRepository = (InterfaceC27669m2) this.f192522h.get();
        c27217i0.getClass();
        Intrinsics.m151744j(paymentParameters, "paymentParameters");
        Intrinsics.m151744j(paymentOptionListRepository, "paymentOptionListRepository");
        Intrinsics.m151744j(saveLoadedPaymentOptionsListRepository, "saveLoadedPaymentOptionsListRepository");
        Intrinsics.m151744j(paymentMethodInfoGateway, "paymentMethodInfoGateway");
        Intrinsics.m151744j(currentUserRepository, "currentUserRepository");
        Intrinsics.m151744j(loadedPaymentOptionListRepository, "loadedPaymentOptionListRepository");
        Intrinsics.m151744j(shopPropertiesRepository, "shopPropertiesRepository");
        return (InterfaceC27653i2) Preconditions.m143820e(new C27657j2(paymentParameters.getPaymentMethodTypes(), paymentOptionListRepository, saveLoadedPaymentOptionsListRepository, paymentMethodInfoGateway, currentUserRepository, loadedPaymentOptionListRepository, shopPropertiesRepository));
    }
}
