package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.navigation.AbstractC27426d;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.a1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C27529a1 extends Lambda implements Function1<View, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27610y0 f193185g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27529a1(C27610y0 c27610y0) {
        super(1);
        this.f193185g = c27610y0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View it = (View) obj;
        Intrinsics.m151744j(it, "it");
        C27610y0 c27610y0 = this.f193185g;
        AbstractC27426d.d.a aVar = AbstractC27426d.d.a.CANCEL;
        int i3 = C27610y0.f193418k;
        c27610y0.m167105U(aVar);
        return Unit.f175455a;
    }
}
