package ru.yoomoney.sdk.kassa.payments.confirmation.sberpay;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.RuntimeViewModel;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.r */
/* JADX INFO: loaded from: classes9.dex */
public final class C27061r extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27060q f191887g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27061r(C27060q c27060q) {
        super(0);
        this.f191887g = c27060q;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C27060q c27060q = this.f191887g;
        int i3 = C27060q.f191872l;
        ((RuntimeViewModel) c27060q.f191878h.getValue()).m167267j(AbstractC27056m.b.f191859a);
        return Unit.f175455a;
    }
}
