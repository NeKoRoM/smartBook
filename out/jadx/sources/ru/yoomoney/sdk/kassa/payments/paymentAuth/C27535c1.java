package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.c1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C27535c1 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27610y0 f193230g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27535c1(C27610y0 c27610y0) {
        super(0);
        this.f193230g = c27610y0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C27610y0 c27610y0 = this.f193230g;
        int i3 = C27610y0.f193418k;
        c27610y0.m167107X().m167267j(new AbstractC27565i.h((Amount) this.f193230g.f193424h.getValue(), ((Boolean) this.f193230g.f193425i.getValue()).booleanValue()));
        return Unit.f175455a;
    }
}
