package ru.yoomoney.sdk.kassa.payments.metrics;

import com.yandex.metrica.IReporter;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.model.C27412s0;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.metrics.e1 */
/* JADX INFO: loaded from: classes13.dex */
public final class C27311e1 implements InterfaceC27347u {

    /* JADX INFO: renamed from: a */
    public final IReporter f192648a;

    public C27311e1(IReporter metrica) {
        Intrinsics.m151744j(metrica, "metrica");
        this.f192648a = metrica;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27347u
    /* JADX INFO: renamed from: a */
    public final void mo167026a(C27412s0 e3) {
        Intrinsics.m151744j(e3, "e");
        this.f192648a.reportUnhandledException(e3);
    }
}
