package ru.yoomoney.sdk.kassa.payments.contract;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.r0 */
/* JADX INFO: loaded from: classes7.dex */
public final class C27146r0 extends Lambda implements Function1<Out.Builder<? extends AbstractC27097c.c, AbstractC27091a>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ RuntimeViewModelDependencies f192212g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C27140o0 f192213h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27146r0(RuntimeViewModelDependencies runtimeViewModelDependencies, C27140o0 c27140o0) {
        super(1);
        this.f192212g = runtimeViewModelDependencies;
        this.f192213h = c27140o0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27142p0(this.f192212g, invoke, null));
        CoreKt.m167223d(invoke, new C27144q0(this.f192213h, null));
        return Unit.f175455a;
    }
}
