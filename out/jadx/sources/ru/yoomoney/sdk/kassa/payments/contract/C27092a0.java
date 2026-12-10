package ru.yoomoney.sdk.kassa.payments.contract;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.a0 */
/* JADX INFO: loaded from: classes9.dex */
public final class C27092a0 extends Lambda implements Function1<Out.Builder<? extends AbstractC27097c.b, AbstractC27091a>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27110e f192008g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27092a0(C27110e c27110e) {
        super(1);
        this.f192008g = c27110e;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27161z(this.f192008g, invoke, null));
        return Unit.f175455a;
    }
}
