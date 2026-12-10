package ru.yoomoney.sdk.kassa.payments.tokenize;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.y */
/* JADX INFO: loaded from: classes10.dex */
public final class C27762y extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27760w f193902g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27733c f193903h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27762y(C27760w c27760w, AbstractC27733c abstractC27733c) {
        super(0);
        this.f193902g = c27760w;
        this.f193903h = abstractC27733c;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C27760w c27760w = this.f193902g;
        int i3 = C27760w.f193887h;
        c27760w.m167159S().m167267j(new AbstractC27730a.d(((AbstractC27733c.c) this.f193903h).f193807a));
        return Unit.f175455a;
    }
}
