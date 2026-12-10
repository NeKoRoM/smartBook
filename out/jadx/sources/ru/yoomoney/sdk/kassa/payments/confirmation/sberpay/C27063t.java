package ru.yoomoney.sdk.kassa.payments.confirmation.sberpay;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.navigation.AbstractC27426d;
import ru.yoomoney.sdk.kassa.payments.navigation.InterfaceC27425c;
import spay.sdk.api.PaymentResult;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.t */
/* JADX INFO: loaded from: classes5.dex */
public final class C27063t extends Lambda implements Function1<PaymentResult, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27060q f191890g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27063t(C27060q c27060q) {
        super(1);
        this.f191890g = c27060q;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PaymentResult it = (PaymentResult) obj;
        Intrinsics.m151744j(it, "it");
        InterfaceC27425c interfaceC27425c = this.f191890g.f191875d;
        if (interfaceC27425c == null) {
            Intrinsics.m151734B("router");
            interfaceC27425c = null;
        }
        interfaceC27425c.mo167043b(AbstractC27426d.h.f192847a);
        return Unit.f175455a;
    }
}
