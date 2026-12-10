package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.t0 */
/* JADX INFO: loaded from: classes13.dex */
public final class C27695t0 extends Lambda implements Function1<Out.Builder<? extends AbstractC27654j.e, AbstractC27646h>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27649h2 f193704g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27695t0(C27649h2 c27649h2) {
        super(1);
        this.f193704g = c27649h2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167226g(invoke, new C27691s0(this.f193704g, null));
        CoreKt.m167223d(invoke, this.f193704g.f193559d);
        return Unit.f175455a;
    }
}
