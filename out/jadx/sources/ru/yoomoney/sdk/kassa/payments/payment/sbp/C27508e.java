package ru.yoomoney.sdk.kassa.payments.payment.sbp;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27438a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C27508e extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27506c f193099g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27508e(C27506c c27506c) {
        super(0);
        this.f193099g = c27506c;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C27506c c27506c = this.f193099g;
        int i3 = C27506c.f193069r;
        c27506c.m167067Q().m167267j(AbstractC27438a.d.f192865a);
        return Unit.f175455a;
    }
}
