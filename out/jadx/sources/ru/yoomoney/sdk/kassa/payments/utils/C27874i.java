package ru.yoomoney.sdk.kassa.payments.utils;

import java.util.Arrays;
import java.util.Set;
import kotlin.collections.SetsKt;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.utils.i */
/* JADX INFO: loaded from: classes4.dex */
public final class C27874i {
    /* JADX INFO: renamed from: a */
    public static final Set m167200a() {
        PaymentMethodType[] paymentMethodTypeArrValues = PaymentMethodType.values();
        return SetsKt.m151246i(Arrays.copyOf(paymentMethodTypeArrValues, paymentMethodTypeArrValues.length));
    }
}
