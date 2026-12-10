package ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di;

import androidx.p504lifecycle.ViewModel;
import com.json.mediationsdk.logger.IronSourceError;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27576l1;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.InterfaceC27582n1;
import ru.yoomoney.sdk.march.CodeKt;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.di.n */
/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C27552n implements Factory<ViewModel> {

    /* JADX INFO: renamed from: a */
    public final C27544f f193272a;

    /* JADX INFO: renamed from: b */
    public final Provider f193273b;

    /* JADX INFO: renamed from: c */
    public final Provider f193274c;

    /* JADX INFO: renamed from: d */
    public final Provider f193275d;

    public C27552n(C27544f c27544f, Provider provider, Provider provider2, Provider provider3) {
        this.f193272a = c27544f;
        this.f193273b = provider;
        this.f193274c = provider2;
        this.f193275d = provider3;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        C27544f c27544f = this.f193272a;
        InterfaceC27582n1 requestPaymentAuthUseCase = (InterfaceC27582n1) this.f193273b.get();
        InterfaceC27576l1 processPaymentAuthUseCase = (InterfaceC27576l1) this.f193274c.get();
        InterfaceC27313f0 reporter = (InterfaceC27313f0) this.f193275d.get();
        c27544f.getClass();
        Intrinsics.m151744j(requestPaymentAuthUseCase, "requestPaymentAuthUseCase");
        Intrinsics.m151744j(processPaymentAuthUseCase, "processPaymentAuthUseCase");
        Intrinsics.m151744j(reporter, "reporter");
        return (ViewModel) Preconditions.m143820e(CodeKt.m167209e("PaymentAuth", C27542d.f193244g, new C27543e(reporter, processPaymentAuthUseCase, requestPaymentAuthUseCase), null, null, null, null, null, null, null, null, IronSourceError.ERROR_INIT_ALREADY_FINISHED, null));
    }
}
