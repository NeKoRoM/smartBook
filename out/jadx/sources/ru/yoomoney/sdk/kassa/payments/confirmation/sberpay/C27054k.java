package ru.yoomoney.sdk.kassa.payments.confirmation.sberpay;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.k */
/* JADX INFO: loaded from: classes9.dex */
public final class C27054k extends Lambda implements Function1<Out.Builder<? extends AbstractC27059p.b, AbstractC27056m>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27055l f191851g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27054k(C27055l c27055l) {
        super(1);
        this.f191851g = c27055l;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, this.f191851g.f191854d);
        CoreKt.m167226g(invoke, new C27053j(this.f191851g, null));
        return Unit.f175455a;
    }
}
