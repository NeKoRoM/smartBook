package ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27341r;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27428b;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.C27579m1;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27561g1;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27573k1;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27576l1;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.di.l */
/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27550l implements Factory<InterfaceC27576l1> {

    /* JADX INFO: renamed from: a */
    public final C27544f f193265a;

    /* JADX INFO: renamed from: b */
    public final Provider f193266b;

    /* JADX INFO: renamed from: c */
    public final Provider f193267c;

    /* JADX INFO: renamed from: d */
    public final Provider f193268d;

    /* JADX INFO: renamed from: e */
    public final Provider f193269e;

    public C27550l(C27544f c27544f, Provider provider, Provider provider2, Provider provider3, Provider provider4) {
        this.f193265a = c27544f;
        this.f193266b = provider;
        this.f193267c = provider2;
        this.f193268d = provider3;
        this.f193269e = provider4;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27544f c27544f = this.f193265a;
        InterfaceC27573k1 processPaymentAuthRepository = (InterfaceC27573k1) this.f193266b.get();
        InterfaceC27428b currentUserRepository = (InterfaceC27428b) this.f193267c.get();
        InterfaceC27561g1 paymentAuthTokenRepository = (InterfaceC27561g1) this.f193268d.get();
        InterfaceC27341r errorReporter = (InterfaceC27341r) this.f193269e.get();
        c27544f.getClass();
        Intrinsics.m151744j(processPaymentAuthRepository, "processPaymentAuthRepository");
        Intrinsics.m151744j(currentUserRepository, "currentUserRepository");
        Intrinsics.m151744j(paymentAuthTokenRepository, "paymentAuthTokenRepository");
        Intrinsics.m151744j(errorReporter, "errorReporter");
        return (InterfaceC27576l1) Preconditions.m143820e(new C27579m1(processPaymentAuthRepository, currentUserRepository, paymentAuthTokenRepository, errorReporter));
    }
}
