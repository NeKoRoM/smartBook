package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.z0 */
/* JADX INFO: loaded from: classes11.dex */
public final class C27718z0 extends Lambda implements Function1<Out.Builder<? extends AbstractC27654j.a, AbstractC27646h>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27649h2 f193764g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27646h f193765h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27718z0(C27649h2 c27649h2, AbstractC27646h abstractC27646h) {
        super(1);
        this.f193764g = c27649h2;
        this.f193765h = abstractC27646h;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        C27649h2.m167111c(this.f193764g, invoke, (AbstractC27646h.f) this.f193765h);
        return Unit.f175455a;
    }
}
