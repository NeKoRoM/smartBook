package ru.yoomoney.sdk.kassa.payments.tokenize;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.p */
/* JADX INFO: loaded from: classes10.dex */
public final class C27753p extends Lambda implements Function1<Out.Builder<? extends AbstractC27733c.b, AbstractC27730a>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AbstractC27730a f193870g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C27759v f193871h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27753p(AbstractC27730a abstractC27730a, C27759v c27759v) {
        super(1);
        this.f193870g = abstractC27730a;
        this.f193871h = c27759v;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167226g(invoke, new C27752o(this.f193871h, new AbstractC27732b.c(((AbstractC27730a.f) this.f193870g).f193789a, ((AbstractC27733c.b) invoke.getState()).f193806a.mo167078c()), null));
        CoreKt.m167223d(invoke, this.f193871h.f193885d);
        return Unit.f175455a;
    }
}
