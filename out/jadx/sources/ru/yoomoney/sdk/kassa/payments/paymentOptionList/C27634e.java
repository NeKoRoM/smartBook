package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.e */
/* JADX INFO: loaded from: classes11.dex */
public final class C27634e extends Lambda implements Function0<Integer> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27642g f193500g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27634e(C27642g c27642g) {
        super(0);
        this.f193500g = c27642g;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Integer.valueOf(this.f193500g.f193520d.nextInt(10));
    }
}
