package ru.yoomoney.sdk.kassa.payments.tokenize;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.u */
/* JADX INFO: loaded from: classes8.dex */
public final class C27758u extends Lambda implements Function1<Out.Builder<? extends AbstractC27733c.b, AbstractC27730a>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27759v f193882g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27758u(C27759v c27759v) {
        super(1);
        this.f193882g = c27759v;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27756s(this.f193882g, invoke, null));
        CoreKt.m167223d(invoke, new C27757t(this.f193882g, invoke, null));
        return Unit.f175455a;
    }
}
