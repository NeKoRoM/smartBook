package ru.yoomoney.sdk.kassa.payments.unbind;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.o */
/* JADX INFO: loaded from: classes13.dex */
public final class C27808o extends Lambda implements Function1<Out.Builder<? extends AbstractC27812s.d, AbstractC27810q>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27809p f193973g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27808o(C27809p c27809p) {
        super(1);
        this.f193973g = c27809p;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27806m(this.f193973g, invoke, null));
        CoreKt.m167223d(invoke, new C27807n(this.f193973g, invoke, null));
        return Unit.f175455a;
    }
}
