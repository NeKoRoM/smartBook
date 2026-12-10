package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27438a;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27440c;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.h0 */
/* JADX INFO: loaded from: classes10.dex */
public final class C27463h0 extends Lambda implements Function1<Out.Builder<? extends AbstractC27440c, AbstractC27438a>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27446b1 f192982g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f192983h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27463h0(C27446b1 c27446b1, String str) {
        super(1);
        this.f192982g = c27446b1;
        this.f192983h = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, this.f192982g.f192914d);
        CoreKt.m167226g(invoke, new C27460g0(this.f192982g, this.f192983h, null));
        this.f192982g.f192915f.mo167057b();
        return Unit.f175455a;
    }
}
