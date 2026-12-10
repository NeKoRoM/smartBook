package ru.yoomoney.sdk.kassa.payments.p469di;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.config.InterfaceC27026e;
import ru.yoomoney.sdk.kassa.payments.logout.InterfaceC27285c;
import ru.yoomoney.sdk.kassa.payments.metrics.C27305c1;
import ru.yoomoney.sdk.kassa.payments.metrics.C27346t0;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.model.InterfaceC27407q;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27622b;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27653i2;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27669m2;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.unbind.InterfaceC27702a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.g */
/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
public final class C27190g implements C27182b.a {

    /* JADX INFO: renamed from: a */
    public final C27191h f192448a;

    public C27190g(C27191h c27191h) {
        this.f192448a = c27191h;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.p469di.C27182b.a
    /* JADX INFO: renamed from: a */
    public final C27182b mo166987a(C27182b.b bVar) {
        C27191h c27191h = this.f192448a;
        return new C27182b(bVar, (Context) c27191h.f192449a.get(), (InterfaceC27653i2) c27191h.f192450b.get(), (PaymentParameters) c27191h.f192451c.get(), (InterfaceC27313f0) c27191h.f192452d.get(), (C27305c1) c27191h.f192453e.get(), (C27346t0) c27191h.f192454f.get(), (InterfaceC27285c) c27191h.f192455g.get(), (InterfaceC27407q) c27191h.f192456h.get(), (InterfaceC27702a) c27191h.f192457i.get(), (InterfaceC27669m2) c27191h.f192458j.get(), (InterfaceC27622b) c27191h.f192459k.get(), (InterfaceC27026e) c27191h.f192460l.get());
    }
}
