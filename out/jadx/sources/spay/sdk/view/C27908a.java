package spay.sdk.view;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import spay.sdk.api.PaymentResult;

/* JADX INFO: renamed from: spay.sdk.view.a */
/* JADX INFO: loaded from: classes12.dex */
public final class C27908a extends Lambda implements Function1<PaymentResult, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Function1<PaymentResult, Unit> f194750a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C27908a(Function1<? super PaymentResult, Unit> function1) {
        super(1);
        this.f194750a = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PaymentResult paymentResult = (PaymentResult) obj;
        Intrinsics.m151744j(paymentResult, "paymentResult");
        this.f194750a.invoke(paymentResult);
        return Unit.f175455a;
    }
}
