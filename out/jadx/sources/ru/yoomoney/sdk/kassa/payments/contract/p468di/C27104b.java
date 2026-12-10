package ru.yoomoney.sdk.kassa.payments.contract.p468di;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.auth.YooMoneyAuth;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.di.b */
/* JADX INFO: loaded from: classes14.dex */
public final class C27104b extends Lambda implements Function1<String, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ PaymentParameters f192072g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Context f192073h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27104b(Context context, PaymentParameters paymentParameters) {
        super(1);
        this.f192072g = paymentParameters;
        this.f192073h = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        String str = (String) obj;
        if (str != null && this.f192072g.getPaymentMethodTypes().contains(PaymentMethodType.YOO_MONEY)) {
            YooMoneyAuth yooMoneyAuth = YooMoneyAuth.INSTANCE;
            Context applicationContext = this.f192073h.getApplicationContext();
            Intrinsics.m151743i(applicationContext, "context.applicationContext");
            YooMoneyAuth.logout$default(yooMoneyAuth, applicationContext, str, null, false, 12, null);
        }
        return Unit.f175455a;
    }
}
