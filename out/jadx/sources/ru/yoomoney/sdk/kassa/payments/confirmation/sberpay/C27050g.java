package ru.yoomoney.sdk.kassa.payments.confirmation.sberpay;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C27050g extends Lambda implements Function1<Out.Builder<? extends AbstractC27059p.b, AbstractC27056m>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27055l f191843g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27056m f191844h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27050g(C27055l c27055l, AbstractC27056m abstractC27056m) {
        super(1);
        this.f191843g = c27055l;
        this.f191844h = abstractC27056m;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, this.f191843g.f191854d);
        CoreKt.m167226g(invoke, new C27049f(this.f191843g, this.f191844h, null));
        return Unit.f175455a;
    }
}
