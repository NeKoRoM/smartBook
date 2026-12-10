package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27438a;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27440c;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.j1 */
/* JADX INFO: loaded from: classes14.dex */
public final class C27470j1 extends Lambda implements Function1<Out.Builder<? extends AbstractC27440c.g, AbstractC27438a>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ RuntimeViewModelDependencies f192996g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C27461g1 f192997h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27470j1(RuntimeViewModelDependencies runtimeViewModelDependencies, C27461g1 c27461g1) {
        super(1);
        this.f192996g = runtimeViewModelDependencies;
        this.f192997h = c27461g1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27464h1(this.f192996g, invoke, null));
        CoreKt.m167223d(invoke, new C27467i1(this.f192997h, null));
        return Unit.f175455a;
    }
}
