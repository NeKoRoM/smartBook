package ru.yoomoney.sdk.kassa.payments.p469di.component;

import androidx.p504lifecycle.ViewModelKeyedFactory;
import androidx.p504lifecycle.ViewModelProvider;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.InstanceFactory;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import java.util.Map;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.UiParameters;
import ru.yoomoney.sdk.kassa.payments.contract.C27150t0;
import ru.yoomoney.sdk.kassa.payments.contract.C27152u0;
import ru.yoomoney.sdk.kassa.payments.contract.p468di.C27105c;
import ru.yoomoney.sdk.kassa.payments.contract.p468di.C27106d;
import ru.yoomoney.sdk.kassa.payments.contract.p468di.C27107e;
import ru.yoomoney.sdk.kassa.payments.contract.p468di.C27108f;
import ru.yoomoney.sdk.kassa.payments.contract.p468di.C27109g;
import ru.yoomoney.sdk.kassa.payments.p469di.C27190g;
import ru.yoomoney.sdk.kassa.payments.p469di.C27191h;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27205e0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27208f0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27211g0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27214h0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27217i0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27220j0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27222k;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27223k0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27225l;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27226l0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27227l1;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27231n;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27234o;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di.C27544f;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di.C27545g;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di.C27546h;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di.C27547i;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di.C27548j;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di.C27549k;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di.C27550l;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di.C27551m;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di.C27552n;
import ru.yoomoney.sdk.kassa.payments.tokenize.p471di.C27739e;
import ru.yoomoney.sdk.kassa.payments.tokenize.p471di.C27740f;
import ru.yoomoney.sdk.kassa.payments.tokenize.p471di.C27741g;
import ru.yoomoney.sdk.kassa.payments.unbind.p473di.C27794c;
import ru.yoomoney.sdk.kassa.payments.unbind.p473di.C27795d;
import ru.yoomoney.sdk.kassa.payments.unbind.p473di.C27796e;
import ru.yoomoney.sdk.kassa.payments.unbind.p473di.C27797f;
import ru.yoomoney.sdk.kassa.payments.userAuth.p474di.C27829d;
import ru.yoomoney.sdk.kassa.payments.userAuth.p474di.C27830e;
import ru.yoomoney.sdk.kassa.payments.userAuth.p474di.C27831f;
import ru.yoomoney.sdk.kassa.payments.userAuth.p474di.C27832g;
import ru.yoomoney.sdk.kassa.payments.userAuth.p474di.C27833h;
import ru.yoomoney.sdk.kassa.payments.userAuth.p474di.C27834i;
import ru.yoomoney.sdk.kassa.payments.userAuth.p474di.C27835j;
import ru.yoomoney.sdk.kassa.payments.userAuth.p474di.C27836k;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.component.a */
/* JADX INFO: loaded from: classes10.dex */
public final class C27184a {

    /* JADX INFO: renamed from: a */
    public final UiParameters f192379a;

    /* JADX INFO: renamed from: b */
    public final C27217i0 f192380b;

    /* JADX INFO: renamed from: c */
    public final PaymentParameters f192381c;

    /* JADX INFO: renamed from: d */
    public final C27186c f192382d;

    /* JADX INFO: renamed from: e */
    public Provider f192383e;

    /* JADX INFO: renamed from: f */
    public Provider f192384f;

    /* JADX INFO: renamed from: g */
    public Factory f192385g;

    /* JADX INFO: renamed from: h */
    public Provider f192386h;

    /* JADX INFO: renamed from: i */
    public C27223k0 f192387i;

    /* JADX INFO: renamed from: j */
    public Provider f192388j;

    /* JADX INFO: renamed from: k */
    public Provider f192389k;

    /* JADX INFO: renamed from: l */
    public Provider f192390l;

    /* JADX INFO: renamed from: m */
    public Provider f192391m;

    /* JADX INFO: renamed from: n */
    public Provider f192392n;

    /* JADX INFO: renamed from: o */
    public Factory f192393o;

    /* JADX INFO: renamed from: p */
    public Factory f192394p;

    /* JADX INFO: renamed from: q */
    public Provider f192395q;

    /* JADX INFO: renamed from: r */
    public Provider f192396r;

    /* JADX INFO: renamed from: s */
    public C27741g f192397s;

    /* JADX INFO: renamed from: t */
    public C27836k f192398t;

    /* JADX INFO: renamed from: u */
    public Provider f192399u;

    /* JADX INFO: renamed from: v */
    public Provider f192400v;

    /* JADX INFO: renamed from: w */
    public C27552n f192401w;

    /* JADX INFO: renamed from: x */
    public C27797f f192402x;

    public C27184a(C27186c c27186c, C27739e c27739e, C27231n c27231n, C27105c c27105c, C27205e0 c27205e0, C27217i0 c27217i0, C27211g0 c27211g0, C27829d c27829d, C27544f c27544f, C27794c c27794c, C27222k c27222k, PaymentParameters paymentParameters, UiParameters uiParameters) {
        this.f192382d = c27186c;
        this.f192379a = uiParameters;
        this.f192380b = c27217i0;
        this.f192381c = paymentParameters;
        m166989b(c27739e, c27231n, c27105c, c27205e0, c27217i0, c27211g0, c27829d, c27544f, c27794c, c27222k, paymentParameters, uiParameters);
    }

    /* JADX INFO: renamed from: a */
    public final ViewModelProvider.Factory m166988a() {
        C27227l1 c27227l1 = this.f192382d.f192419c;
        Map creators = MapBuilder.m143806b(4).m143808c("TOKENIZE", this.f192397s).m143808c("MoneyAuth", this.f192398t).m143808c("PAYMENT_AUTH", this.f192401w).m143808c("UNBIND_CARD", this.f192402x).m143807a();
        c27227l1.getClass();
        Intrinsics.m151744j(creators, "creators");
        return (ViewModelProvider.Factory) Preconditions.m143820e(new ViewModelKeyedFactory(creators));
    }

    /* JADX INFO: renamed from: b */
    public final void m166989b(C27739e c27739e, C27231n c27231n, C27105c c27105c, C27205e0 c27205e0, C27217i0 c27217i0, C27211g0 c27211g0, C27829d c27829d, C27544f c27544f, C27794c c27794c, C27222k c27222k, PaymentParameters paymentParameters, UiParameters uiParameters) {
        C27186c c27186c = this.f192382d;
        Provider providerM143798d = DoubleCheck.m143798d(new C27831f(c27829d, c27186c.f192423g, c27186c.f192436t));
        this.f192383e = providerM143798d;
        this.f192384f = DoubleCheck.m143798d(new C27835j(c27829d, this.f192382d.f192437u, providerM143798d));
        Factory factoryM143800a = InstanceFactory.m143800a(paymentParameters);
        this.f192385g = factoryM143800a;
        C27186c c27186c2 = this.f192382d;
        this.f192386h = DoubleCheck.m143798d(new C27214h0(c27211g0, c27186c2.f192420d, factoryM143800a, c27186c2.f192423g, c27186c2.f192432p, c27186c2.f192441y, c27186c2.f192411C));
        C27186c c27186c3 = this.f192382d;
        Provider providerM143798d2 = DoubleCheck.m143798d(new C27208f0(c27205e0, c27186c3.f192411C, c27186c3.f192423g));
        Factory factory = this.f192385g;
        Provider provider = this.f192386h;
        C27186c c27186c4 = this.f192382d;
        this.f192387i = new C27223k0(c27217i0, factory, provider, c27186c4.f192412D, providerM143798d2, c27186c4.f192437u, c27186c4.f192426j, c27186c4.f192413E);
        this.f192388j = DoubleCheck.m143798d(new C27833h(c27829d));
        C27186c c27186c5 = this.f192382d;
        Provider providerM143798d3 = DoubleCheck.m143798d(new C27546h(c27544f, c27186c5.f192423g, c27186c5.f192436t));
        this.f192389k = providerM143798d3;
        C27186c c27186c6 = this.f192382d;
        this.f192390l = DoubleCheck.m143798d(new C27106d(c27105c, DoubleCheck.m143798d(new C27107e(c27105c, c27186c6.f192420d, c27186c6.f192437u, c27186c6.f192436t, providerM143798d3, c27186c6.f192414F, this.f192385g, c27186c6.f192431o, c27186c6.f192434r, c27186c6.f192433q, c27186c6.f192435s, c27186c6.f192426j))));
        C27186c c27186c7 = this.f192382d;
        this.f192391m = DoubleCheck.m143798d(new C27234o(c27231n, c27186c7.f192420d, this.f192385g, c27186c7.f192441y, c27186c7.f192423g));
        C27186c c27186c8 = this.f192382d;
        Provider providerM143798d4 = DoubleCheck.m143798d(new C27795d(c27794c, c27186c8.f192423g, c27186c8.f192411C));
        this.f192392n = providerM143798d4;
        C27186c c27186c9 = this.f192382d;
        C27226l0 c27226l0 = new C27226l0(c27217i0, providerM143798d4, c27186c9.f192426j);
        Provider provider2 = c27186c9.f192441y;
        this.f192393o = InstanceFactory.m143800a(new C27190g(new C27191h(c27186c9.f192420d, this.f192387i, this.f192385g, c27186c9.f192429m, this.f192384f, this.f192388j, this.f192390l, this.f192391m, c27226l0, c27186c9.f192413E, new C27220j0(c27217i0, provider2), provider2)));
        C27186c c27186c10 = this.f192382d;
        Provider providerM143798d5 = DoubleCheck.m143798d(new C27830e(c27829d, c27186c10.f192420d, c27186c10.f192442z));
        C27186c c27186c11 = this.f192382d;
        Provider providerM143798d6 = DoubleCheck.m143798d(new C27109g(c27105c, c27186c11.f192426j, this.f192383e, providerM143798d5, c27186c11.f192436t));
        C27186c c27186c12 = this.f192382d;
        this.f192394p = InstanceFactory.m143800a(new C27150t0(new C27152u0(c27186c12.f192420d, providerM143798d6, this.f192385g, this.f192390l, c27186c12.f192429m, this.f192384f, this.f192391m, c27186c12.f192426j, c27186c12.f192436t, this.f192388j, c27186c12.f192413E, c27186c12.f192441y)));
        C27186c c27186c13 = this.f192382d;
        this.f192395q = DoubleCheck.m143798d(new C27740f(c27739e, this.f192382d.f192426j, DoubleCheck.m143798d(new C27108f(c27105c, c27186c13.f192423g, this.f192385g, c27186c13.f192415G, c27186c13.f192411C, this.f192389k, c27186c13.f192414F)), this.f192383e, this.f192389k));
        this.f192396r = DoubleCheck.m143798d(new C27225l(c27222k, this.f192382d.f192429m, this.f192384f, this.f192388j));
        Factory factoryM143800a2 = InstanceFactory.m143800a(uiParameters);
        Provider provider3 = this.f192395q;
        C27186c c27186c14 = this.f192382d;
        Provider provider4 = c27186c14.f192429m;
        Provider provider5 = this.f192396r;
        Factory factory2 = this.f192385g;
        this.f192397s = new C27741g(c27739e, provider3, provider4, provider5, factory2, factoryM143800a2, c27186c14.f192436t, this.f192384f, this.f192388j);
        Provider providerM143798d7 = DoubleCheck.m143798d(new C27832g(c27829d, DoubleCheck.m143798d(new C27834i(c27829d, c27186c14.f192420d, factory2, c27186c14.f192442z))));
        C27186c c27186c15 = this.f192382d;
        this.f192398t = new C27836k(c27829d, c27186c15.f192429m, this.f192385g, c27186c15.f192414F, c27186c15.f192437u, c27186c15.f192436t, this.f192387i, providerM143798d7, c27186c15.f192426j);
        Provider providerM143798d8 = DoubleCheck.m143798d(new C27548j(c27544f, c27186c15.f192442z, c27186c15.f192416H, c27186c15.f192440x));
        C27186c c27186c16 = this.f192382d;
        Provider providerM143798d9 = DoubleCheck.m143798d(new C27545g(c27544f, c27186c16.f192415G, c27186c16.f192414F, providerM143798d8));
        this.f192399u = providerM143798d9;
        this.f192400v = DoubleCheck.m143798d(new C27551m(c27544f, DoubleCheck.m143798d(new C27547i(c27544f, this.f192382d.f192423g, providerM143798d9))));
        Provider providerM143798d10 = DoubleCheck.m143798d(new C27549k(c27544f, this.f192382d.f192423g, this.f192399u));
        C27186c c27186c17 = this.f192382d;
        Provider providerM143798d11 = DoubleCheck.m143798d(new C27550l(c27544f, providerM143798d10, c27186c17.f192437u, this.f192389k, c27186c17.f192432p));
        Provider provider6 = this.f192400v;
        C27186c c27186c18 = this.f192382d;
        this.f192401w = new C27552n(c27544f, provider6, providerM143798d11, c27186c18.f192429m);
        this.f192402x = new C27797f(c27794c, this.f192382d.f192429m, DoubleCheck.m143798d(new C27796e(c27794c, this.f192392n, c27186c18.f192426j)));
    }
}
