package ru.yoomoney.sdk.kassa.payments.tokenize.p471di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27427a;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.InterfaceC27525g;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27561g1;
import ru.yoomoney.sdk.kassa.payments.tokenize.C27731a0;
import ru.yoomoney.sdk.kassa.payments.tokenize.InterfaceC27763z;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.di.f */
/* JADX INFO: loaded from: classes10.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27740f implements Factory<InterfaceC27763z> {

    /* JADX INFO: renamed from: a */
    public final C27739e f193830a;

    /* JADX INFO: renamed from: b */
    public final Provider f193831b;

    /* JADX INFO: renamed from: c */
    public final Provider f193832c;

    /* JADX INFO: renamed from: d */
    public final Provider f193833d;

    /* JADX INFO: renamed from: e */
    public final Provider f193834e;

    public C27740f(C27739e c27739e, Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.f193830a = c27739e;
        this.f193831b = provider;
        this.f193832c = provider2;
        this.f193833d = provider3;
        this.f193834e = provider4;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27739e c27739e = this.f193830a;
        InterfaceC27429c getLoadedPaymentOptionListRepository = (InterfaceC27429c) this.f193831b.get();
        InterfaceC27525g tokenizeRepository = (InterfaceC27525g) this.f193832c.get();
        InterfaceC27427a checkPaymentAuthRequiredGateway = (InterfaceC27427a) this.f193833d.get();
        InterfaceC27561g1 paymenPaymentAuthTokenRepository = (InterfaceC27561g1) this.f193834e.get();
        c27739e.getClass();
        Intrinsics.m151744j(getLoadedPaymentOptionListRepository, "getLoadedPaymentOptionListRepository");
        Intrinsics.m151744j(tokenizeRepository, "tokenizeRepository");
        Intrinsics.m151744j(checkPaymentAuthRequiredGateway, "checkPaymentAuthRequiredGateway");
        Intrinsics.m151744j(paymenPaymentAuthTokenRepository, "paymenPaymentAuthTokenRepository");
        return (InterfaceC27763z) Preconditions.m143820e(new C27731a0(getLoadedPaymentOptionListRepository, tokenizeRepository, checkPaymentAuthRequiredGateway, paymenPaymentAuthTokenRepository));
    }
}
