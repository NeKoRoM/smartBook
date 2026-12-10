package ru.yoomoney.sdk.kassa.payments.unbind.p473di;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.api.InterfaceC27004c;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.payment.unbindCard.InterfaceC27526a;
import ru.yoomoney.sdk.kassa.payments.paymentMethodInfo.C27615c;
import ru.yoomoney.sdk.kassa.payments.unbind.C27788a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.di.d */
/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27795d implements Factory<InterfaceC27526a> {

    /* JADX INFO: renamed from: a */
    public final C27794c f193942a;

    /* JADX INFO: renamed from: b */
    public final Provider f193943b;

    /* JADX INFO: renamed from: c */
    public final Provider f193944c;

    public C27795d(C27794c c27794c, Factory factory, Provider provider) {
        this.f193942a = c27794c;
        this.f193943b = factory;
        this.f193944c = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27794c c27794c = this.f193942a;
        TestParameters testParameters = (TestParameters) this.f193943b.get();
        InterfaceC27004c paymentsApi = (InterfaceC27004c) this.f193944c.get();
        c27794c.getClass();
        Intrinsics.m151744j(testParameters, "testParameters");
        Intrinsics.m151744j(paymentsApi, "paymentsApi");
        return (InterfaceC27526a) Preconditions.m143820e(testParameters.getMockConfiguration() != null ? new C27788a() : new C27615c(paymentsApi));
    }
}
