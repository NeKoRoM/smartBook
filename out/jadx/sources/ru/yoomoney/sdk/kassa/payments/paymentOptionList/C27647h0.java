package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.h0 */
/* JADX INFO: loaded from: classes4.dex */
public final class C27647h0 extends Lambda implements Function1<Out.Builder<? extends AbstractC27654j.a, AbstractC27646h>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27649h2 f193552g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27367a0 f193553h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ AbstractC27646h.i f193554i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27647h0(C27649h2 c27649h2, AbstractC27367a0 abstractC27367a0, AbstractC27646h.i iVar) {
        super(1);
        this.f193552g = c27649h2;
        this.f193553h = abstractC27367a0;
        this.f193554i = iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167226g(invoke, new C27643g0(this.f193552g, this.f193553h, this.f193554i, null));
        CoreKt.m167223d(invoke, this.f193552g.f193559d);
        return Unit.f175455a;
    }
}
