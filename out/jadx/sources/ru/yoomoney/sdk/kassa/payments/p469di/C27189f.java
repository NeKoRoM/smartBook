package ru.yoomoney.sdk.kassa.payments.p469di;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.extensions.C27266g;
import ru.yoomoney.sdk.kassa.payments.metrics.AbstractC27336o0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.f */
/* JADX INFO: loaded from: classes3.dex */
public final class C27189f extends Lambda implements Function2<AbstractC27367a0, C27421y, AbstractC27336o0> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27182b f192447g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27189f(C27182b c27182b) {
        super(2);
        this.f192447g = c27182b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AbstractC27367a0 paymentOption = (AbstractC27367a0) obj;
        Intrinsics.m151744j(paymentOption, "paymentOption");
        return C27266g.m167003b(paymentOption, this.f192447g.f192361e, (C27421y) obj2);
    }
}
