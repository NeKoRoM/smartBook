package ru.yoomoney.sdk.kassa.payments.contract.p468di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.auth.api.account.AccountRepository;
import ru.yoomoney.sdk.kassa.payments.contract.C27160y0;
import ru.yoomoney.sdk.kassa.payments.contract.InterfaceC27158x0;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27427a;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.di.g */
/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27109g implements Factory<InterfaceC27158x0> {

    /* JADX INFO: renamed from: a */
    public final C27105c f192095a;

    /* JADX INFO: renamed from: b */
    public final Provider f192096b;

    /* JADX INFO: renamed from: c */
    public final Provider f192097c;

    /* JADX INFO: renamed from: d */
    public final Provider f192098d;

    /* JADX INFO: renamed from: e */
    public final Provider f192099e;

    public C27109g(C27105c c27105c, Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.f192095a = c27105c;
        this.f192096b = provider;
        this.f192097c = provider2;
        this.f192098d = provider3;
        this.f192099e = provider4;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27105c c27105c = this.f192095a;
        InterfaceC27429c getLoadedPaymentOptionListRepository = (InterfaceC27429c) this.f192096b.get();
        InterfaceC27427a checkPaymentAuthRequiredGateway = (InterfaceC27427a) this.f192097c.get();
        AccountRepository accountRepository = (AccountRepository) this.f192098d.get();
        C27728i userAuthInfoRepository = (C27728i) this.f192099e.get();
        c27105c.getClass();
        Intrinsics.m151744j(getLoadedPaymentOptionListRepository, "getLoadedPaymentOptionListRepository");
        Intrinsics.m151744j(checkPaymentAuthRequiredGateway, "checkPaymentAuthRequiredGateway");
        Intrinsics.m151744j(accountRepository, "accountRepository");
        Intrinsics.m151744j(userAuthInfoRepository, "userAuthInfoRepository");
        return (InterfaceC27158x0) Preconditions.m143820e(new C27160y0(getLoadedPaymentOptionListRepository, checkPaymentAuthRequiredGateway, accountRepository, userAuthInfoRepository));
    }
}
