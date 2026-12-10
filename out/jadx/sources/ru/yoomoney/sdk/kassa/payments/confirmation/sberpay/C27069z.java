package ru.yoomoney.sdk.kassa.payments.confirmation.sberpay;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.z */
/* JADX INFO: loaded from: classes9.dex */
public final class C27069z extends Lambda implements Function1<Out.Builder<? extends AbstractC27059p.b, AbstractC27056m>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ RuntimeViewModelDependencies f191919g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C27066w f191920h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27069z(RuntimeViewModelDependencies runtimeViewModelDependencies, C27066w c27066w) {
        super(1);
        this.f191919g = runtimeViewModelDependencies;
        this.f191920h = c27066w;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27067x(this.f191919g, invoke, null));
        CoreKt.m167223d(invoke, new C27068y(this.f191920h, null));
        return Unit.f175455a;
    }
}
