package ru.yoomoney.sdk.kassa.payments.metrics;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.model.C27366a;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27427a;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27428b;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.metrics.c1 */
/* JADX INFO: loaded from: classes7.dex */
public final class C27305c1 implements Function0<AbstractC27327k> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC27428b f192642b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC27427a f192643c;

    public C27305c1(InterfaceC27428b currentUserRepository, InterfaceC27427a paymentAuthRequiredGateway) {
        Intrinsics.m151744j(currentUserRepository, "currentUserRepository");
        Intrinsics.m151744j(paymentAuthRequiredGateway, "paymentAuthRequiredGateway");
        this.f192642b = currentUserRepository;
        this.f192643c = paymentAuthRequiredGateway;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (Intrinsics.m151739e(this.f192642b.mo166992a(), C27366a.f192702a)) {
            return new C27331m();
        }
        return (this.f192643c.mo167046d() && this.f192643c.mo167047e()) ? new C27333n() : new C27329l();
    }
}
