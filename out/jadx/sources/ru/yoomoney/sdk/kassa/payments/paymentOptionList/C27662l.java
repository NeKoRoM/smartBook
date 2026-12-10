package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.errorFormatter.InterfaceC27259b;
import ru.yoomoney.sdk.kassa.payments.payment.loadOptionList.C27433a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.l */
/* JADX INFO: loaded from: classes7.dex */
public final class C27662l implements InterfaceC27259b {

    /* JADX INFO: renamed from: a */
    public final Context f193627a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC27259b f193628b;

    public C27662l(Context context, InterfaceC27259b paymentErrorFormatter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(paymentErrorFormatter, "paymentErrorFormatter");
        this.f193627a = context;
        this.f193628b = paymentErrorFormatter;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.errorFormatter.InterfaceC27259b
    /* JADX INFO: renamed from: a */
    public final CharSequence mo166994a(Throwable e3) {
        Intrinsics.m151744j(e3, "e");
        if (!(e3 instanceof C27433a)) {
            return this.f193628b.mo166994a(e3);
        }
        CharSequence text = this.f193627a.getResources().getText(R.string.f191505d0);
        Intrinsics.m151743i(text, "{\n            context.re…_options_error)\n        }");
        return text;
    }
}
