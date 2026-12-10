package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.v0 */
/* JADX INFO: loaded from: classes13.dex */
public final class C27705v0 extends Lambda implements Function1<Out.Builder<? extends AbstractC27654j.a, AbstractC27646h>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27649h2 f193733g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27646h.m f193734h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27705v0(C27649h2 c27649h2, AbstractC27646h.m mVar) {
        super(1);
        this.f193733g = c27649h2;
        this.f193734h = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167226g(invoke, new C27699u0(this.f193733g, this.f193734h, null));
        CoreKt.m167223d(invoke, this.f193733g.f193559d);
        return Unit.f175455a;
    }
}
