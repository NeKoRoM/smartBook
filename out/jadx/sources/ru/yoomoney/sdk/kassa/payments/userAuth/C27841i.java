package ru.yoomoney.sdk.kassa.payments.userAuth;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.i */
/* JADX INFO: loaded from: classes10.dex */
public final class C27841i extends Lambda implements Function1<Out.Builder<? extends AbstractC27837e.a, AbstractC27824c>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27857y f194089g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27841i(C27857y c27857y) {
        super(1);
        this.f194089g = c27857y;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27840h(this.f194089g, invoke, null));
        return Unit.f175455a;
    }
}
