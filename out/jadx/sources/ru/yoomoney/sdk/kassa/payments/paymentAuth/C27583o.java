package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.o */
/* JADX INFO: loaded from: classes10.dex */
public final class C27583o extends Lambda implements Function1<Out.Builder<? extends AbstractC27571k.b, AbstractC27565i>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27608x0 f193357g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27565i f193358h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27583o(C27608x0 c27608x0, AbstractC27565i abstractC27565i) {
        super(1);
        this.f193357g = c27608x0;
        this.f193358h = abstractC27565i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27577m(this.f193357g, invoke, null));
        CoreKt.m167223d(invoke, new C27580n(this.f193357g, this.f193358h, null));
        return Unit.f175455a;
    }
}
