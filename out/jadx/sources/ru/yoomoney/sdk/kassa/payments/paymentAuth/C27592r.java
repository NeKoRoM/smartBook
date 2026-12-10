package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.r */
/* JADX INFO: loaded from: classes9.dex */
public final class C27592r extends Lambda implements Function1<Out.Builder<? extends AbstractC27571k.d, AbstractC27565i>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27608x0 f193380g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27565i f193381h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27592r(C27608x0 c27608x0, AbstractC27565i abstractC27565i) {
        super(1);
        this.f193380g = c27608x0;
        this.f193381h = abstractC27565i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27586p(this.f193380g, invoke, null));
        CoreKt.m167223d(invoke, new C27589q(this.f193380g, this.f193381h, null));
        return Unit.f175455a;
    }
}
