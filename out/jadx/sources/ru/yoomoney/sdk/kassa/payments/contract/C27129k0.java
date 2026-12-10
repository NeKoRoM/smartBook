package ru.yoomoney.sdk.kassa.payments.contract;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.k0 */
/* JADX INFO: loaded from: classes8.dex */
public final class C27129k0 extends Lambda implements Function1<Boolean, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27101d0 f192149g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27129k0(C27101d0 c27101d0) {
        super(1);
        this.f192149g = c27101d0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C27101d0 c27101d0 = this.f192149g;
        int i3 = C27101d0.f192037n;
        c27101d0.m166964g0().m167267j(new AbstractC27091a.b(zBooleanValue));
        return Unit.f175455a;
    }
}
