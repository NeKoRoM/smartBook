package ru.yoomoney.sdk.kassa.payments.tokenize;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.AbstractC27521c;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.x */
/* JADX INFO: loaded from: classes9.dex */
public final class C27761x extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27760w f193900g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27521c f193901h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27761x(C27760w c27760w, AbstractC27521c abstractC27521c) {
        super(0);
        this.f193900g = c27760w;
        this.f193901h = abstractC27521c;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C27760w c27760w = this.f193900g;
        int i3 = C27760w.f193887h;
        c27760w.m167159S().m167267j(new AbstractC27730a.d(this.f193901h));
        return Unit.f175455a;
    }
}
