package ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.AbstractC27565i;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.AbstractC27571k;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.di.c */
/* JADX INFO: loaded from: classes9.dex */
public final class C27541c extends Lambda implements Function1<Out.Builder<? extends AbstractC27571k.d, AbstractC27565i>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ RuntimeViewModelDependencies f193243g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27541c(RuntimeViewModelDependencies runtimeViewModelDependencies) {
        super(1);
        this.f193243g = runtimeViewModelDependencies;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27540b(this.f193243g, invoke, null));
        return Unit.f175455a;
    }
}
