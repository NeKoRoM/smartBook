package ru.yoomoney.sdk.kassa.payments.metrics;

import com.yandex.metrica.IReporter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.metrics.h1 */
/* JADX INFO: loaded from: classes6.dex */
public final class C27320h1 implements InterfaceC27332m0 {

    /* JADX INFO: renamed from: a */
    public final IReporter f192658a;

    public C27320h1(IReporter metrica) {
        Intrinsics.m151744j(metrica, "metrica");
        this.f192658a = metrica;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27332m0
    public final void pauseSession() {
        this.f192658a.pauseSession();
    }

    @Override // ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27332m0
    public final void resumeSession() {
        this.f192658a.resumeSession();
    }
}
