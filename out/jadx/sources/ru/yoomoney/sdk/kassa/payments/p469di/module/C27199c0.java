package ru.yoomoney.sdk.kassa.payments.p469di.module;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.confirmation.sbp.C27088s;
import ru.yoomoney.sdk.kassa.payments.confirmation.sbp.C27090u;
import ru.yoomoney.sdk.kassa.payments.confirmation.sbp.InterfaceC27089t;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.c0 */
/* JADX INFO: loaded from: classes12.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27199c0 implements Factory<InterfaceC27089t> {

    /* JADX INFO: renamed from: a */
    public final C27193a0 f192468a;

    /* JADX INFO: renamed from: b */
    public final Provider f192469b;

    public C27199c0(C27193a0 c27193a0, Provider provider) {
        this.f192468a = c27193a0;
        this.f192469b = provider;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27193a0 c27193a0 = this.f192468a;
        C27088s sbpConfirmationInfoGateway = (C27088s) this.f192469b.get();
        c27193a0.getClass();
        Intrinsics.m151744j(sbpConfirmationInfoGateway, "sbpConfirmationInfoGateway");
        return (InterfaceC27089t) Preconditions.m143820e(new C27090u(sbpConfirmationInfoGateway));
    }
}
