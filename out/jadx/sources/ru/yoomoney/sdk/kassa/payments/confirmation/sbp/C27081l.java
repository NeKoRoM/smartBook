package ru.yoomoney.sdk.kassa.payments.confirmation.sbp;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.l */
/* JADX INFO: loaded from: classes12.dex */
public final class C27081l extends Lambda implements Function1<Out.Builder<? extends AbstractC27085p.a, AbstractC27083n>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27082m f191947g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27083n f191948h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27081l(C27082m c27082m, AbstractC27083n abstractC27083n) {
        super(1);
        this.f191947g = c27082m;
        this.f191948h = abstractC27083n;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27079j(this.f191947g, invoke, null));
        CoreKt.m167223d(invoke, new C27080k(this.f191947g, this.f191948h, null));
        return Unit.f175455a;
    }
}
