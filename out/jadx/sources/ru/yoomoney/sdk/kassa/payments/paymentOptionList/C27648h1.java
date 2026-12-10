package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.h1 */
/* JADX INFO: loaded from: classes14.dex */
public final class C27648h1 extends Lambda implements Function1<Out.Builder<? extends AbstractC27654j.a, AbstractC27646h>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27649h2 f193555g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27646h f193556h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27648h1(C27649h2 c27649h2, AbstractC27646h abstractC27646h) {
        super(1);
        this.f193555g = c27649h2;
        this.f193556h = abstractC27646h;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        C27649h2.m167111c(this.f193555g, invoke, (AbstractC27646h.f) this.f193556h);
        return Unit.f175455a;
    }
}
