package ru.yoomoney.sdk.kassa.payments.tokenize.p471di;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.tokenize.AbstractC27730a;
import ru.yoomoney.sdk.kassa.payments.tokenize.AbstractC27733c;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.di.b */
/* JADX INFO: loaded from: classes8.dex */
public final class C27736b extends Lambda implements Function1<Out.Builder<? extends AbstractC27733c.a, AbstractC27730a>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ RuntimeViewModelDependencies f193820g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27736b(RuntimeViewModelDependencies runtimeViewModelDependencies) {
        super(1);
        this.f193820g = runtimeViewModelDependencies;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27735a(this.f193820g, invoke, null));
        return Unit.f175455a;
    }
}
