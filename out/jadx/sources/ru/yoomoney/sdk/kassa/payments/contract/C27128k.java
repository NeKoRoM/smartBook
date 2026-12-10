package ru.yoomoney.sdk.kassa.payments.contract;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.k */
/* JADX INFO: loaded from: classes9.dex */
public final class C27128k extends Lambda implements Function1<Out.Builder<? extends AbstractC27097c.a, AbstractC27091a>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27110e f192147g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27091a f192148h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27128k(C27110e c27110e, AbstractC27091a abstractC27091a) {
        super(1);
        this.f192147g = c27110e;
        this.f192148h = abstractC27091a;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27122i(this.f192147g, invoke, null));
        CoreKt.m167226g(invoke, new C27125j(this.f192147g, invoke, this.f192148h, null));
        return Unit.f175455a;
    }
}
