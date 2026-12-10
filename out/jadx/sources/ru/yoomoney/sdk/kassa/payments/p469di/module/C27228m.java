package ru.yoomoney.sdk.kassa.payments.p469di.module;

import android.content.Context;
import android.util.Log;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.config.InterfaceC27026e;
import ru.yoomoney.sdk.kassa.payments.extensions.C27266g;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27418v0;
import ru.yoomoney.sdk.kassa.payments.model.BankCardPaymentOption;
import ru.yoomoney.sdk.kassa.payments.model.C27379g0;
import ru.yoomoney.sdk.kassa.payments.model.C27403o;
import ru.yoomoney.sdk.kassa.payments.model.C27413t;
import ru.yoomoney.sdk.kassa.payments.model.Config;
import ru.yoomoney.sdk.kassa.payments.model.InterfaceC27407q;
import ru.yoomoney.sdk.kassa.payments.model.PaymentIdCscConfirmation;
import ru.yoomoney.sdk.kassa.payments.model.SBP;
import ru.yoomoney.sdk.kassa.payments.model.SberBank;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.m */
/* JADX INFO: loaded from: classes4.dex */
public final class C27228m implements InterfaceC27407q {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ PaymentParameters f192534b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC27026e f192535c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Context f192536d;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ TestParameters f192537f;

    public C27228m(Context context, PaymentParameters paymentParameters, TestParameters testParameters, InterfaceC27026e interfaceC27026e) {
        this.f192534b = paymentParameters;
        this.f192535c = interfaceC27026e;
        this.f192536d = context;
        this.f192537f = testParameters;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC27367a0 paymentOption = (AbstractC27367a0) obj;
        Intrinsics.m151744j(paymentOption, "paymentOption");
        String shopId = this.f192534b.getShopId();
        Config config = this.f192535c.mo166926a();
        String returnUrl = this.f192534b.getCustomReturnUrl();
        if (returnUrl == null) {
            returnUrl = "https://checkoutsdk.success";
        }
        String appScheme = this.f192536d.getResources().getString(R.string.f191466C);
        boolean isDevHost = this.f192537f.getHostParameters().getIsDevHost();
        Context context = this.f192536d;
        Intrinsics.m151743i(appScheme, "getString(R.string.ym_app_scheme)");
        String str = C27266g.f192604a;
        Intrinsics.m151744j(paymentOption, "<this>");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(shopId, "shopId");
        Intrinsics.m151744j(returnUrl, "returnUrl");
        Intrinsics.m151744j(appScheme, "appScheme");
        Intrinsics.m151744j(config, "config");
        if (paymentOption instanceof AbstractC27418v0 ? true : paymentOption instanceof BankCardPaymentOption ? true : paymentOption instanceof PaymentIdCscConfirmation) {
            return new C27379g0(returnUrl);
        }
        if (!(paymentOption instanceof SberBank)) {
            if (!(paymentOption instanceof SBP)) {
                throw new NoWhenBranchMatchedException();
            }
            if (appScheme.length() == 0) {
                Log.d(C27266g.f192604a, "Note that you didn't specify a parameter ym_app_scheme\nThere will be no return to your application");
            }
            return new C27413t(appScheme.concat("://sbp-invoicing"));
        }
        if (!((SberBank) paymentOption).canPayWithSberPay(context, C27266g.m167004c(context, shopId, isDevHost, config.getSberPayParticipants()))) {
            return C27403o.f192791b;
        }
        Intrinsics.m151744j(appScheme, "appScheme");
        return new C27413t(appScheme + "://invoicing/sberpay");
    }
}
