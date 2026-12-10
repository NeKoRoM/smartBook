package ru.yoomoney.sdk.kassa.payments.unbind;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.l */
/* JADX INFO: loaded from: classes9.dex */
public final class C27805l extends Lambda implements Function1<Out.Builder<? extends AbstractC27812s.d, AbstractC27810q>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27809p f193966g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27805l(C27809p c27809p) {
        super(1);
        this.f193966g = c27809p;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167226g(invoke, new C27804k(this.f193966g, invoke, null));
        CoreKt.m167223d(invoke, this.f193966g.f193976d);
        return Unit.f175455a;
    }
}
