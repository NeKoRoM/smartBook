package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.n0 */
/* JADX INFO: loaded from: classes8.dex */
public final class C27581n0 extends Lambda implements Function1<Out.Builder<? extends AbstractC27571k.d, AbstractC27565i>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27608x0 f193355g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27565i f193356h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27581n0(C27608x0 c27608x0, AbstractC27565i abstractC27565i) {
        super(1);
        this.f193355g = c27608x0;
        this.f193356h = abstractC27565i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27578m0(this.f193355g, this.f193356h, null));
        return Unit.f175455a;
    }
}
