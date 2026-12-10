package ru.yoomoney.sdk.kassa.payments.userAuth.p474di;

import androidx.p504lifecycle.ViewModel;
import com.json.mediationsdk.logger.IronSourceError;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27428b;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27653i2;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;
import ru.yoomoney.sdk.kassa.payments.tmx.C27729a;
import ru.yoomoney.sdk.kassa.payments.userAuth.InterfaceC27820a;
import ru.yoomoney.sdk.march.CodeKt;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.di.k */
/* JADX INFO: loaded from: classes8.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27836k implements Factory<ViewModel> {

    /* JADX INFO: renamed from: a */
    public final C27829d f194067a;

    /* JADX INFO: renamed from: b */
    public final Provider f194068b;

    /* JADX INFO: renamed from: c */
    public final Provider f194069c;

    /* JADX INFO: renamed from: d */
    public final Provider f194070d;

    /* JADX INFO: renamed from: e */
    public final Provider f194071e;

    /* JADX INFO: renamed from: f */
    public final Provider f194072f;

    /* JADX INFO: renamed from: g */
    public final Provider f194073g;

    /* JADX INFO: renamed from: h */
    public final Provider f194074h;

    /* JADX INFO: renamed from: i */
    public final Provider f194075i;

    public C27836k(C27829d c27829d, Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8) {
        this.f194067a = c27829d;
        this.f194068b = provider;
        this.f194069c = provider2;
        this.f194070d = provider3;
        this.f194071e = provider4;
        this.f194072f = provider5;
        this.f194073g = provider6;
        this.f194074h = provider7;
        this.f194075i = provider8;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27829d c27829d = this.f194067a;
        InterfaceC27313f0 reporter = (InterfaceC27313f0) this.f194068b.get();
        PaymentParameters paymentParameters = (PaymentParameters) this.f194069c.get();
        C27729a profilingSessionIdStorage = (C27729a) this.f194070d.get();
        InterfaceC27428b currentUserRepository = (InterfaceC27428b) this.f194071e.get();
        C27728i tokensStorage = (C27728i) this.f194072f.get();
        InterfaceC27653i2 useCase = (InterfaceC27653i2) this.f194073g.get();
        InterfaceC27820a getTransferDataUseCase = (InterfaceC27820a) this.f194074h.get();
        InterfaceC27429c loadedPaymentOptionListRepository = (InterfaceC27429c) this.f194075i.get();
        c27829d.getClass();
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(paymentParameters, "paymentParameters");
        Intrinsics.m151744j(profilingSessionIdStorage, "profilingSessionIdStorage");
        Intrinsics.m151744j(currentUserRepository, "currentUserRepository");
        Intrinsics.m151744j(tokensStorage, "tokensStorage");
        Intrinsics.m151744j(useCase, "useCase");
        Intrinsics.m151744j(getTransferDataUseCase, "getTransferDataUseCase");
        Intrinsics.m151744j(loadedPaymentOptionListRepository, "loadedPaymentOptionListRepository");
        return (ViewModel) Preconditions.m143820e(CodeKt.m167209e("MoneyAuth", C27827b.f194042g, new C27828c(paymentParameters, reporter, currentUserRepository, loadedPaymentOptionListRepository, useCase, tokensStorage, profilingSessionIdStorage, getTransferDataUseCase), null, null, null, null, null, null, null, null, IronSourceError.ERROR_INIT_ALREADY_FINISHED, null));
    }
}
