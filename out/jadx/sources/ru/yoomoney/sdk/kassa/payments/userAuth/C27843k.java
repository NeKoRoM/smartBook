package ru.yoomoney.sdk.kassa.payments.userAuth;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.k */
/* JADX INFO: loaded from: classes13.dex */
public final class C27843k extends Lambda implements Function1<Out.Builder<? extends AbstractC27837e.c, AbstractC27824c>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27857y f194094g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27824c f194095h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27843k(C27857y c27857y, AbstractC27824c abstractC27824c) {
        super(1);
        this.f194094g = c27857y;
        this.f194095h = abstractC27824c;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27842j(this.f194094g, this.f194095h, invoke, null));
        return Unit.f175455a;
    }
}
