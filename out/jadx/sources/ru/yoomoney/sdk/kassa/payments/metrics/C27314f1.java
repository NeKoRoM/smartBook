package ru.yoomoney.sdk.kassa.payments.metrics;

import android.content.Context;
import android.util.Log;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.model.C27404o0;
import ru.yoomoney.sdk.kassa.payments.utils.C27871f;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.metrics.f1 */
/* JADX INFO: loaded from: classes5.dex */
public final class C27314f1 implements InterfaceC27339q {

    /* JADX INFO: renamed from: a */
    public final boolean f192650a;

    /* JADX INFO: renamed from: b */
    public final Context f192651b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC27341r f192652c;

    public C27314f1(boolean z2, Context context, C27308d1 errorReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(errorReporter, "errorReporter");
        this.f192650a = z2;
        this.f192651b = context;
        this.f192652c = errorReporter;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27339q
    /* JADX INFO: renamed from: a */
    public final void mo167027a(C27404o0 e3) {
        Intrinsics.m151744j(e3, "e");
        this.f192652c.mo167025a(e3);
        if (this.f192650a && C27871f.m167198a(this.f192651b)) {
            Log.d("ERROR", e3.toString());
        }
    }
}
