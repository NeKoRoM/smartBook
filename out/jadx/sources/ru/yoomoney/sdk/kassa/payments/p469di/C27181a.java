package ru.yoomoney.sdk.kassa.payments.p469di;

import android.content.Context;
import com.json.mediationsdk.metadata.C13781a;
import dagger.internal.Preconditions;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.TestParameters;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.UiParameters;
import ru.yoomoney.sdk.kassa.payments.config.C27024c;
import ru.yoomoney.sdk.kassa.payments.contract.p468di.C27105c;
import ru.yoomoney.sdk.kassa.payments.extensions.C27261b;
import ru.yoomoney.sdk.kassa.payments.p469di.component.C27184a;
import ru.yoomoney.sdk.kassa.payments.p469di.component.C27185b;
import ru.yoomoney.sdk.kassa.payments.p469di.component.C27186c;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27192a;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27193a0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27205e0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27206e1;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27211g0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27216i;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27217i0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27221j1;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27222k;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27227l1;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27229m0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27230m1;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27231n;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27236p;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27240r;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27243s0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27247u0;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27250w;
import ru.yoomoney.sdk.kassa.payments.p469di.module.C27255y0;
import ru.yoomoney.sdk.kassa.payments.p472ui.color.InMemoryColorSchemeRepository;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.BankCardView;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di.C27544f;
import ru.yoomoney.sdk.kassa.payments.tokenize.p471di.C27739e;
import ru.yoomoney.sdk.kassa.payments.unbind.p473di.C27794c;
import ru.yoomoney.sdk.kassa.payments.userAuth.p474di.C27829d;
import ru.yoomoney.sdk.kassa.payments.utils.C27870e;
import ru.yoomoney.sdk.kassa.payments.utils.C27874i;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.a */
/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class C27181a {

    /* JADX INFO: renamed from: a */
    public static C27186c f192357a;

    /* JADX INFO: renamed from: b */
    public static C27184a f192358b;

    /* JADX INFO: renamed from: c */
    public static C27185b f192359c;

    /* JADX INFO: renamed from: a */
    public static void m166985a(BankCardView bankCardView) {
        Intrinsics.m151744j(bankCardView, "bankCardView");
        C27184a c27184a = f192358b;
        if (c27184a == null) {
            Intrinsics.m151734B("checkoutComponent");
            c27184a = null;
        }
        c27184a.getClass();
    }

    /* JADX INFO: renamed from: b */
    public static void m166986b(boolean z2, Context context, String str, TestParameters testParameters, UiParameters uiParameters, PaymentParameters paymentParameters, int i3) {
        C27211g0 c27211g0;
        C27250w c27250w;
        PaymentParameters paymentParametersCopy;
        String customReturnUrl;
        String str2 = (i3 & 4) != 0 ? null : str;
        TestParameters testParameters2 = (i3 & 8) != 0 ? new TestParameters(false, false, null, null, null, 31, null) : testParameters;
        UiParameters uiParameters2 = (i3 & 16) != 0 ? new UiParameters(false, null, 3, null) : uiParameters;
        PaymentParameters paymentParameters2 = (i3 & 32) != 0 ? null : paymentParameters;
        C27250w okHttpModule = (i3 & 64) != 0 ? new C27250w() : null;
        C27211g0 paymentOptionsListModule = (i3 & 128) != 0 ? new C27211g0() : null;
        C27221j1 tokensStorageModule = (i3 & 256) != 0 ? new C27221j1(false) : null;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(testParameters2, "testParameters");
        Intrinsics.m151744j(uiParameters2, "uiParameters");
        Intrinsics.m151744j(okHttpModule, "okHttpModule");
        Intrinsics.m151744j(paymentOptionsListModule, "paymentOptionsListModule");
        Intrinsics.m151744j(tokensStorageModule, "tokensStorageModule");
        if (paymentParameters2 != null && paymentParameters2.getPaymentMethodTypes().isEmpty() && (str2 == null || str2.length() == 0)) {
            PaymentParameters paymentParameters3 = paymentParameters2;
            c27211g0 = paymentOptionsListModule;
            c27250w = okHttpModule;
            paymentParametersCopy = paymentParameters3.copy((8127 & 1) != 0 ? paymentParameters3.amount : null, (8127 & 2) != 0 ? paymentParameters3.title : null, (8127 & 4) != 0 ? paymentParameters3.subtitle : null, (8127 & 8) != 0 ? paymentParameters3.clientApplicationKey : null, (8127 & 16) != 0 ? paymentParameters3.shopId : null, (8127 & 32) != 0 ? paymentParameters3.savePaymentMethod : null, (8127 & 64) != 0 ? paymentParameters3.paymentMethodTypes : C27874i.m167200a(), (8127 & 128) != 0 ? paymentParameters3.gatewayId : null, (8127 & 256) != 0 ? paymentParameters3.customReturnUrl : null, (8127 & 512) != 0 ? paymentParameters3.userPhoneNumber : null, (8127 & 1024) != 0 ? paymentParameters3.googlePayParameters : null, (8127 & C13781a.f101803n) != 0 ? paymentParameters3.authCenterClientId : null, (8127 & 4096) != 0 ? paymentParameters3.customerId : null);
        } else {
            c27211g0 = paymentOptionsListModule;
            c27250w = okHttpModule;
            paymentParametersCopy = (paymentParameters2 == null || !(str2 == null || str2.length() == 0)) ? null : paymentParameters2;
        }
        if (paymentParametersCopy != null && (customReturnUrl = paymentParametersCopy.getCustomReturnUrl()) != null) {
            C27870e.m167197a(customReturnUrl);
        }
        InMemoryColorSchemeRepository.INSTANCE.setColorScheme(uiParameters2.getColorScheme());
        C27261b.m166996a(context);
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "context.applicationContext");
        Context context2 = (Context) Preconditions.m143817b(applicationContext);
        C27250w c27250w2 = (C27250w) Preconditions.m143817b(c27250w);
        C27221j1 c27221j1 = (C27221j1) Preconditions.m143817b(tokensStorageModule);
        TestParameters testParameters3 = (TestParameters) Preconditions.m143817b(testParameters2);
        if (str2 == null) {
            String clientApplicationKey = paymentParameters2 != null ? paymentParameters2.getClientApplicationKey() : null;
            str2 = clientApplicationKey == null ? "" : clientApplicationKey;
        }
        String str3 = (String) Preconditions.m143817b(str2);
        Preconditions.m143816a(context2, Context.class);
        Preconditions.m143816a(testParameters3, TestParameters.class);
        Preconditions.m143816a(str3, String.class);
        C27250w c27250w3 = c27250w2 == null ? new C27250w() : c27250w2;
        if (c27221j1 == null) {
            c27221j1 = new C27221j1();
        }
        C27186c c27186c = new C27186c(new C27227l1(), new C27255y0(), new C27240r(), new C27229m0(), c27250w3, new C27236p(), new C27192a(), new C27024c(), new C27206e1(), c27221j1, new C27230m1(), new C27216i(), context2, testParameters3, str3);
        f192357a = c27186c;
        if (z2) {
            f192359c = new C27185b(c27186c, new C27247u0(), new C27243s0(), new C27193a0());
            return;
        }
        Intrinsics.m151741g(paymentParameters2);
        PaymentParameters paymentParameters4 = (PaymentParameters) Preconditions.m143817b(paymentParameters2);
        C27211g0 c27211g1 = (C27211g0) Preconditions.m143817b(c27211g0);
        UiParameters uiParameters3 = (UiParameters) Preconditions.m143817b(uiParameters2);
        Preconditions.m143816a(paymentParameters4, PaymentParameters.class);
        Preconditions.m143816a(uiParameters3, UiParameters.class);
        if (c27211g1 == null) {
            c27211g1 = new C27211g0();
        }
        f192358b = new C27184a(c27186c, new C27739e(), new C27231n(), new C27105c(), new C27205e0(), new C27217i0(), c27211g1, new C27829d(), new C27544f(), new C27794c(), new C27222k(), paymentParameters4, uiParameters3);
    }
}
