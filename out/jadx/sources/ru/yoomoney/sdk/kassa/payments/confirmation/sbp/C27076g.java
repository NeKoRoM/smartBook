package ru.yoomoney.sdk.kassa.payments.confirmation.sbp;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.g */
/* JADX INFO: loaded from: classes4.dex */
public final class C27076g extends Lambda implements Function1<Out.Builder<? extends AbstractC27085p.a, AbstractC27083n>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27082m f191935g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27083n.e f191936h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27076g(C27082m c27082m, AbstractC27083n.e eVar) {
        super(1);
        this.f191935g = c27082m;
        this.f191936h = eVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167226g(invoke, new C27075f(this.f191935g, this.f191936h, null));
        return Unit.f175455a;
    }
}
