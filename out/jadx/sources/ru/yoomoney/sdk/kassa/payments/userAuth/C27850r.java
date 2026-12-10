package ru.yoomoney.sdk.kassa.payments.userAuth;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.r */
/* JADX INFO: loaded from: classes10.dex */
public final class C27850r extends Lambda implements Function1<Out.Builder<? extends AbstractC27837e.a, AbstractC27824c>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27857y f194107g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27824c f194108h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27850r(C27857y c27857y, AbstractC27824c abstractC27824c) {
        super(1);
        this.f194107g = c27857y;
        this.f194108h = abstractC27824c;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27849q(this.f194107g, this.f194108h, null));
        return Unit.f175455a;
    }
}
