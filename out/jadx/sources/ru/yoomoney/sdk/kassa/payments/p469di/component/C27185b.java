package ru.yoomoney.sdk.kassa.payments.p469di.component;

import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import javax.inject.Provider;
import ru.yoomoney.sdk.kassa.payments.confirmation.C27039e;
import ru.yoomoney.sdk.kassa.payments.confirmation.C27040f;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.C27042a0;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.C27044b0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27193a0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27196b0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27199c0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27202d0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27243s0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27245t0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27247u0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27249v0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27251w0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27253x0;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.C27473k1;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.C27476l1;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.component.b */
/* JADX INFO: loaded from: classes9.dex */
public final class C27185b {

    /* JADX INFO: renamed from: a */
    public final C27186c f192403a;

    /* JADX INFO: renamed from: b */
    public Provider f192404b;

    /* JADX INFO: renamed from: c */
    public Factory f192405c;

    /* JADX INFO: renamed from: d */
    public Factory f192406d;

    /* JADX INFO: renamed from: e */
    public Provider f192407e;

    /* JADX INFO: renamed from: f */
    public Factory f192408f;

    public C27185b(C27186c c27186c, C27247u0 c27247u0, C27243s0 c27243s0, C27193a0 c27193a0) {
        this.f192403a = c27186c;
        m166990a(c27247u0, c27243s0, c27193a0);
    }

    /* JADX INFO: renamed from: a */
    public final void m166990a(C27247u0 c27247u0, C27243s0 c27243s0, C27193a0 c27193a0) {
        C27186c c27186c = this.f192403a;
        Provider providerM143798d = DoubleCheck.m143798d(new C27245t0(c27243s0, c27186c.f192442z, c27186c.f192410B, c27186c.f192440x));
        C27186c c27186c2 = this.f192403a;
        this.f192404b = DoubleCheck.m143798d(new C27202d0(c27193a0, c27186c2.f192411C, providerM143798d, c27186c2.f192441y));
        this.f192405c = InstanceFactory.m143800a(new C27039e(new C27040f(DoubleCheck.m143798d(new C27199c0(c27193a0, DoubleCheck.m143798d(new C27196b0(c27193a0, this.f192403a.f192411C)))))));
        this.f192406d = InstanceFactory.m143800a(new C27042a0(new C27044b0(this.f192404b)));
        C27186c c27186c3 = this.f192403a;
        Provider providerM143798d2 = DoubleCheck.m143798d(new C27249v0(c27247u0, this.f192403a.f192420d, DoubleCheck.m143798d(new C27251w0(c27247u0, DoubleCheck.m143798d(new C27253x0(c27247u0, c27186c3.f192442z, c27186c3.f192410B, c27186c3.f192440x)), this.f192403a.f192411C))));
        this.f192407e = providerM143798d2;
        this.f192408f = InstanceFactory.m143800a(new C27473k1(new C27476l1(this.f192403a.f192429m, providerM143798d2)));
    }
}
