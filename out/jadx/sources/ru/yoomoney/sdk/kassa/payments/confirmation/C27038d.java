package ru.yoomoney.sdk.kassa.payments.confirmation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.confirmation.sbp.AbstractC27083n;
import ru.yoomoney.sdk.kassa.payments.confirmation.sbp.AbstractC27085p;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.d */
/* JADX INFO: loaded from: classes10.dex */
public final class C27038d extends Lambda implements Function1<Out.Builder<? extends AbstractC27085p.a, AbstractC27083n>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ RuntimeViewModelDependencies f191824g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C27035a f191825h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27038d(RuntimeViewModelDependencies runtimeViewModelDependencies, C27035a c27035a) {
        super(1);
        this.f191824g = runtimeViewModelDependencies;
        this.f191825h = c27035a;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27036b(this.f191824g, invoke, null));
        CoreKt.m167223d(invoke, new C27037c(this.f191825h, null));
        return Unit.f175455a;
    }
}
