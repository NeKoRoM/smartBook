package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.model.C27408q0;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.n2 */
/* JADX INFO: loaded from: classes8.dex */
public final class C27673n2 implements InterfaceC27669m2 {

    /* JADX INFO: renamed from: a */
    public C27408q0 f193661a = new C27408q0(false, false, null);

    @Override // ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27669m2
    /* JADX INFO: renamed from: a */
    public final C27408q0 mo167133a() {
        return this.f193661a;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27669m2
    /* JADX INFO: renamed from: a */
    public final void mo167134a(C27408q0 c27408q0) {
        Intrinsics.m151744j(c27408q0, "<set-?>");
        this.f193661a = c27408q0;
    }
}
