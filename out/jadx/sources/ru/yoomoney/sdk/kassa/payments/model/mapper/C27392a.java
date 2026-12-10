package ru.yoomoney.sdk.kassa.payments.model.mapper;

import java.math.BigDecimal;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.mapper.a */
/* JADX INFO: loaded from: classes13.dex */
public final class C27392a {
    /* JADX INFO: renamed from: a */
    public static final Amount m167032a(ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.Amount amount) {
        Intrinsics.m151744j(amount, "<this>");
        return new Amount(new BigDecimal(amount.getValue()), amount.getCurrency());
    }
}
