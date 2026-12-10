package ru.yoomoney.sdk.kassa.payments.confirmation.sbp;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.i */
/* JADX INFO: loaded from: classes8.dex */
public final class C27078i extends Lambda implements Function1<Out.Builder<? extends AbstractC27085p.b, AbstractC27083n>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27082m f191940g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27078i(C27082m c27082m) {
        super(1);
        this.f191940g = c27082m;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27077h(this.f191940g, invoke, null));
        return Unit.f175455a;
    }
}
