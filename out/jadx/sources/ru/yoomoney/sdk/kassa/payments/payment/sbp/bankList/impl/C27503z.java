package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27438a;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27440c;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.z */
/* JADX INFO: loaded from: classes9.dex */
public final class C27503z extends Lambda implements Function1<Out.Builder<? extends AbstractC27440c.d, AbstractC27438a>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27446b1 f193061g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27503z(C27446b1 c27446b1) {
        super(1);
        this.f193061g = c27446b1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27499x(this.f193061g, invoke, null));
        CoreKt.m167223d(invoke, new C27501y(this.f193061g, null));
        return Unit.f175455a;
    }
}
