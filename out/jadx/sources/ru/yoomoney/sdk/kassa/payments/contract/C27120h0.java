package ru.yoomoney.sdk.kassa.payments.contract;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.h0 */
/* JADX INFO: loaded from: classes7.dex */
public final class C27120h0 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27101d0 f192131g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27120h0(C27101d0 c27101d0) {
        super(0);
        this.f192131g = c27101d0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C27101d0 c27101d0 = this.f192131g;
        int i3 = C27101d0.f192037n;
        c27101d0.m166956Q().f192281k.setEnabled(false);
        return Unit.f175455a;
    }
}
