package ru.yoomoney.sdk.kassa.payments.userAuth;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.n */
/* JADX INFO: loaded from: classes4.dex */
public final class C27846n extends Lambda implements Function1<Out.Builder<? extends AbstractC27837e.b, AbstractC27824c>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27857y f194099g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27846n(C27857y c27857y) {
        super(1);
        this.f194099g = c27857y;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27844l(null));
        CoreKt.m167223d(invoke, new C27845m(this.f194099g, invoke, null));
        return Unit.f175455a;
    }
}
