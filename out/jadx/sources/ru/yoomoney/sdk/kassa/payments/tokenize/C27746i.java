package ru.yoomoney.sdk.kassa.payments.tokenize;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.i */
/* JADX INFO: loaded from: classes10.dex */
public final class C27746i extends Lambda implements Function1<Out.Builder<? extends AbstractC27733c.b, AbstractC27730a>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27759v f193855g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27730a f193856h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27746i(AbstractC27730a abstractC27730a, C27759v c27759v) {
        super(1);
        this.f193855g = c27759v;
        this.f193856h = abstractC27730a;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, this.f193855g.f193885d);
        CoreKt.m167226g(invoke, new C27745h(this.f193855g, this.f193856h, invoke, null));
        return Unit.f175455a;
    }
}
