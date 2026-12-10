package ru.yoomoney.sdk.kassa.payments.unbind;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.c */
/* JADX INFO: loaded from: classes14.dex */
public final class C27790c extends Lambda implements Function1<Out.Builder<? extends AbstractC27812s.b, AbstractC27810q>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27809p f193935g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27790c(C27809p c27809p) {
        super(1);
        this.f193935g = c27809p;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27789b(this.f193935g, invoke, null));
        return Unit.f175455a;
    }
}
