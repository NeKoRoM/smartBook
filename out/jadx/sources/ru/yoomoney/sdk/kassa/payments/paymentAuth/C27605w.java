package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.w */
/* JADX INFO: loaded from: classes9.dex */
public final class C27605w extends Lambda implements Function1<Out.Builder<? extends AbstractC27571k.b, AbstractC27565i>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27608x0 f193406g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27605w(C27608x0 c27608x0) {
        super(1);
        this.f193406g = c27608x0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167226g(invoke, new C27603v(this.f193406g, null));
        CoreKt.m167223d(invoke, this.f193406g.f193414d);
        return Unit.f175455a;
    }
}
