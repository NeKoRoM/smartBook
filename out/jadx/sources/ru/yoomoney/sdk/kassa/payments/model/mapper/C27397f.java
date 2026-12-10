package ru.yoomoney.sdk.kassa.payments.model.mapper;

import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.Amount;
import ru.yoomoney.sdk.kassa.payments.api.model.packageoptions.Fee;
import ru.yoomoney.sdk.kassa.payments.model.C27405p;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.mapper.f */
/* JADX INFO: loaded from: classes13.dex */
public final class C27397f {
    /* JADX INFO: renamed from: a */
    public static final C27405p m167038a(Fee fee) {
        Intrinsics.m151744j(fee, "<this>");
        Amount service = fee.getService();
        ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount amountM167032a = service != null ? C27392a.m167032a(service) : null;
        Amount counterparty = fee.getCounterparty();
        return new C27405p(amountM167032a, counterparty != null ? C27392a.m167032a(counterparty) : null);
    }
}
