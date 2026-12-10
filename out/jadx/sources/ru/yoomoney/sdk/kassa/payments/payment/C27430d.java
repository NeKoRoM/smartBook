package ru.yoomoney.sdk.kassa.payments.payment;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C27430d implements InterfaceC27429c, InterfaceC27431e {

    /* JADX INFO: renamed from: a */
    public boolean f192856a;

    /* JADX INFO: renamed from: b */
    public List f192857b = CollectionsKt.m151042n();

    @Override // ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c
    /* JADX INFO: renamed from: a */
    public final List mo167048a() {
        return this.f192857b;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27431e
    /* JADX INFO: renamed from: a */
    public final void mo167051a(List paymentOptions) {
        Intrinsics.m151744j(paymentOptions, "paymentOptions");
        this.f192857b = paymentOptions;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c
    /* JADX INFO: renamed from: a */
    public final void mo167049a(boolean z2) {
        this.f192856a = z2;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.payment.InterfaceC27429c
    /* JADX INFO: renamed from: b */
    public final boolean mo167050b() {
        return this.f192856a;
    }
}
