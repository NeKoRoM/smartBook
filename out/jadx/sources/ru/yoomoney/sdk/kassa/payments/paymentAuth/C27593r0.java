package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.r0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C27593r0 extends Lambda implements Function1<Out.Builder<? extends AbstractC27571k.f, AbstractC27565i>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27608x0 f193382g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27593r0(C27608x0 c27608x0) {
        super(1);
        this.f193382g = c27608x0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27590q0(this.f193382g, invoke, null));
        return Unit.f175455a;
    }
}
