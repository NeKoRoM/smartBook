package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.d1 */
/* JADX INFO: loaded from: classes4.dex */
public final class C27538d1 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27610y0 f193237g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27571k f193238h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27538d1(C27610y0 c27610y0, AbstractC27571k abstractC27571k) {
        super(0);
        this.f193237g = c27610y0;
        this.f193238h = abstractC27571k;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C27610y0 c27610y0 = this.f193237g;
        int i3 = C27610y0.f193418k;
        c27610y0.m167107X().m167267j(new AbstractC27565i.j(((AbstractC27571k.e) this.f193238h).f193328a));
        return Unit.f175455a;
    }
}
