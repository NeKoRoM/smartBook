package ru.yoomoney.sdk.kassa.payments.p469di;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.AbstractC27646h;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.AbstractC27654j;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.e */
/* JADX INFO: loaded from: classes12.dex */
public final class C27188e extends Lambda implements Function1<Out.Builder<? extends AbstractC27654j.d, AbstractC27646h>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ RuntimeViewModelDependencies f192445g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C27182b f192446h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27188e(RuntimeViewModelDependencies runtimeViewModelDependencies, C27182b c27182b) {
        super(1);
        this.f192445g = runtimeViewModelDependencies;
        this.f192446h = c27182b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27183c(this.f192445g, invoke, null));
        CoreKt.m167223d(invoke, new C27187d(this.f192446h, null));
        return Unit.f175455a;
    }
}
