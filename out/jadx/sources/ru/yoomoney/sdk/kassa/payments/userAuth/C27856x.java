package ru.yoomoney.sdk.kassa.payments.userAuth;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.x */
/* JADX INFO: loaded from: classes12.dex */
public final class C27856x extends Lambda implements Function1<Out.Builder<? extends AbstractC27837e.a, AbstractC27824c>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27857y f194120g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27856x(C27857y c27857y) {
        super(1);
        this.f194120g = c27857y;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27855w(this.f194120g, invoke, null));
        return Unit.f175455a;
    }
}
