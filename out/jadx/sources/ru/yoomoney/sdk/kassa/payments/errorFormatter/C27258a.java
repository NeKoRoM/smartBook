package ru.yoomoney.sdk.kassa.payments.errorFormatter;

import android.content.ActivityNotFoundException;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.model.C27368b;
import ru.yoomoney.sdk.kassa.payments.model.C27417v;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.errorFormatter.a */
/* JADX INFO: loaded from: classes.dex */
public final class C27258a implements InterfaceC27259b {

    /* JADX INFO: renamed from: a */
    public final Context f192598a;

    public C27258a(Context context) {
        Intrinsics.m151744j(context, "context");
        this.f192598a = context;
    }

    @Override // ru.yoomoney.sdk.kassa.payments.errorFormatter.InterfaceC27259b
    /* JADX INFO: renamed from: a */
    public final CharSequence mo166994a(Throwable e3) {
        CharSequence text;
        String str;
        Intrinsics.m151744j(e3, "e");
        if (e3 instanceof C27417v) {
            CharSequence text2 = this.f192598a.getText(R.string.f191486O);
            Intrinsics.m151743i(text2, "context.getText(R.string.ym_error_no_internet)");
            return text2;
        }
        if (!(e3 instanceof C27368b)) {
            if (e3 instanceof ActivityNotFoundException) {
                CharSequence text3 = this.f192598a.getText(R.string.f191541v0);
                Intrinsics.m151743i(text3, "context.getText(R.string…p_bank_not_found_message)");
                return text3;
            }
            CharSequence text4 = this.f192598a.getText(R.string.f191487P);
            Intrinsics.m151743i(text4, "context.getText(R.string…ror_something_went_wrong)");
            return text4;
        }
        int iOrdinal = ((C27368b) e3).mo167029a().f192766a.ordinal();
        if (iOrdinal == 5) {
            text = this.f192598a.getText(R.string.f191547y0);
            str = "context.getText(R.string.ym_server_error)";
        } else {
            if (iOrdinal != 24) {
                CharSequence text5 = this.f192598a.getText(R.string.f191487P);
                Intrinsics.m151743i(text5, "context.getText(R.string…ror_something_went_wrong)");
                return text5;
            }
            text = this.f192598a.getText(R.string.f191481J0);
            str = "context.getText(R.string.ym_unknown_error)";
        }
        Intrinsics.m151743i(text, str);
        return text;
    }
}
