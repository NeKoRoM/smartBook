package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.y0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C27715y0 extends Lambda implements Function1<Out.Builder<? extends AbstractC27654j, AbstractC27646h>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27649h2 f193758g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27715y0(C27649h2 c27649h2) {
        super(1);
        this.f193758g = c27649h2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27709w0(this.f193758g, invoke, null));
        CoreKt.m167223d(invoke, new C27712x0(this.f193758g, null));
        return Unit.f175455a;
    }
}
