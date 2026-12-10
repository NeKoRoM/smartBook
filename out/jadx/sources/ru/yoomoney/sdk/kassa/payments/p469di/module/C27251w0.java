package ru.yoomoney.sdk.kassa.payments.p469di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27004c;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27009e;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.C27458f1;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.InterfaceC27455e1;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.w0 */
/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27251w0 implements Factory<InterfaceC27455e1> {

    /* JADX INFO: renamed from: a */
    public final C27247u0 f192575a;

    /* JADX INFO: renamed from: b */
    public final Provider f192576b;

    /* JADX INFO: renamed from: c */
    public final Provider f192577c;

    public C27251w0(C27247u0 c27247u0, Provider provider, Provider provider2) {
        this.f192575a = c27247u0;
        this.f192576b = provider;
        this.f192577c = provider2;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27247u0 c27247u0 = this.f192575a;
        InterfaceC27009e sbpApi = (InterfaceC27009e) this.f192576b.get();
        InterfaceC27004c paymentsApi = (InterfaceC27004c) this.f192577c.get();
        c27247u0.getClass();
        Intrinsics.m151744j(sbpApi, "sbpApi");
        Intrinsics.m151744j(paymentsApi, "paymentsApi");
        return (InterfaceC27455e1) Preconditions.m143820e(new C27458f1(sbpApi, paymentsApi));
    }
}
