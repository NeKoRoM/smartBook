package ru.yoomoney.sdk.kassa.payments.userAuth;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.v */
/* JADX INFO: loaded from: classes7.dex */
public final class C27854v extends Lambda implements Function1<Out.Builder<? extends AbstractC27837e.d, AbstractC27824c>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27857y f194116g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27854v(C27857y c27857y) {
        super(1);
        this.f194116g = c27857y;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27853u(this.f194116g, invoke, null));
        return Unit.f175455a;
    }
}
