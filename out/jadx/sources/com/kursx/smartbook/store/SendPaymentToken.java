package com.kursx.smartbook.store;

import com.kursx.smartbook.server.response.PaymentResponse;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function4;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u000020\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/store/SendPaymentToken;", "Lkotlin/Function4;", "", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/PaymentMethodType;", "Lkotlin/coroutines/Continuation;", "Lkotlin/Result;", "Lcom/kursx/smartbook/server/response/PaymentResponse;", "", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface SendPaymentToken extends Function4<String, String, PaymentMethodType, Continuation<? super Result<? extends PaymentResponse>>, Object>, SuspendFunction {
}
