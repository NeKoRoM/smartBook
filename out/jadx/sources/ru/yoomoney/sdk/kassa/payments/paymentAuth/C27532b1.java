package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.databinding.C27166d;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27374e;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.b1 */
/* JADX INFO: loaded from: classes9.dex */
public final class C27532b1 extends Lambda implements Function1<String, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27166d f193222g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27374e.e f193223h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C27610y0 f193224i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27532b1(C27166d c27166d, AbstractC27374e.e eVar, C27610y0 c27610y0) {
        super(1);
        this.f193222g = c27166d;
        this.f193223h = eVar;
        this.f193224i = c27610y0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String value = (String) obj;
        Intrinsics.m151744j(value, "value");
        this.f193222g.f192297b.setText("");
        if (value.length() == this.f193223h.f192728b) {
            this.f193222g.f192298c.setOnValueChangedListener(null);
            C27610y0 c27610y0 = this.f193224i;
            int i3 = C27610y0.f193418k;
            c27610y0.m167107X().m167267j(new AbstractC27565i.c(value));
        }
        return Unit.f175455a;
    }
}
