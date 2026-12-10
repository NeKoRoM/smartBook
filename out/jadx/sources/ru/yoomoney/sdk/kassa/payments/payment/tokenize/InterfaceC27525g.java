package ru.yoomoney.sdk.kassa.payments.payment.tokenize;

import kotlin.coroutines.Continuation;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27369b0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27384j;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.tokenize.g */
/* JADX INFO: loaded from: classes8.dex */
public interface InterfaceC27525g {
    /* JADX INFO: renamed from: a */
    Object mo167074a(AbstractC27367a0 abstractC27367a0, C27421y c27421y, Amount amount, boolean z2, String str, AbstractC27384j abstractC27384j, Continuation continuation);

    /* JADX INFO: renamed from: b */
    Object mo167075b(Amount amount, AbstractC27367a0 abstractC27367a0, boolean z2, AbstractC27384j abstractC27384j, String str, String str2, Continuation continuation);

    /* JADX INFO: renamed from: c */
    Object mo167076c(Amount amount, AbstractC27367a0 abstractC27367a0, AbstractC27369b0 abstractC27369b0, boolean z2, boolean z3, AbstractC27384j abstractC27384j, Continuation continuation);
}
