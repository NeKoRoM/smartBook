package ru.yoomoney.sdk.kassa.payments.p469di.module;

import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27388l;
import ru.yoomoney.sdk.kassa.payments.model.C27376f;
import ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27428b;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.module.h */
/* JADX INFO: loaded from: classes8.dex */
public final class C27213h implements InterfaceC27428b {

    /* JADX INFO: renamed from: a */
    public AbstractC27388l f192495a = new C27376f();

    @Override // ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27428b
    /* JADX INFO: renamed from: a */
    public final AbstractC27388l mo166992a() {
        return this.f192495a;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27428b
    /* JADX INFO: renamed from: a */
    public final void mo166993a(AbstractC27388l abstractC27388l) {
        Intrinsics.m151744j(abstractC27388l, "<set-?>");
        this.f192495a = abstractC27388l;
    }
}
