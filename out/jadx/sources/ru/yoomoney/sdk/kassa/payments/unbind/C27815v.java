package ru.yoomoney.sdk.kassa.payments.unbind;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.v */
/* JADX INFO: loaded from: classes12.dex */
public final class C27815v extends Lambda implements Function1<View, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27814u f194003g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27815v(C27814u c27814u) {
        super(1);
        this.f194003g = c27814u;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View it = (View) obj;
        Intrinsics.m151744j(it, "it");
        C27814u c27814u = this.f194003g;
        int i3 = C27814u.f193991i;
        c27814u.m167181R();
        return Unit.f175455a;
    }
}
