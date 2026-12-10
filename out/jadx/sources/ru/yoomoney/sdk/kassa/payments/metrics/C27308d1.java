package ru.yoomoney.sdk.kassa.payments.metrics;

import com.yandex.metrica.IReporter;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.model.C27368b;
import ru.yoomoney.sdk.kassa.payments.model.C27370c;
import ru.yoomoney.sdk.kassa.payments.model.C27381h0;
import ru.yoomoney.sdk.kassa.payments.model.C27383i0;
import ru.yoomoney.sdk.kassa.payments.model.C27385j0;
import ru.yoomoney.sdk.kassa.payments.model.C27404o0;
import ru.yoomoney.sdk.kassa.payments.model.C27406p0;
import ru.yoomoney.sdk.kassa.payments.model.C27417v;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.metrics.d1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C27308d1 implements InterfaceC27341r {

    /* JADX INFO: renamed from: a */
    public final IReporter f192646a;

    public C27308d1(IReporter metrica) {
        Intrinsics.m151744j(metrica, "metrica");
        this.f192646a = metrica;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27341r
    /* JADX INFO: renamed from: a */
    public final void mo167025a(C27404o0 e3) {
        IReporter iReporter;
        String str;
        IReporter iReporter2;
        String str2;
        Intrinsics.m151744j(e3, "e");
        if (!(e3 instanceof C27406p0)) {
            if (e3 instanceof C27381h0) {
                iReporter2 = this.f192646a;
                str2 = "Request execution error";
            } else {
                if (e3 instanceof C27417v) {
                    this.f192646a.reportError("No internet error", e3);
                    return;
                }
                if (e3 instanceof C27385j0) {
                    iReporter2 = this.f192646a;
                    str2 = "Response reading error";
                } else {
                    if (e3 instanceof C27383i0) {
                        this.f192646a.reportError("No internet error", (Throwable) null);
                        return;
                    }
                    if (e3 instanceof C27368b) {
                        iReporter = this.f192646a;
                        str = "Api method error";
                    } else if (e3 instanceof C27370c) {
                        iReporter = this.f192646a;
                        str = "Auth check api method error";
                    } else {
                        iReporter = this.f192646a;
                        str = "Unknown sdk error";
                    }
                }
            }
            iReporter2.reportError(str2, (Throwable) null);
            return;
        }
        iReporter = this.f192646a;
        str = "Selected option not found error";
        iReporter.reportError(str, e3);
    }
}
