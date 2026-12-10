package ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.C27588p1;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27564h1;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27582n1;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.di.m */
/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27551m implements Factory<InterfaceC27582n1> {

    /* JADX INFO: renamed from: a */
    public final C27544f f193270a;

    /* JADX INFO: renamed from: b */
    public final Provider f193271b;

    public C27551m(C27544f c27544f, Provider provider) {
        this.f193270a = c27544f;
        this.f193271b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27544f c27544f = this.f193270a;
        InterfaceC27564h1 paymentAuthTypeRepository = (InterfaceC27564h1) this.f193271b.get();
        c27544f.getClass();
        Intrinsics.m151744j(paymentAuthTypeRepository, "paymentAuthTypeRepository");
        return (InterfaceC27582n1) Preconditions.m143820e(new C27588p1(paymentAuthTypeRepository));
    }
}
