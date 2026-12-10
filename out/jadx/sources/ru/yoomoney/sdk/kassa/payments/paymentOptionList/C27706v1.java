package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.v1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C27706v1 extends Lambda implements Function1<Out.Builder<? extends AbstractC27654j.a, AbstractC27646h>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27649h2 f193735g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C27421y f193736h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27706v1(C27649h2 c27649h2, C27421y c27421y) {
        super(1);
        this.f193735g = c27649h2;
        this.f193736h = c27421y;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167226g(invoke, new C27700u1(this.f193735g, this.f193736h, null));
        CoreKt.m167223d(invoke, this.f193735g.f193559d);
        return Unit.f175455a;
    }
}
