package ru.yoomoney.sdk.kassa.payments.contract;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.t */
/* JADX INFO: loaded from: classes8.dex */
public final class C27149t extends Lambda implements Function1<Out.Builder<? extends AbstractC27097c.a, AbstractC27091a>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27110e f192218g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27149t(C27110e c27110e) {
        super(1);
        this.f192218g = c27110e;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27147s(this.f192218g, invoke, null));
        return Unit.f175455a;
    }
}
