package ru.yoomoney.sdk.kassa.payments.contract.p468di;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.logout.C27284b;
import ru.yoomoney.sdk.kassa.payments.logout.InterfaceC27283a;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27428b;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27561g1;
import ru.yoomoney.sdk.kassa.payments.secure.C27720a;
import ru.yoomoney.sdk.kassa.payments.secure.C27724e;
import ru.yoomoney.sdk.kassa.payments.secure.C27725f;
import ru.yoomoney.sdk.kassa.payments.secure.C27727h;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;
import ru.yoomoney.sdk.kassa.payments.tmx.C27729a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.di.e */
/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27107e implements Factory<InterfaceC27283a> {

    /* JADX INFO: renamed from: a */
    public final C27105c f192076a;

    /* JADX INFO: renamed from: b */
    public final Provider f192077b;

    /* JADX INFO: renamed from: c */
    public final Provider f192078c;

    /* JADX INFO: renamed from: d */
    public final Provider f192079d;

    /* JADX INFO: renamed from: e */
    public final Provider f192080e;

    /* JADX INFO: renamed from: f */
    public final Provider f192081f;

    /* JADX INFO: renamed from: g */
    public final Provider f192082g;

    /* JADX INFO: renamed from: h */
    public final Provider f192083h;

    /* JADX INFO: renamed from: i */
    public final Provider f192084i;

    /* JADX INFO: renamed from: j */
    public final Provider f192085j;

    /* JADX INFO: renamed from: k */
    public final Provider f192086k;

    /* JADX INFO: renamed from: l */
    public final Provider f192087l;

    public C27107e(C27105c c27105c, Factory factory, Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
        this.f192076a = c27105c;
        this.f192077b = factory;
        this.f192078c = provider;
        this.f192079d = provider2;
        this.f192080e = provider3;
        this.f192081f = provider4;
        this.f192082g = provider5;
        this.f192083h = provider6;
        this.f192084i = provider7;
        this.f192085j = provider8;
        this.f192086k = provider9;
        this.f192087l = provider10;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27105c c27105c = this.f192076a;
        Context context = (Context) this.f192077b.get();
        InterfaceC27428b currentUserRepository = (InterfaceC27428b) this.f192078c.get();
        C27728i userAuthInfoRepository = (C27728i) this.f192079d.get();
        InterfaceC27561g1 paymentAuthTokenRepository = (InterfaceC27561g1) this.f192080e.get();
        C27729a profilingSessionIdStorage = (C27729a) this.f192081f.get();
        PaymentParameters paymentParameters = (PaymentParameters) this.f192082g.get();
        C27727h ivStorage = (C27727h) this.f192083h.get();
        C27725f encrypt = (C27725f) this.f192084i.get();
        C27720a keyStorage = (C27720a) this.f192085j.get();
        C27724e decrypt = (C27724e) this.f192086k.get();
        InterfaceC27429c loadedPaymentOptionListRepository = (InterfaceC27429c) this.f192087l.get();
        c27105c.getClass();
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(currentUserRepository, "currentUserRepository");
        Intrinsics.m151744j(userAuthInfoRepository, "userAuthInfoRepository");
        Intrinsics.m151744j(paymentAuthTokenRepository, "paymentAuthTokenRepository");
        Intrinsics.m151744j(profilingSessionIdStorage, "profilingSessionIdStorage");
        Intrinsics.m151744j(paymentParameters, "paymentParameters");
        Intrinsics.m151744j(ivStorage, "ivStorage");
        Intrinsics.m151744j(encrypt, "encrypt");
        Intrinsics.m151744j(keyStorage, "keyStorage");
        Intrinsics.m151744j(decrypt, "decrypt");
        Intrinsics.m151744j(loadedPaymentOptionListRepository, "loadedPaymentOptionListRepository");
        return (InterfaceC27283a) Preconditions.m143820e(new C27284b(currentUserRepository, userAuthInfoRepository, paymentAuthTokenRepository, loadedPaymentOptionListRepository, profilingSessionIdStorage, new C27103a(ivStorage, keyStorage, encrypt, decrypt), new C27104b(context, paymentParameters)));
    }
}
