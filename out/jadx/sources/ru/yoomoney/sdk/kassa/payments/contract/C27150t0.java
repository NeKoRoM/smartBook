package ru.yoomoney.sdk.kassa.payments.contract;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.config.InterfaceC27026e;
import ru.yoomoney.sdk.kassa.payments.logout.InterfaceC27285c;
import ru.yoomoney.sdk.kassa.payments.metrics.C27305c1;
import ru.yoomoney.sdk.kassa.payments.metrics.C27346t0;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.model.InterfaceC27407q;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27669m2;
import ru.yoomoney.sdk.kassa.payments.secure.C27728i;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.t0 */
/* JADX INFO: loaded from: classes12.dex */
@DaggerGenerated
public final class C27150t0 implements C27140o0.a {

    /* JADX INFO: renamed from: a */
    public final C27152u0 f192219a;

    public C27150t0(C27152u0 c27152u0) {
        this.f192219a = c27152u0;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.contract.C27140o0.a
    /* JADX INFO: renamed from: a */
    public final C27140o0 mo166976a(String str, int i3) {
        C27152u0 c27152u0 = this.f192219a;
        return new C27140o0((Context) c27152u0.f192223a.get(), (InterfaceC27158x0) c27152u0.f192224b.get(), (PaymentParameters) c27152u0.f192225c.get(), (InterfaceC27285c) c27152u0.f192226d.get(), (InterfaceC27313f0) c27152u0.f192227e.get(), (C27305c1) c27152u0.f192228f.get(), (InterfaceC27407q) c27152u0.f192229g.get(), (InterfaceC27429c) c27152u0.f192230h.get(), (C27728i) c27152u0.f192231i.get(), (C27346t0) c27152u0.f192232j.get(), (InterfaceC27669m2) c27152u0.f192233k.get(), (InterfaceC27026e) c27152u0.f192234l.get(), i3, str);
    }
}
